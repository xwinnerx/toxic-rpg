import 'dart:ui' as ui;

import '../engine/camera.dart';
import '../formats/db.dart';
import '../formats/sprite.dart';
import 'actor.dart';
import 'combat.dart';

/// `x.k:B` — the actor state byte, written by `al.l(int)`.
///
/// CFR renders it `this.k = (ac)((byte)n)`; the cast is an artifact. Beware:
/// `aj` has THREE fields CFR prints as `k` — this state byte, the HP short
/// (`k:S`) and a level-up flag (`k:Z`). `aj.i()` contains `if (k:S <= 0)
/// k:B = 5;` on adjacent bytecodes.
class EnemyState {
  static const int idle = 0; // al.e() case 0
  static const int moveTo = 1; // al.e() case 1
  static const int attack = 2; // aj.j()
  static const int skill = 3; // aj.k() — unreachable for the M5 AI classes
  static const int hurt = 4; // aj.i()
  static const int die = 5; // aj.g()
  static const int emerge = 6; // inline in aj.e() — the spawn-fx entry
}

/// Anim groups. Every group is 4 slots in `D, L, U, R` order, indexed by
/// [Actor.dirSlot]; an out-of-range index silently no-ops in `aj.e(int)`.
class EnemyAnim {
  static const int stand = 0, walk = 1, attack = 2, hurt = 3, die = 4;
  static int index(int group, int dirSlot) => group * 4 + dirSlot;
}

/// One `enemy.db` row, resolved. Column indices are the engine's own
/// (`aj.a(int)`, aj.java:106-140) — not guesses.
class EnemyType {
  final int id;
  final int level; // row[1]  → aj.h
  final String name; // row[2]  → aj.a (String)
  final int hp; // row[3]  → aj.k = aj.i
  final int attack; // row[4]  → x.v
  final int defence; // row[5]  → x.z
  final int hitRate; // row[6]  → x.w  (beats the victim's dodge)
  final int dodge; // row[7]  → aj.A (per-mille)
  final int crit; // row[8]  → x.x  (per-mille)
  final int aiClass; // row[20] → aj.d:B — 1 = melee (both M5 types)
  final int aiSub; // row[24] → aj.i:B — the AI subtype
  final String spritePath; // row[21] 精灵 — a full path, e.g. "/dj.sprite"
  final String pngPath; // derived from row[22] (see below)
  final int palette; // row[23] 调色板 — the palette-swap index (0 = base)
  final int speed; // row[30] 移动速度 → x.n/x.o (overrides the initial 4)
  final int aggro; // row[31] 视口范围 × 16 → aj.d:S/e:S half-extent

  const EnemyType({
    required this.id,
    required this.level,
    required this.name,
    required this.hp,
    required this.attack,
    required this.defence,
    required this.hitRate,
    required this.dodge,
    required this.crit,
    required this.aiClass,
    required this.aiSub,
    required this.spritePath,
    required this.pngPath,
    required this.palette,
    required this.speed,
    required this.aggro,
  });

  factory EnemyType.fromRow(DbTable db, List<String> r) {
    // col22 图片 is a BASE NAME (like the sword's "sword2_0"), NOT a path —
    // the engine loads it as j.a(spritePath, name), i.e. "/<name>.png". col23
    // is the palette-swap index; M5's enemies are palette 0 (the base PNG).
    // Non-zero palettes need the pre-baked recolored PNGs — deferred.
    final base = r[22];
    return EnemyType(
      id: db.intAt(r, 0),
      level: db.intAt(r, 1),
      name: r[2],
      hp: db.intAt(r, 3),
      attack: db.intAt(r, 4),
      defence: db.intAt(r, 5),
      hitRate: db.intAt(r, 6),
      dodge: db.intAt(r, 7),
      crit: db.intAt(r, 8),
      aiClass: db.intAt(r, 20),
      spritePath: r[21],
      pngPath: base.startsWith('/') ? '$base.png' : '/$base.png',
      palette: db.intAt(r, 23),
      aiSub: db.intAt(r, 24),
      // aj.a(int): n/o start 4 then are OVERWRITTEN from col30 移动速度
      // (goblin id 1 → 3 px/frame, sis id 85 → 4); col31 视口范围 × 16 =
      // the aggro half-extent (both M5 rows: 5 → 80 px).
      speed: db.intAt(r, 30),
      aggro: db.intAt(r, 31) * 16,
    );
  }
}

/// A combat actor — the port of `aj` (which the original also uses for the
/// PLAYER; `f.p()` builds the player as an `aj`).
///
/// **Two ID namespaces, and they are not interchangeable** (the #1 trap here):
///   * [type].id = `x.s:S` — the `enemy.db` key, arg1 of `map_addEnemy`. Used
///     by `removeEnemy`, `addEnemyHp`, `setEnemyAction`, `setViewToEnemy`, …
///   * [handle] = `aj.Q:S` — arg2. Used by `setEnemyDir`, `setEnemyRoute`,
///     `setEnemySite`, `setEnemyFlash`, …
/// Both lookups scan the list BACKWARDS and take the first hit, so with
/// duplicate types the type-keyed family addresses the most recent spawn.
class Enemy extends Actor {
  final EnemyType type;
  final int handle; // aj.Q

  /// `aj.R` / `aj.S` — the spawn anchor. The leash box is centred on it, and
  /// it is NOT the live position (which starts equal to it).
  final int homeX, homeY;

  /// The mutable combat state (HP, i-frames, knockdown, invuln) + the stats the
  /// damage formula reads. Lives here so `resolveHit` mutates the enemy directly.
  final Combatant combat;

  int state = EnemyState.idle; // x.k:B

  /// `x.q` / `x.r` — the body box. `map_addEnemy` sets 20×10 for both M5 types.
  int boxW = 20, boxH = 10;

  /// `aj.f:S` / `aj.g:S` — per-axis attack range (50×30 for AI class 1). NOT
  /// the same fields as `aj.f:B` (cooldown counter) / `aj.g:B` (wander counter),
  /// which CFR prints identically.
  int rangeX = 50, rangeY = 30;

  /// `aj.d:S` / `aj.e:S` — aggro half-width/height. The ctor's 100 is ALWAYS
  /// overwritten by aj.a(int) with enemy.db col31 × 16 (both M5 rows: 80).
  /// (Do NOT confuse `aj.e:S` with the STATIC `aj.e` = cooldown threshold 30.)
  int aggroW = 100, aggroH = 100;

  // The aj ctor initialises BOTH to 20 (`f:B = 20`, `c:S = 20`) and nothing
  // resets them at spawn — the first swing is ready after 10 in-aggro frames
  // and the chase gate `c > 20` passes on the second brain tick.
  int cooldown = 20; // aj.f:B — the swing timer (attacks when it reaches 30)
  int chase = 20; // aj.c:S — chase persistence / give-up counter
  int wander = 0; // aj.g:B — leash wander counter AND the knockdown slide index
  bool returningHome = false; // aj.q:Z — walking back to the spawn anchor
  static const int t = 7; // aj.t:B — never reassigned; the i-frame base (t+1 = 8)
  static const int cooldownReady = 30; // aj.e (STATIC) — the attack threshold

  /// The enemy's current body sprite + frame, set by the render/update loop
  /// each frame (the same AnimPlayer that draws it), so the hit test collides
  /// against the exact drawn frame's rect. `image` is unused by the hit test —
  /// kept so a caller has everything to draw from one place.
  SpriteSheet? bodySheet;
  ui.Image? bodyImage;
  int bodyFrame = 0;

  /// Whether the enemy's current body ANIM just reached its last frame, set by
  /// the render loop from the AnimPlayer. `aj.i()`/`aj.g()` sequence the
  /// hurt→die and die→corpse transitions on this (`ac.c()` / `ac.b()`).
  bool bodyAnimDone = false;

  /// `aj.b:B` post-death phase reached its end → the corpse is removed.
  bool corpseDone = false;
  bool get reapableCorpse => state == EnemyState.die && corpseDone;

  Enemy(this.type, this.handle, int tileX, int tileY, {int dir = Dir.down})
      : homeX = spriteAnchorX(tileX),
        homeY = spriteAnchorY(tileY),
        combat = Combatant(
          attack: type.attack,
          defence: type.defence,
          hitRate: type.hitRate,
          crit: type.crit,
          dodge: type.dodge,
          aiSub: type.aiSub,
          hp: type.hp,
        ),
        super(type.id, spriteAnchorX(tileX).toDouble(),
            spriteAnchorY(tileY).toDouble(),
            dir: dir, spritePath: type.spritePath, pngPath: type.pngPath) {
    // aj.a(int): the db row finishes the actor — speed (col30) and the aggro
    // half-extents (col31 × 16) overwrite the ctor defaults.
    speedX = type.speed;
    speedY = type.speed;
    aggroW = type.aggro;
    aggroH = type.aggro;
  }

  // Combat-state views (the fields moved into [combat]).
  int get hp => combat.hp;
  set hp(int v) => combat.hp = v;
  int get maxHp => combat.maxHp;
  int get iframes => combat.iframes; // aj.a:I
  set iframes(int v) => combat.iframes = v;
  bool get knockedDown => combat.knockedDown; // aj.a:Z
  set knockedDown(bool v) => combat.knockedDown = v;
  bool get invulnerable => combat.invulnerable; // aj.b:Z

  /// `f.k` — the current wander leg length (frames), rolled by the leash.
  int wanderDuration = 6;

  /// `aj.e()`'s i-frame tick: `if (a:I > 0) { a:I--; c:Z = false } else c:Z = true`.
  /// [canBeHit] (`c:Z`) is what `f.B()` gates on — true only when i-frames are 0,
  /// so a hit's `iframes = 3` blocks re-hits for the next 3 frames (one hit / 4).
  bool canBeHit = true;
  void tickIframes() {
    if (combat.iframes > 0) {
      combat.iframes--;
      canBeHit = false;
    } else {
      canBeHit = true;
    }
  }

  bool get isDead => state == EnemyState.die;

  void addHp(int delta) => combat.addHp(delta);

  /// The anim for the current state + facing.
  int get animIndexForState {
    switch (state) {
      case EnemyState.attack:
        return EnemyAnim.index(EnemyAnim.attack, dirSlot);
      case EnemyState.hurt:
        return EnemyAnim.index(EnemyAnim.hurt, dirSlot);
      case EnemyState.die:
        return EnemyAnim.index(EnemyAnim.die, dirSlot);
      case EnemyState.moveTo:
        return EnemyAnim.index(EnemyAnim.walk, dirSlot);
      default:
        return EnemyAnim.index(EnemyAnim.stand, dirSlot);
    }
  }
}

/// The `enemy.db` table, loaded once (`aj.a(int)` caches it in a static).
class EnemyDb {
  final DbTable table;
  const EnemyDb(this.table);

  EnemyType? type(int id) {
    final row = table.lookupId(id);
    return row == null ? null : EnemyType.fromRow(table, row);
  }
}

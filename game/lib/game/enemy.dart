import '../engine/camera.dart';
import '../formats/db.dart';
import 'actor.dart';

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
  final String spritePath; // row[21]
  final String pngPath; // row[22]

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
  });

  factory EnemyType.fromRow(DbTable db, List<String> r) => EnemyType(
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
        pngPath: r[22],
        aiSub: db.intAt(r, 24),
      );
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

  int hp; // aj.k:S
  int maxHp; // aj.i:S
  int state = EnemyState.idle; // x.k:B

  /// `x.q` / `x.r` — the body box. `map_addEnemy` sets 20×10 for both M5 types.
  int boxW = 20, boxH = 10;

  /// `aj.f:S` / `aj.g:S` — per-axis attack range (50×30 for AI class 1). NOT
  /// the same fields as `aj.f:B` (cooldown counter) / `aj.g:B` (wander counter),
  /// which CFR prints identically.
  int rangeX = 50, rangeY = 30;

  int cooldown = 0; // aj.f:B — counts down between swings
  int iframes = 0; // aj.a:I — gates f.B()'s scan via c:Z
  bool knockedDown = false; // aj.a:Z — suppresses damage, not the reaction
  bool invulnerable = false; // aj.b:Z — map_setPlayerInv; returns before damage

  Enemy(this.type, this.handle, int tileX, int tileY, {int dir = Dir.down})
      : homeX = spriteAnchorX(tileX),
        homeY = spriteAnchorY(tileY),
        hp = type.hp,
        maxHp = type.hp,
        super(type.id, spriteAnchorX(tileX).toDouble(),
            spriteAnchorY(tileY).toDouble(),
            dir: dir, spritePath: type.spritePath, pngPath: type.pngPath);

  bool get isDead => state == EnemyState.die;

  /// `aj.b(int)` (aj.java:962-970) — HP is ADDITIVE and clamped, and the clamp
  /// ORDER matters: `k += n; if (k<0) k=0; else if (k>i) k=i; k = max(m, k)`.
  /// `m` is the HP floor, written only by `map_getEnemyHp` → 0 for every M5
  /// enemy. Damage arrives NEGATIVE.
  void addHp(int delta) {
    hp += delta;
    if (hp < 0) {
      hp = 0;
    } else if (hp > maxHp) {
      hp = maxHp;
    }
  }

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

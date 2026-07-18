import '../engine/camera.dart';
import '../engine/rng.dart';
import '../formats/db.dart';
import '../formats/sprite.dart';
import 'actor.dart';
import 'effects.dart';
import 'enemy.dart';
import 'sprite_renderer.dart';

/// The skill-effect player (`ao`, 1114 lines) + the `f`-class effect entities
/// (hit sparks / drains), ported from bytecode — CFR collides ~10 fields named
/// `a` in `ao`, so every field read below was disambiguated against
/// `javap -p -c` descriptors (scratchpad ao_bytecode.txt / f_bytecode.txt).
///
/// One [SkillPlayer] = one cast of one skill.db row. It is **purely visual +
/// timing**: it owns `num` sprite copies, steps them through an anim list with
/// per-copy start delays, fires camera shakes, and dies. Damage lives in
/// `f.C()`, not here — and a cutscene NPC caster hits nothing at all, so the
/// wcww death intro (skills 13/17) is exactly this class plus shakes.

/// `af.b` / `af.c` — the design screen the type-28 grid is laid over.
const int kScreenW = 240, kScreenH = 320;

/// `t.a(int)` (t.java:35-55) — fixed-point sine, **period 1000** (milli-turns,
/// NOT degrees): quadrant folding at 250/500/750, then a 2-term Taylor series,
/// normalised by /1005000 so sin(250) == 1000 exactly. `ao` feeds it degrees
/// via `1000*deg/360`. Verified against the JDK oracle (scratchpad TrigRef).
int tSin(int n2) {
  var s = 1;
  n2 = n2.remainder(1000); // Java %: keeps sign; the guard below normalises
  if (n2 < 0) n2 += 1000;
  if (n2 > 250) {
    if (n2 < 500) {
      n2 = 500 - n2;
    } else if (n2 < 750) {
      s = -1;
      n2 -= 500;
    } else {
      s = -1;
      n2 = 1000 - n2;
    }
  }
  n2 = n2 * 3141 * 2 ~/ 1000;
  final n4 = n2 * n2 ~/ 1000;
  final l2 = n2 * 1000000 + n2 * (-n4 ~/ 6 * 1000 + n4 * n4 ~/ 120);
  return (l2 ~/ 1005000) * s;
}

/// `t.b(int)` — cosine as a quarter-turn phase shift.
int tCos(int n2) => tSin(n2 + 250);

/// `t.c(int)` (t.java:61-71) — Newton integer sqrt (9 → 3 for the 3×3 grid).
int tIsqrt(int n2) {
  var l2 = 0;
  if (n2 > 0) {
    l2 = 1;
    l2 = (l2 + n2 ~/ l2) ~/ 2;
    while (l2 * l2 > n2) {
      l2 = (l2 + n2 ~/ l2) ~/ 2;
    }
  }
  return l2;
}

/// `ao.a:[String]` (clinit) — spx → sprite base path: index 0 = "/skill",
/// i ≥ 1 = "/skill${i+1}" ("/skill2".."/skill13"). a[6]="/skill7", a[7]="/skill8",
/// a[11]="/skill12" (the shared effect sprite).
String skillSpritePath(int spx) => spx == 0 ? '/skill' : '/skill${spx + 1}';

/// One parsed skill.db row (`ao.a(int)` + the `a(int,String)` param parse).
/// Columns are 0-based row indices: name[1], damage-add[5], effect type[8],
/// frames[9], params[10].
class SkillDef {
  final int id;
  final String name;
  final int type; // e:B col8 — the placement/behaviour selector (效果类型)
  final List<int> anims; // a:[B — the expanded anim-id list
  final int spx; // sprite index into [skillSpritePath]
  final int num; // f:B — copy count (default 1)
  final int s; // g:B — orbit step (deg/frame) or px speed
  final int r; // f:S — radius px
  final int time; // c:S — hold time in frames; 0 = no repeat
  final int tre; // k:B — shake mode for the per-completion f.a(k,2,0)
  final int effspx, effact; // the end-burst sprite/anim (-1 = none; act def 5)

  // UNPORTED (f.C(), the damage/on-hit half — no reachable caster yet):
  // the dmg add (a:S col5, hit deals caster.n + this), the on-hit /skill12
  // anims ea1/ea2 (d:[B), the secondary anim list e:[B (types 13/17/18/19/25
  // — none shipped), and the t param b:Z (NOT a draw-layer switch: both
  // values y-sort with the actors through j's depth queue, see P26). Re-add
  // them WITH their consumers when f.C() is ported.

  SkillDef._(this.id, this.name, this.type, this.anims, this.spx, this.num,
      this.s, this.r, this.time, this.tre, this.effspx, this.effact);

  /// `ao.a(int)` + `a(int,String)`'s parse half. [facing] is the caster's
  /// `al.j` — multi-variant frame columns (split on '|') are per-facing.
  static SkillDef? load(DbTable? db, int id, {int facing = 0}) {
    final row = db?.lookupId(id);
    if (row == null) return null;
    final type = int.tryParse(row[8]) ?? 0;

    // Frames column. Special types keep the '|' halves as primary/secondary
    // lists; everything else picks ONE variant by facing and expands "N*M"
    // (anim N repeated M times): "0,1*4,2" → [0,1,1,1,1,2] (ao.java:85-118).
    List<int> expand(String s) {
      final out = <int>[];
      for (final tok in s.split(',')) {
        if (tok.isEmpty) continue; // t.a(String,char) skips empty segments
        final star = tok.indexOf('*');
        if (star < 0) {
          out.add(int.tryParse(tok) ?? 0);
        } else {
          final n = int.tryParse(tok.substring(0, star)) ?? 0;
          final m = int.tryParse(tok.substring(star + 1)) ?? 0;
          for (var i = 0; i < m; i++) {
            out.add(n);
          }
        }
      }
      return out;
    }

    List<int> anims;
    final framesCol = row[9];
    if (type == 13 || type == 17 || type == 18 || type == 19 || type == 25) {
      // Special types: the '|' halves are primary|secondary lists; only the
      // primary is consumed here (the secondary e:[B feeds the unported
      // f.C() retarget/alt paths — no shipped row is one of these types).
      anims = expand(framesCol.split('|')[0]);
    } else {
      final variants =
          framesCol.split('|').where((v) => v.isNotEmpty).toList();
      if (variants.isEmpty) return null;
      anims = expand(variants[facing % variants.length]);
    }
    if (anims.isEmpty) return null;

    // key=value param map (b:Ljava/util/Hashtable, cleared after init).
    final p = <String, int>{};
    for (final tok in row[10].split(',')) {
      final eq = tok.indexOf('=');
      if (eq <= 0) continue;
      p[tok.substring(0, eq)] = int.tryParse(tok.substring(eq + 1)) ?? 0;
    }
    int prm(String k, int def) => p[k] ?? def;

    return SkillDef._(
      id,
      row[1],
      type,
      anims,
      prm('spx', 0),
      prm('num', 1),
      prm('s', 0),
      prm('r', 0),
      prm('time', 0),
      prm('tre', 0),
      prm('effspx', -1),
      prm('effact', 5),
    );
  }
}

/// One of the skill's `x` copies (tagged `x.m = 7`, so the world update loop
/// skips it — [SkillPlayer.tick] is its only animator).
class SkillCopy {
  int x, y; // x.o / x.p — world pixels
  int vx = 0, vy = 0; // x.n / x.o — velocity bytes (0 for types 12/28)
  int angle = 0; // ao.a:[S entry — degrees (fed to tSin as 1000*deg/360)
  int listIdx = 0; // ao.b:[B — index into def.anims
  int delay = 0; // ao.c:[B — start-delay countdown
  bool visible = false; // ac.a:Z — delayed copies are hidden, not frozen
  final AnimPlayer ap;
  SkillCopy(this.x, this.y, this.ap);
}

/// `ao` proper. Construct + [init] at the script command (the original runs the
/// whole placement in the handler), then [tick] once per 80 ms frame — but note
/// the activation asymmetry the port keeps in `GameWorld`: `npcPlaySkill` ticks
/// immediately, `playSkill` waits for the player's cast anim to complete.
class SkillPlayer {
  final SkillDef def;
  final Actor caster;
  final Camera camera;
  final ScreenEffects fx;
  final JavaRandom rng;
  final SpriteSheet? Function(String base)? sheets;
  final List<Enemy> enemies;
  final bool enemiesVisible; // f.j — gates the type-28 snap-to-enemies

  bool active = true; // a:Z — false → GameWorld removes it
  int i = 0; // i:B — frame counter
  int r; // f:S — the (mutating: type 12 shrinks it) radius
  int centerX = 0, centerY = 0; // g:S/h:S — caster pos snapshot (type 12)
  List<SkillCopy?> copies = const [];

  // The end-burst (b:Lac): frozen at spawn, ticked only in the finish state.
  // Positioned in SCREEN coords (the original glues it to the screen).
  AnimPlayer? burst;
  int burstX = 0, burstY = 0;
  bool burstVisible = false;

  /// The sprite base every copy renders with (spx → path); the burst uses
  /// [burstBase]. The renderer resolves both to loaded art via the
  /// precomputed keys — never rebuild the key string per frame.
  final String spriteBase;
  late final String spriteKey = '$spriteBase.sprite';
  String? burstBase;
  String? burstKey;

  SkillPlayer(this.def, this.caster,
      {required this.camera,
      required this.fx,
      required this.rng,
      this.sheets,
      this.enemies = const [],
      this.enemiesVisible = false})
      : r = def.r,
        spriteBase = skillSpritePath(def.spx);

  /// `ao.a(int,String)`'s copy-creation + placement switch. Only types 12
  /// (collapsing ring — skill 13 "Doomsday") and 28 (screen-grid strikes —
  /// skill 17 "Lightning Storm") are placed exactly; other types fall back to
  /// the caster's anchor (their per-type placements are unported — the shared
  /// anim/lifetime tail below is exact for all of them).
  void init() {
    final sheet = sheets?.call(spriteBase);
    if (sheet == null) {
      active = false; // no art → the visual cannot play; finish silently
      return;
    }
    final cx = caster.x.round(), cy = caster.y.round();
    final anim0 = def.anims[0] < sheet.anims.length ? def.anims[0] : 0;
    copies = List.generate(
        def.num, (_) => SkillCopy(cx, cy, AnimPlayer(sheet, anim: anim0)));

    switch (def.type) {
      case 12:
      case 13:
        // Ring of radius r around the caster; angle 0 = straight below
        // (offset = (sin, cos)·r). Delays stagger 3 frames per copy.
        for (var n = 0; n < def.num; n++) {
          final c = copies[n]!;
          c.angle = n * (360 ~/ def.num) - 180;
          c.x = cx + tSin(1000 * c.angle ~/ 360) * r ~/ 1000;
          c.y = cy + tCos(1000 * c.angle ~/ 360) * r ~/ 1000;
          c.delay = n * 3;
        }
        centerX = cx;
        centerY = cy;
        break;
      case 28:
        // t.c(num)-column grid over the visible screen (+ camera, ±cell/3
        // jitter); with enemies shown (f.j) the first k slots snap to alive,
        // non-dying, ON-SCREEN enemies at (o, p+1). Delays i*4.
        final cols = tIsqrt(def.num);
        final cellW = kScreenW ~/ cols, cellH = kScreenH ~/ (cols + 1);
        final xs = List<int>.filled(def.num, 0);
        final ys = List<int>.filled(def.num, 0);
        for (var n = 0; n < def.num; n++) {
          xs[n] = cellW ~/ 2 +
              (n % cols) * cellW +
              rng.range(-cellW ~/ 3, cellW ~/ 3) +
              camera.x;
          ys[n] = cellH +
              cellH * (n ~/ cols) +
              rng.range(-cellH ~/ 3, cellH ~/ 3) +
              camera.y;
        }
        if (enemiesVisible) {
          var k = 0;
          for (final en in enemies) {
            // aj.b == 0 && aj.k != 5 && !f.a(x): alive, not dying, on-screen.
            if (en.hp <= 0 || en.state == EnemyState.die) continue;
            if (_offscreen(en)) continue;
            xs[k] = en.x.round();
            ys[k] = en.y.round() + 1;
            if (++k >= def.num) break;
          }
        }
        for (var n = 0; n < def.num; n++) {
          copies[n]!
            ..x = xs[n]
            ..y = ys[n]
            ..delay = n * 4;
        }
        break;
      default:
        // TODO: exact placements for types 1-11/14-27/29/30 when a ported map
        // needs them; copies sit on the caster until then.
        break;
    }

    // End-burst (ao.java:176-181): effspx≠-1 → its sprite, anim effact, hidden.
    if (def.effspx != -1) {
      burstBase = skillSpritePath(def.effspx);
      burstKey = '${burstBase!}.sprite';
      final bs = sheets?.call(burstBase!);
      if (bs != null && def.effact >= 0 && def.effact < bs.anims.length) {
        burst = AnimPlayer(bs, anim: def.effact);
      }
    }
  }

  /// `f.a(x)` (f.java:451-468) — true when the entity's current-frame box is
  /// fully outside the camera's 240×320 window (inclusive AABB, like t.a).
  bool _offscreen(Enemy en) {
    final sheet = en.bodySheet;
    final frame = en.bodyFrame;
    if (sheet == null) return true; // x.c == null → offscreen
    final fr = sheet.frames[frame];
    final w = fr.width, h = fr.height; // ac.m()/ac.n()
    return !aabbOverlap(en.x.round() - (w >> 1), en.y.round() - h, w, h,
        camera.x, camera.y, kScreenW, kScreenH);
  }

  /// `ao.a()` — one 80 ms frame. Movement switch (only type 12 here; 28 has no
  /// case — bolts never move), then the shared per-copy tail, then the finish.
  void tick() {
    if (!active) return;
    // ao.i is a BYTE: `(byte)(i + 1)` wraps 127 → −128, and the type-12
    // gates (i == time / i <= time) depend on it for skills that outlive
    // 127 frames. The shipped casts finish in ≤ ~58 ticks, but keep the
    // wrap so longer ported skills diverge exactly like the original.
    i = (i + 1).toSigned(8);

    if (def.type == 12) {
      if (i == def.time) fx.setTremor(2, 1, 0); // shake starts, runs unbounded
      if (i > def.time) {
        for (var n = 0; n < def.num; n++) {
          final c = copies[n];
          // Copies already on the LAST anim-list entry stop orbiting.
          if (c == null || c.listIdx == def.anims.length - 1) continue;
          c.x = centerX + tSin(1000 * c.angle ~/ 360) * r ~/ 1000;
          c.y = centerY + tCos(1000 * c.angle ~/ 360) * r ~/ 1000;
          c.angle += def.s;
          if (def.s > 0) {
            if (c.angle >= 360) c.angle -= 360;
          } else if (c.angle <= 0) {
            c.angle += 360;
          }
        }
        // The ring shrinks 3 px/frame (negative r mirrors through the center
        // for the last copies — faithful). f:S is a SHORT: keep its wrap.
        r = (r - 3).toSigned(16);
      }
    }

    var gone = 0;
    for (var n = 0; n < def.num; n++) {
      final c = copies[n];
      if (c == null) {
        gone++;
        continue;
      }
      if (c.delay != 0) {
        c.delay--;
        c.visible = false;
        continue;
      }
      c.ap.step(80); // x.e(): tick the clone; type-0 anims = 1 frame/call
      c.visible = true;
      c.x += c.vx;
      c.y += c.vy;

      // ac.c() has latch side effects — exactly ONE call per copy per tick,
      // exactly like the original's control flow.
      final cycled = c.ap.loopComplete();

      if (def.type == 12 && i < def.time) {
        // Frozen phase: every completed cycle re-pins to anim-list entry 1.
        if (!cycled) continue;
        c.listIdx = 1;
        _setCopyAnim(c);
        continue;
      }
      if (def.type == 28 && c.listIdx == 1 && c.ap.frame < 2) {
        fx.setTremor(1, 4, 0); // the impact's first 2 frames pulse the shake
      }

      if (!cycled) continue;
      if (def.type != 2 && def.type != 12) {
        fx.setTremor(def.tre, 2, 0); // per-completion shake (tre; 0 = stop)
      }
      c.listIdx++;
      if (c.listIdx < def.anims.length) {
        _setCopyAnim(c);
        continue;
      }
      if (def.type == 13) {
        c.delay = 127; // park (the dead type-13 retarget path)
        gone++;
        continue;
      }
      if (def.time == 0 || i > def.time) {
        _removeCopy(n);
        continue;
      }
      c.listIdx = 0; // still inside the hold time: restart the list
      _setCopyAnim(c);
    }

    // Finish (`gone == num`): tick the burst to completion, then die. The
    // type-13 enemy-retarget block is dead code for the shipped db — skipped.
    if (gone == def.num) {
      final b = burst;
      if (b != null) {
        b.step(80);
        if (b.loopComplete()) {
          fx.setTremor(0, 2, 0);
          active = false;
        }
      } else {
        fx.setTremor(0, 2, 0);
        active = false;
      }
    }
  }

  void _setCopyAnim(SkillCopy c) {
    final a = def.anims[c.listIdx];
    if (a >= 0 && a < c.ap.animCount) c.ap.setAnim(a);
  }

  /// `ao.b(int)` — remove copy [n]. Type 12's copy 0 hands off to the burst:
  /// shake, then the burst appears at the copy's SCREEN position +30 px Y and
  /// stays glued to the screen (the original stores post-camera coords).
  void _removeCopy(int n) {
    final c = copies[n];
    if (c == null) return;
    if (def.type == 1 && burst != null) {
      burstX = c.x - camera.x;
      burstY = c.y - camera.y;
      burstVisible = true;
    } else if (def.type == 12 && n == 0 && burst != null) {
      fx.setTremor(def.tre, 4, 0);
      burstX = c.x - camera.x;
      burstY = c.y - camera.y + 30;
      burstVisible = true;
    }
    copies[n] = null;
  }
}

/// One scripted/combat effect entity — a clone of the shared `/skill12`
/// template (`f.a:Lac`, loaded from `ao.a[11]`): `f.a(layer, anim, target,
/// loops)` at f.java:3619-3637. The position is captured at spawn (it does NOT
/// follow the target); [loops] is `ac.b:B` — full anim cycles before removal.
class FxEffect {
  final int x, y; // world pixels
  final AnimPlayer ap;
  int loops;
  FxEffect(this.x, this.y, this.ap, this.loops);
}

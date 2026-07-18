import '../engine/rng.dart';
import 'actor.dart';
import 'enemy.dart';

/// The player anchor + body box the AI reads (`f.a.o/p/q/r`).
class AiTarget {
  final double x, y; // f.a.o / f.a.p
  final int boxW, boxH; // f.a.q / f.a.r
  const AiTarget(this.x, this.y, {this.boxW = 20, this.boxH = 20});
}

/// Enemy AI + per-frame state progression (M5). Ported from:
///   * `f.a(aj, sub, tx, ty)` (f.java:3986) — aggro / attack-band / attack /
///     chase-or-leash. Called from the hit scan with a surround slot as (tx,ty).
///   * `f.a(aj, tx, ty)` (f.java:4049) — chase.
///   * `f.c(aj)` (f.java:4076) — leash.
///   * `aj.i()` (aj.java:740) — hurt: play the FULL hurt anim, then die or idle.
///   * `aj.g()` (aj.java:415) — die: play the death anim, then the corpse goes.
///
/// Field-collision landmines (all resolved via the verified spec + bytecode):
/// `aj.f` is BOTH the cooldown counter (`f:B`) and the X attack range (`f:S`);
/// `aj.g` is the wander counter (`g:B`) and the Y range (`g:S`); `aj.e` is the
/// STATIC threshold 30 and the instance aggro half-height. See enemy.dart.
///
/// [U] Movement/O4: chase/leash set facing + state; the actual per-axis step
/// toward the target is a naive move (the shipped map is open field). The
/// pixel-exact path needs the J2ME-Loader oracle — the RNG draws and state
/// transitions here do not.

/// `aj.a(px, py, hw, hh)` — the aggro predicate, INVERTED: TRUE when the player
/// is OUTSIDE the box (`abs > hw || abs > hh`). Note the asymmetry: the player's
/// raw feet-y vs the enemy's CENTRE (`p - r/2`), integer division.
bool _outsideBox(Enemy e, AiTarget p, int hw, int hh) =>
    (p.x - e.x).abs() > hw || (p.y - (e.y - e.boxH / 2)).abs() > hh;

/// `f.a(aj, sub, tx, ty)` — the melee brain. Runs while the enemy is in an AI
/// state (idle/moveTo); attack/hurt/die/emerge are handled by [tickEnemyState].
void runMeleeAi(Enemy e, int sub, double tx, double ty, AiTarget p, JavaRandom rng) {
  // State 4 (hurt) / 5 (die) are handled elsewhere; the brain no-ops there,
  // but the hurt-cooldown reseed (k==4) is part of THIS method in the source.
  if (e.state == EnemyState.hurt) {
    if (sub == 1) {
      e.chase = 0;
      e.cooldown = 0;
    } else if (e.cooldown < sub * 4 + 2) {
      e.cooldown = rng.range(sub * 4 + 2, sub * 5 + 5); // ← RNG
    }
    return;
  }
  if (e.state == EnemyState.die) return;
  if (sub == 0 || sub == 10) return; // passive (10 unreachable: i = col24 % 10)

  // f.a.l == 0 is a vestigial always-false gate → always pass.
  if (!_outsideBox(e, p, e.aggroW, e.aggroH)) {
    e.cooldown++; // f:B++
    var attack = false;

    // HORIZONTAL band (parenthesised, true centre-to-centre).
    if ((p.x - e.x).abs() < e.rangeX &&
        (p.y - p.boxH / 2 - (e.y - e.boxH / 2)).abs() < e.boxH / 2 + 2) {
      e.dir = (e.x - p.x <= 0) ? Dir.right : Dir.left;
      if (e.cooldown >= Enemy.cooldownReady) attack = true;
    }
    // VERTICAL band — NOT parenthesised in the source (a genuine bug: the y term
    // is `playerY - r/2 - enemyY - r/2`, biased by +r). Port verbatim.
    else if ((p.y - p.boxH / 2 - e.y - e.boxH / 2).abs() < e.rangeY &&
        (p.x - e.x).abs() < e.boxW / 2 + 2) {
      e.dir = (e.y - p.y <= 0) ? Dir.down : Dir.up;
      if (e.cooldown >= Enemy.cooldownReady) attack = true;
    }

    e.wander = 0; // g:B = 0
    if (attack) {
      e.state = EnemyState.attack; // l(2)
      e.cooldown = 0;
      e.chase = 0;
      // The stagger-on-attack-start roll (victim = the enemy itself starting a
      // swing). Type 85 is i==4 → t.d(10) < 7.
      if (sub == 3) {
        if (rng.d(10) < 3) e.iframes = Enemy.t + 1;
      } else if (sub == 4) {
        if (rng.d(10) < 7) e.iframes = Enemy.t + 1;
      } else if (sub == 5) {
        e.iframes = Enemy.t + 1;
      }
    } else if (e.chase > 20) {
      _chase(e, tx, ty, p);
    }
    e.chase++;
  } else {
    _leash(e, p, rng);
  }
}

/// `f.a(aj, tx, ty)` (f.java:4049) — close on the surround slot; give up after
/// 100 frames of chasing.
void _chase(Enemy e, double tx, double ty, AiTarget p) {
  if (e.chase > 100) {
    e.chase = 0;
    _standIfState1(e);
    return;
  }
  e.cooldown = Enemy.cooldownReady; // attack instantly ready on arrival
  if (e.state != EnemyState.moveTo) {
    e.state = EnemyState.moveTo;
  }
  // Axis-greedy facing with a 2px deadband; the X branches gate on the player's
  // feet-y, not ty (faithful).
  if (e.x - tx <= -e.boxW / 2 + 2 && (e.y - p.y).abs() > e.boxH) {
    e.dir = Dir.right;
  } else if (e.x - tx > e.boxW / 2 - 2 && (e.y - p.y).abs() > e.boxH) {
    e.dir = Dir.left;
  } else if (e.y - ty <= -e.boxH / 2 + 2) {
    e.dir = Dir.down;
  } else if (e.y - ty > e.boxH / 2 - 2) {
    e.dir = Dir.up;
  } else {
    _standIfState1(e);
    return;
  }
  // [U] O4: naive per-axis step toward the target in the chosen facing.
  // The step is the enemy's OWN speed: aj.a(int) inits n=o=4 then OVERWRITES
  // both from enemy.db col30 移动速度 (goblin id 1 → 3, sis id 85 → 4).
  final speed = e.speedX;
  switch (e.dir) {
    case Dir.right:
      e.x += speed;
      break;
    case Dir.left:
      e.x -= speed;
      break;
    case Dir.down:
      e.y += speed;
      break;
    case Dir.up:
      e.y -= speed;
      break;
  }
}

/// `f.c(aj)` (f.java:4076) — outside aggro: wander near home, then walk back.
/// Global `f.k` (the shared wander duration) is a per-enemy field here; the
/// original's cross-enemy sharing is a quirk not worth reproducing for 2 goblins.
void _leash(Enemy e, AiTarget p, JavaRandom rng) {
  e.chase = 0;
  e.wander++;
  e.cooldown = Enemy.cooldownReady;
  // Inside the 64×64 box centred on the spawn anchor?
  const j = 64;
  final inside = _aabb(e.x.round(), e.y.round(), 1, 1, e.homeX - j ~/ 2,
      e.homeY - j ~/ 2, j, j);
  if (inside) {
    if (e.state != EnemyState.moveTo && e.wander >= 20) {
      if (rng.range(0, 100) > 50) return; // ← RNG (1 draw)
      e.wander = 0;
      e.dir = rng.range(0, 3); // ← RNG
      e.wanderDuration = rng.range(6, 10); // ← RNG (f.k)
      e.state = EnemyState.moveTo;
    } else if (e.wander >= e.wanderDuration) {
      _standIfState1(e);
    }
  } else if (e.wander >= 10) {
    // f.c(aj): q:Z=1, k:B=1 + aj.e(R,S) — that only writes the WALK TARGET
    // (al.t/u); the enemy WALKS home over frames, it never teleports.
    e.returningHome = true;
    e.state = EnemyState.moveTo;
    final sx = e.speedX.toDouble(), sy = e.speedY.toDouble();
    if (e.x < e.homeX) {
      e.x = (e.x + sx).clamp(e.x, e.homeX.toDouble());
      e.dir = Dir.right;
    } else if (e.x > e.homeX) {
      e.x = (e.x - sx).clamp(e.homeX.toDouble(), e.x);
      e.dir = Dir.left;
    } else if (e.y < e.homeY) {
      e.y = (e.y + sy).clamp(e.y, e.homeY.toDouble());
      e.dir = Dir.down;
    } else if (e.y > e.homeY) {
      e.y = (e.y - sy).clamp(e.homeY.toDouble(), e.y);
      e.dir = Dir.up;
    }
    if (e.x == e.homeX && e.y == e.homeY) {
      e.returningHome = false;
      e.state = EnemyState.idle;
    }
  }
}

/// `aj.a(false)` — the CONDITIONAL reset: only drops out of state 1 (moveTo).
void _standIfState1(Enemy e) {
  if (e.state == EnemyState.moveTo) e.state = EnemyState.idle;
}

/// `t.a(int×8)` — the inclusive AABB (t.java:383), reused for the leash box.
bool _aabb(int ax, int ay, int aw, int ah, int bx, int by, int bw, int bh) {
  if (aw == 0 || ah == 0 || bw == 0 || bh == 0) return false;
  return ax <= bx + bw && bx <= ax + aw && ay <= by + bh && by <= ay + ah;
}

/// `aj.e()`'s per-state progression for the anim-driven states. [tickIframes]
/// (i-frame decrement) is done by the caller before this. Returns true if the
/// enemy just transitioned to a NEW state this frame.
///
/// Only the states with anim-completion transitions live here: attack→(back to
/// AI), hurt→die/idle, die→corpse. The AI states (idle/moveTo) are driven by
/// [runMeleeAi]; emerge counts down to idle.
void tickEnemyState(Enemy e) {
  switch (e.state) {
    case EnemyState.emerge:
      // The spawn-fx state; when its anim finishes, become idle and hittable.
      if (e.bodyAnimDone) e.state = EnemyState.idle;
      break;
    case EnemyState.attack:
      // The swing plays out; when done, hand back to the AI (idle) so the next
      // aggro cycle can re-trigger. (Combo chaining is player-only.)
      if (e.bodyAnimDone) e.state = EnemyState.idle;
      break;
    case EnemyState.hurt:
      // aj.i(): the FULL hurt anim plays; on its last frame, die (HP<=0) or idle.
      if (e.bodyAnimDone) {
        e.knockedDown = false; // this.a = false
        if (e.hp <= 0) {
          e.state = EnemyState.die; // k:B = 5
        } else {
          e.state = EnemyState.idle; // a(true)
        }
      }
      break;
    case EnemyState.die:
      // aj.g(): the death anim plays; when it completes, the corpse is removed.
      if (e.bodyAnimDone) e.corpseDone = true;
      break;
  }
}

import '../engine/rng.dart';

/// A participant in the damage formula — the stat surface `f.a(x, aj)` touches.
/// Both enemies and the player are `aj`s in the original; this is the subset
/// the formula reads/writes. Every stat is a signed 16-bit field in the engine
/// (CFR's `(byte)` casts on v/w/x/z/A are artifacts — the descriptors are `:S`).
class Combatant {
  int attack; // x.v — added as damage
  int defence; // x.z — subtracted
  int hitRate; // x.w — the attacker's chance to beat the victim's dodge roll
  int crit; // x.x — per-mille crit chance
  int dodge; // aj.A — per-mille dodge chance

  int aiSub; // aj.i — the victim's reaction branch (stagger only for 4/5)

  int hp; // aj.k:S
  int maxHp; // aj.i:S
  int hpFloor; // aj.m:S — written only by map_getEnemyHp → 0 for M5

  bool knockedDown = false; // aj.a:Z — suppresses damage, not the reaction
  bool invulnerable = false; // aj.b:Z — map_setPlayerInv; returns before damage
  int iframes = 0; // aj.a:I

  Combatant({
    required this.attack,
    required this.defence,
    this.hitRate = 0,
    this.crit = 0,
    this.dodge = 0,
    this.aiSub = 1,
    required this.hp,
    int? maxHp,
    this.hpFloor = 0,
  }) : maxHp = maxHp ?? hp;

  /// `aj.b(int)` (aj.java:962-970) — HP is ADDITIVE and clamped; the clamp
  /// ORDER matters. Damage arrives NEGATIVE.
  void addHp(int delta) {
    hp += delta;
    if (hp < 0) {
      hp = 0;
    } else if (hp > maxHp) {
      hp = maxHp;
    }
    if (hp < hpFloor) hp = hpFloor;
  }
}

/// The outcome of one resolved hit — enough to trace-diff against the oracle.
class HitResult {
  final bool dodged;
  final bool crit;
  final bool staggered; // the reaction knocked the victim down THIS hit
  final int damage; // the (negative) delta actually applied, or 0
  final int victimHp; // HP after
  const HitResult(
      this.dodged, this.crit, this.staggered, this.damage, this.victimHp);
}

/// `f.a(x attacker, aj victim)` (f.java:3655-3730), ported verbatim including
/// the draw ORDER and COUNT, which are the trace-parity contract.
///
/// Draws (one `t.d` each):
///   1. dodge roll 1 — ALWAYS
///   2. dodge roll 2 — ONLY if roll1 < dodge (Java `&&` short-circuit; eager
///      evaluation desyncs every hit against a low-dodge foe)
///   3. stagger roll — only when the player attacks a victim with aiSub 4 or 5
///   4. crit roll — ALWAYS, unless the hit was dodged (that path returns early)
///
/// [isDeadEnabled] is `t.b` (config.ini `isDead`); a non-player attacker is a
/// no-op when it is false.
HitResult resolveHit(Combatant attacker, Combatant victim, JavaRandom rng,
    {required bool attackerIsPlayer, bool isDeadEnabled = true}) {
  if (!attackerIsPlayer && !isDeadEnabled) {
    return HitResult(false, false, false, 0, victim.hp);
  }
  // Hard invuln — BEFORE any roll, damage or reaction.
  if (victim.invulnerable) {
    return HitResult(false, false, false, 0, victim.hp);
  }

  // Dodge — two-stage, short-circuited.
  var n = rng.d(1000); // draw 1 (always)
  if (n < victim.dodge && (n = rng.d(1000)) >= attacker.hitRate) {
    // draw 2 only reached because roll1 < dodge; a high enough roll2 dodges.
    return HitResult(true, false, false, 0, victim.hp); // floats "0", no crit draw
  }

  // Reaction (player attacker only): a stagger roll can knock the victim down,
  // which then SKIPS this hit's damage below.
  if (attackerIsPlayer) {
    if (victim.aiSub != 2 && victim.aiSub != 3) {
      if (victim.aiSub == 4) {
        if (rng.d(10) < 3) {
          victim.knockedDown = true;
          victim.iframes = 5;
        }
      } else if (victim.aiSub == 5 && rng.d(10) < 5) {
        victim.knockedDown = true;
        victim.iframes = 5;
      }
    }
  }

  // Base damage — stored negative, at least 1.
  var dmg = -(attacker.attack - victim.defence);
  if (dmg >= 0) dmg = -1;

  // Crit — always drawn for a non-dodged hit.
  final critRoll = rng.d(1000);
  var crit = false;
  if (critRoll < attacker.crit) {
    dmg *= 2;
    crit = true;
  }

  // Apply — skipped entirely while the knockdown flag is set (so a stagger that
  // fired this hit means no damage this hit).
  final staggered = victim.knockedDown;
  if (!victim.knockedDown) {
    victim.addHp(dmg);
    return HitResult(false, crit, staggered, dmg, victim.hp);
  }
  return HitResult(false, crit, staggered, 0, victim.hp);
}

import '../engine/rng.dart';
import '../formats/db.dart';
import '../formats/sprite.dart';
import 'actor.dart';
import 'enemy.dart';
import 'sprite_renderer.dart';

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

/// A spark spawned by a connecting hit — `f.a(0, 5, victim, 1)` puts
/// `/skill12.sprite` anim 5 on the victim, ONE loop. [x]/[y] are the spawner's
/// layer-0 anchor: the victim's mid-body `(o, p − curFrameHeight/2)` —
/// feed them straight to `GameWorld.spawnEffectAt(0, animIndex, x, y, 1)`.
class HitSpark {
  final double x, y;
  final int animIndex;
  const HitSpark(this.x, this.y, this.animIndex);
}

/// Apply the prologue starting loadout — the Sergeant Major's gifts
/// (`npc_sgz.s`: `map_wearEquip(0,1,…)` novice sword + `(1,26,…)` leather
/// armour) — reading the REAL stats from the DBs, not invented constants.
///
/// **This is the hardcoded fix for O1**, chosen over porting the full `r`
/// equipment class (proficiency progression, the weapon-roll O2, skill grants
/// at proficiency 2/5, the equip menu, doffEquip). Those are only 5 script
/// calls game-wide (3 in the prologue, 2 in one boss map) and O2 needs the
/// J2ME-Loader oracle — deferred as its own milestone. `map_wearEquip` stays a
/// stub; this helper gives the player the prologue loadout directly so First
/// Blood plays with the intended numbers.
///
///   weapon.db  item 1  (新手剑 novice sword): col8 初始攻击力 +5, col19 暴击率 +15
///   recovery.db item 26 (皮甲 leather armour): col8 物品等级防御力 +8, col7 闪避 +15
///
/// So the player becomes attack 10 / defence 8 / crit 15 / dodge 15 — 6 dmg per
/// hit into an 80 HP goblin (~14 hits) instead of 1 (O1's absurd 80).
void applyStartingLoadout(Combatant player, DbTable weapon, DbTable recovery) {
  final sword = weapon.lookupId(1);
  if (sword != null) {
    player.attack += weapon.intAt(sword, 8); // 初始攻击力
    player.crit += weapon.intAt(sword, 19); // 暴击率
  }
  final armour = recovery.lookupId(26);
  if (armour != null) {
    player.defence += recovery.intAt(armour, 8); // 物品等级防御力 (r.java:542: z += i)
    player.dodge += recovery.intAt(armour, 7); // 闪避
  }
}

/// The player→enemy hit scan — the port of `f.B()`'s player half (f.java:3560+
/// / spec §3.7). **There is NO attack-state check**: the player damages any
/// hittable enemy whose body overlaps the player's `/effect.sprite` CURRENT
/// frame. Idle/walk effect frames carry empty collision rects, so they simply
/// cannot connect — the gate is entirely data-driven by the anim.
///
/// [effectSheet]/[effectFrame] are the player's effect overlay; [px]/[py] its
/// world anchor. Each hittable enemy that overlaps takes one [resolveHit] and
/// is put into i-frames (`iframes = 3` → hittable again on the 4th frame).
/// Returns the sparks to play.
List<HitSpark> scanPlayerHits(
  SpriteSheet effectSheet,
  int effectFrame,
  double px,
  double py,
  Combatant player,
  List<Enemy> enemies,
  JavaRandom rng, {
  int sparkAnim = 5,
  int playerDir = Dir.down,
  int playerBoxW = 20,
  int playerBoxH = 10,
}) {
  final sparks = <HitSpark>[];
  final erect = effectSheet.frames[effectFrame].rect0;
  if (erect == null || erect[2] == 0 || erect[3] == 0) return sparks; // no volume this frame

  // Iterate BACKWARDS like the engine's vector scan.
  for (var i = enemies.length - 1; i >= 0; i--) {
    final en = enemies[i];
    // Skip list: dying/emerging/dead, and (M5-relevant) already in i-frames.
    if (en.state == EnemyState.die || en.state == EnemyState.emerge) continue;
    if (!en.canBeHit) continue; // c:Z — enemy is mid-i-frame
    final bodyFrame = _bodyFrame(en);
    if (bodyFrame == null) continue;
    // f.B(): the facing-dependent BROAD phase (player.a(enemy)) runs FIRST —
    // facing U/D: the X bands must touch; facing L/R: the body-CENTRE Y delta
    // must fit — before the sprite volumes are even tried.
    final vertical = playerDir == Dir.up || playerDir == Dir.down;
    if (vertical) {
      if ((en.x - px).abs() > playerBoxW / 2 + en.boxW / 2) continue;
    } else {
      if (((py - playerBoxH / 2) - (en.y - en.boxH / 2)).abs() >
          playerBoxH / 2 + en.boxH / 2) {
        continue;
      }
    }
    if (!spritesCollide(effectSheet, effectFrame, px.round(), py.round(),
        en.bodySheet!, bodyFrame, en.x.round(), en.y.round())) {
      continue;
    }
    // f.a(x,aj): a:I = 3 is written BEFORE the stagger roll — a stagger
    // OVERWRITES it with 5, so the staggered victim keeps the longer window.
    en.iframes = 3;
    final r = resolveHit(player, en.combat, rng, attackerIsPlayer: true);
    // EVERY non-dodged hit staggers the victim into hurt (l(4)) facing the
    // attacker (aj2.j = playerDir ^ 1), not just the killing blow. (The
    // aiClass==3 && aiSub!=6 slide-table bypass has no M5 rows.)
    if (!r.dodged) {
      en.state = EnemyState.hurt;
      en.dir = playerDir ^ 1; // U↔D, L↔R — face the attacker
    }
    // The effect spawner's anchor: mid-body of the victim's CURRENT frame
    // (f.a(IILx;I)V layer 0: (o, p − x.c.n()/2)).
    sparks.add(HitSpark(en.x,
        en.y - en.bodySheet!.frames[bodyFrame].height ~/ 2, sparkAnim));
  }
  return sparks;
}

/// The enemy's current body frame, if its sheet + frame are known. The caller
/// wires [Enemy.bodySheet]/[Enemy.bodyFrame] from the render layer (the same
/// AnimPlayer that draws it), so the hit test uses the exact drawn frame.
int? _bodyFrame(Enemy en) =>
    en.bodySheet == null ? null : en.bodyFrame;

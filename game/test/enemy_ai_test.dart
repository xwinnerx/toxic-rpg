import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/enemy_ai.dart';

// M5 steps 9-10: the melee AI (aggro/attack/chase/leash) and the death cycle.
// Behaviour (pixel-exact chase) is oracle-pending; what IS verifiable — state
// transitions, the 30-frame cooldown, RNG draw counts, and the hurt→die→corpse
// sequence — is locked here.
const _root = '..';

EnemyDb _db() => EnemyDb(DbTable.parse(
    File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db').readAsBytesSync()));

Enemy _spawn(int typeId, {int tx = 10, int ty = 10}) =>
    Enemy(_db().type(typeId)!, 1, tx, ty);

void main() {
  test('an enemy far from the player leashes, not aggros', () {
    final e = _spawn(1)..state = EnemyState.idle;
    final farPlayer = AiTarget(e.x + 500, e.y + 500);
    runMeleeAi(e, e.type.aiSub, farPlayer.x, farPlayer.y, farPlayer, JavaRandom(1));
    // Leash: outside the 64px home box, wander++ toward the return-home path.
    expect(e.state, anyOf(EnemyState.idle, EnemyState.moveTo));
    expect(e.wander, greaterThan(0));
  });

  test('an in-band enemy does not swing instantly but does swing (cooldown)', () {
    final e = _spawn(1)..state = EnemyState.idle;
    // Player right on top of the goblin → inside aggro and the attack band.
    final p = AiTarget(e.x, e.y);
    final rng = JavaRandom(1);

    runMeleeAi(e, e.type.aiSub, p.x, p.y, p, rng); // frame 0
    expect(e.state, isNot(EnemyState.attack),
        reason: 'cooldown 0 → no instant swing');

    var attacked = false;
    for (var f = 1; f < 40 && !attacked; f++) {
      runMeleeAi(e, e.type.aiSub, p.x, p.y, p, rng);
      if (e.state == EnemyState.attack) attacked = true;
    }
    // Chase sets cooldown=30 on engage, so the swing lands well within 40 frames.
    expect(attacked, isTrue, reason: 'an in-band enemy eventually swings');
    expect(e.cooldown, 0, reason: 'the swing resets the cooldown');
  });

  test('type 85 (aiSub 4) rolls the attack-start stagger; the draw is counted',
      () {
    // Drive to the attack trigger and check the RNG advanced by the stagger
    // roll (t.d(10) for i==4). Compare draw count with vs without the branch.
    final rng = JavaRandom(5);
    final e = _spawn(85)..state = EnemyState.idle;
    final p = AiTarget(e.x, e.y);
    e.cooldown = 30; // pre-arm so the very next in-band frame attacks
    final before = rng.draws;
    runMeleeAi(e, e.type.aiSub, p.x, p.y, p, rng);
    expect(e.state, EnemyState.attack);
    expect(rng.draws - before, 1, reason: 'aiSub 4 draws exactly one t.d(10)');
  });

  test('the leash re-roll consumes 1 or 3 draws (t.a(0,100) then maybe 2 more)',
      () {
    // Sit inside the home box, wander >= 20, in idle → the re-roll fires.
    final e = _spawn(1)
      ..state = EnemyState.idle
      ..wander = 25;
    final farPlayer = AiTarget(e.x + 999, e.y + 999); // ensure leash (outside aggro)
    final rng = JavaRandom(3);
    final before = rng.draws;
    runMeleeAi(e, e.type.aiSub, farPlayer.x, farPlayer.y, farPlayer, rng);
    final n = rng.draws - before;
    expect(n == 1 || n == 3, isTrue,
        reason: '>50 → 1 draw (skip); else 3 (dir + wander duration)');
  });

  test('hurt plays fully, THEN transitions: die on HP<=0, idle otherwise', () {
    // HP > 0: hurt → idle when the anim finishes.
    final live = _spawn(1)
      ..state = EnemyState.hurt
      ..bodyAnimDone = false;
    tickEnemyState(live);
    expect(live.state, EnemyState.hurt, reason: 'mid-anim → still hurt');
    live.bodyAnimDone = true;
    tickEnemyState(live);
    expect(live.state, EnemyState.idle, reason: 'anim done, HP>0 → idle');

    // HP <= 0: hurt → die (death is decided at the END of the hurt anim).
    final dying = _spawn(1)
      ..state = EnemyState.hurt
      ..hp = 0
      ..bodyAnimDone = true;
    tickEnemyState(dying);
    expect(dying.state, EnemyState.die);
  });

  test('the corpse is reaped only after the death anim completes', () {
    final e = _spawn(1)
      ..state = EnemyState.die
      ..bodyAnimDone = false;
    tickEnemyState(e);
    expect(e.reapableCorpse, isFalse, reason: 'death anim still playing');
    e.bodyAnimDone = true;
    tickEnemyState(e);
    expect(e.reapableCorpse, isTrue, reason: 'anim done → corpse removed');
  });

  test('emerge (spawnFx) becomes idle-and-hittable when its anim finishes', () {
    final e = _spawn(85)..state = EnemyState.emerge;
    tickEnemyState(e);
    expect(e.state, EnemyState.emerge);
    e.bodyAnimDone = true;
    tickEnemyState(e);
    expect(e.state, EnemyState.idle);
  });
}

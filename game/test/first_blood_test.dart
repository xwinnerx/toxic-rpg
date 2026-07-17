import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/combat.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/enemy_ai.dart';
import 'package:toxic_rpg/game/world.dart';

// M5 step 10: First Blood is PLAYABLE end-to-end — the player can kill a goblin,
// it plays hurt → dies → is reaped. Uses the real enemy.db + effect/dj sprites.
const _root = '..';

SpriteSheet _sheet(String n) =>
    SpriteSheet.parse(File('$_root/heroes-of-warcraft-dota/$n').readAsBytesSync());

int _liveFrame(SpriteSheet s) => s.frames.indexWhere(
    (f) => f.rect0 != null && f.rect0![2] != 0 && f.rect0![3] != 0);

void main() {
  test('the player kills a goblin: hurt → die → reaped', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final ef = _liveFrame(effect);
    final bf = _liveFrame(dj);

    final w = GameWorld()
      ..enemyDb = EnemyDb(DbTable.parse(File(
              '$_root/heroes-of-warcraft-dota/gamedb/enemy.db')
          .readAsBytesSync()))
      ..enemiesRun = false; // freeze the AI so the goblin sits still to be hit
    final type = w.enemyDb!.type(1)!;
    final goblin = Enemy(type, 1, 10, 10)
      ..bodySheet = dj
      ..bodyFrame = bf;
    w.enemies.add(goblin);
    // Co-locate the goblin with the player so the swing connects.
    goblin
      ..x = w.player.x
      ..y = w.player.y;

    final player = Combatant(attack: 5, defence: 0, hitRate: 100, hp: 100);
    final rng = JavaRandom(1);

    var frames = 0;
    var landed = 0;
    // Swing every frame; i-frames gate to one hit per 4. Drive the world's
    // combat step (i-frames + state progression) each frame, and feed the
    // enemy's anim-done from the render layer's perspective (once HP hits 0 the
    // hurt/die anims complete after a few frames — simulate that).
    while (w.enemies.isNotEmpty && frames < 5000) {
      frames++;
      // The player's swing scan (render-driven in the app).
      if (goblin.state == EnemyState.idle || goblin.state == EnemyState.moveTo) {
        final hits = scanPlayerHits(
            effect, ef, w.player.x, w.player.y, player, w.enemies, rng);
        if (hits.isNotEmpty) landed++;
      }
      // When the goblin is hit its HP drops; a landed hit doesn't change state
      // here (hurt is entered by the reaction) — drive hurt on lethal damage:
      if (goblin.hp <= 0 && goblin.state != EnemyState.die) {
        goblin.state = EnemyState.hurt;
      }
      // Simulate the body anim completing each frame it is in a transient state.
      goblin.bodyAnimDone =
          goblin.state == EnemyState.hurt || goblin.state == EnemyState.die;
      w.stepCombat(); // i-frames, AI (frozen), state progression, reap
    }

    expect(w.enemies, isEmpty, reason: 'the goblin died and was reaped');
    expect(landed, greaterThanOrEqualTo(80),
        reason: '80 HP / 1 dmg = 80 connecting hits to kill (O1)');
  });

  test('a frozen enemy (isEnemyRun 0) does not attack', () {
    final w = GameWorld()
      ..enemyDb = EnemyDb(DbTable.parse(File(
              '$_root/heroes-of-warcraft-dota/gamedb/enemy.db')
          .readAsBytesSync()))
      ..enemiesRun = false;
    final goblin = Enemy(w.enemyDb!.type(1)!, 1, 10, 10)
      ..x = w.player.x
      ..y = w.player.y;
    w.enemies.add(goblin);
    for (var i = 0; i < 100; i++) {
      w.stepCombat();
    }
    expect(goblin.state, EnemyState.idle,
        reason: 'the global AI gate keeps it frozen until message.s flips it');
  });
}

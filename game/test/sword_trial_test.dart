import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/game/camera_fx.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/enemy_handlers.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/vm.dart';

// M5 step 12: the sword trial (wcww.s label 0 == 2) end-to-end. It spawns 3
// type-85 foes (emerge), gates on map_getEnemyNum(loc[5]) until they are dead,
// and THEN plays the reward line "谜之剑：主人,我将永远效忠你" ("Master, I will
// serve you forever"). The reward firing is the proof that getEnemyNum resumed
// with RC=1 — a stale RC would skip it.
const _root = '..';

void main() {
  test('the sword trial spawns 3 type-85 foes, gates on the kill, rewards', () {
    final w = GameWorld()
      ..enemyDb = EnemyDb(DbTable.parse(File(
              '$_root/heroes-of-warcraft-dota/gamedb/enemy.db')
          .readAsBytesSync()));
    final e = ScriptEngine();
    registerGameHandlers(e, w);
    registerCameraHandlers(e, w);
    registerEnemyHandlers(e, w);
    registerCutsceneHandlers(e, w);
    final wcww = SModule.parse(
        '/map/wcww/wcww.s',
        File('$_root/reverse/converted/scripts/map/wcww/wcww.s')
            .readAsBytesSync());
    e.addModule(wcww);
    w.flags.setLabel(0, 2); // force the sword-trial branch
    e.spawn(wcww, 'main');

    // Collect the dialogue lines and drive to the getEnemyNum wait.
    final seen = <String>[];
    var now = 0;
    var reachedWait = false;
    for (var i = 0; i < 20000 && !reachedWait; i++) {
      if (!e.idle) e.tick(now);
      if (w.dialogue != null) {
        seen.add(w.dialogue!.text);
        w.dialogue!.options != null ? w.chooseSelect(0) : w.advanceDialogue();
      }
      while (w.teaching) {
        w.keys.mask = w.teachKeys!.last;
        w.stepFrame();
        w.keys.reset();
      }
      w.stepRoutes();
      w.stepFrame();
      w.tickCutscene(0.08); // cues need elapsed time to skip/auto-advance
      now += 80;
      if (w.waitingOnEnemyNum) reachedWait = true;
    }

    expect(reachedWait, isTrue, reason: 'the trial reaches map_getEnemyNum');
    expect(w.enemies.length, greaterThanOrEqualTo(3),
        reason: '3 type-85 foes are up');
    expect(w.enemies.every((en) => en.type.id == 85), isTrue);
    expect(w.enemies.every((en) => en.state == EnemyState.emerge),
        isTrue,
        reason: 'spawnFx=1 → they emerge');

    // The reward line (RU-translated by main_say) — "…я буду верен тебе вечно."
    bool isReward(String s) => s.contains('верен тебе вечно');
    // It has NOT played yet: the gate holds it behind the kill.
    expect(seen.where(isReward), isEmpty,
        reason: 'the reward is gated behind the kill');

    // Kill the foes: clear the list (the hit scan is render-driven; here we
    // simulate the kills) and let the poll resume the script.
    w.enemies.clear();
    for (var i = 0; i < 200; i++) {
      if (!e.idle) e.tick(now);
      if (w.dialogue != null) {
        seen.add(w.dialogue!.text);
        w.dialogue!.options != null ? w.chooseSelect(0) : w.advanceDialogue();
      }
      w.stepFrame();
      w.tickCutscene(0.08);
      now += 80;
      if (e.idle && w.dialogue == null) break;
    }

    expect(w.waitingOnEnemyNum, isFalse, reason: 'the wait resolved on 0 enemies');
    expect(seen.any(isReward), isTrue,
        reason: 'the reward line fired → getEnemyNum resumed RC=1, not skipped');
  });
}

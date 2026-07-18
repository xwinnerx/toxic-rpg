import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/game/camera_fx.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/enemy_handlers.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/vm.dart';

// Regression for a reported "hero takes an extra step up by one tile" —
// investigated by measuring the player's trajectory through the real wcww.s
// escort. The finding: there is NO off-grid drift. The player walks the scripted
// routes ("U4R3U3", "U4", "U4", …) and comes to REST exactly tile-aligned every
// time. This test locks that: every resting position is on the 16px grid and the
// anchor relationship holds. Route replacement mid-walk (fast-tapping through
// dialogue) is faithful to the engine — `al.b(String)` resets state to 1 and
// re-targets from the current position, exactly as the port does.
const _root = '..';

void main() {
  test('the player rests tile-aligned throughout the prologue escort', () {
    final w = GameWorld();
    final e = ScriptEngine();
    registerGameHandlers(e, w);
    registerCameraHandlers(e, w);
    registerEnemyHandlers(e, w);
    registerCutsceneHandlers(e, w);
    w.player.tileX = 4;
    w.player.tileY = 27; // start.s: setPlayerTo(4, 27, …)

    final wcww = SModule.parse(
        '/map/wcww/wcww.s',
        File('$_root/reverse/converted/scripts/map/wcww/wcww.s')
            .readAsBytesSync());
    e.addModule(wcww);
    e.spawn(wcww, 'main');

    final rests = <(int, int)>[];
    var wasWalking = false;
    var now = 0;
    var advanced = 0;
    for (var i = 0; i < 60000; i++) {
      if (!e.idle) e.tick(now);
      // A patient player: advance only when the current walk has finished.
      if (w.dialogue != null && !w.player.walking) {
        w.dialogue!.options != null ? w.chooseSelect(0) : w.advanceDialogue();
        advanced++;
      }
      while (w.teaching) {
        w.keys.mask = w.teachKeys!.last;
        w.stepFrame();
        w.keys.reset();
      }
      w.stepRoutes();
      w.stepFrame();
      w.tickCutscene(0.08); // cues need elapsed time to skip/auto-advance

      // The instant the player comes to rest, its pixel position MUST be on the
      // grid — a route that landed off-grid would fail here.
      if (wasWalking && !w.player.walking) {
        final x = w.player.x, y = w.player.y;
        expect(x % kTile, 8, reason: 'rest X off-grid at frame $i: $x');
        expect(y % kTile, 0, reason: 'rest Y off-grid at frame $i: $y');
        expect(y, spriteAnchorY(w.player.tileY),
            reason: 'anchor mismatch at frame $i');
        rests.add((w.player.tileX, w.player.tileY));
      }
      wasWalking = w.player.walking;
      now += 80;
      if (e.idle && !w.anyWalking && w.dialogue == null && !w.teaching) break;
    }

    expect(advanced, greaterThan(20), reason: 'the escort really played');
    expect(rests, isNotEmpty);
    // The scripted escort walks the player up the column then settles; the exact
    // rests are deterministic. The load-bearing assertion is the alignment above;
    // this just confirms it actually moved through several tiles.
    expect(rests.map((r) => r.$2).toSet().length, greaterThan(3),
        reason: 'the player traversed several rows');
  });
}

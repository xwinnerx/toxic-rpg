import 'dart:io';
import 'dart:typed_data';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/vm.dart';

SModule _load(String modulePath, String file) {
  final bytes = Uint8List.fromList(
      File('../reverse/converted/scripts/$file').readAsBytesSync());
  return SModule.parse(modulePath, bytes);
}

void main() {
  group('M3 Tier-0: start.s New Game → wcww', () {
    late GameWorld world;
    setUp(() {
      final engine = ScriptEngine();
      world = GameWorld();
      registerGameHandlers(engine, world);
      final start = _load('/gamess/start.s', 'gamess/start.s');
      engine.spawn(start, 'main');
      engine.runToIdle();
    });

    test('loads the wcww map and places the player at tile (4,27)', () {
      expect(world.pendingMapPath, '/map/wcww/wcww.ini');
      expect([world.player.tileX, world.player.tileY, world.player.dir],
          [4, 27, 0]);
      expect(world.mapScriptPath, '/map/wcww/wcww.s');
    });

    test('collects the 3 prologue lore pages', () {
      expect(world.lore.length, 3);
      expect(world.lore[0], contains('战争')); // "war…"
      expect(world.lore[2], contains('死亡')); // "death…"
    });
  });

  group('M3 Tier-0: player movement + camera', () {
    late GameWorld world;
    setUp(() {
      world = GameWorld()
        ..mapCols = 35
        ..mapRows = 28
        ..control = true;
      world.player.tileX = 4;
      world.player.tileY = 27;
    });

    test('walks 6 px per held-key frame, sets facing + walk anim', () {
      // f.e() held-key branch + al.e() state 1: pixel steps, NOT tile jumps.
      // Speed is x.java:27-28's n=o=6 — f.p() never overrides it for the
      // player (aj.a(int)'s 4 is the ENEMY loader).
      world.player.tileX = 10;
      world.player.tileY = 14;
      final x0 = world.player.px;
      world.keys.press(16); // the right-arrow bit — mRight covers it
      expect(world.stepPlayerWalk(), isTrue);
      expect(world.player.px, x0 + 6, reason: 'x.java:27 — 6 px/frame');
      expect(world.player.dir, 3);
      expect(world.player.manualWalk, isTrue, reason: 'walk anim selected');
      expect(world.player.animIndex, 7, reason: 'walk-right = stand R(3) + 4');
      world.keys.release(16);
      expect(world.stepPlayerWalk(), isFalse, reason: 'f.f(): back to stand');
      expect(world.player.manualWalk, isFalse);
      expect(world.player.animIndex, 3);
    });

    test('clamps flush against the map bounds (f.b edge record)', () {
      world.player.tileX = 1; // px 24
      world.player.tileY = 14;
      world.keys.press(15); // left
      for (var i = 0; i < 20; i++) {
        world.stepPlayerWalk();
      }
      // Snap = minX(0) + collW/2 — the box sits flush inside the map.
      expect(world.player.px, 10);
      expect(world.player.movedClear, isFalse);
    });

    test('no movement while control is disabled', () {
      world.control = false;
      world.keys.press(16);
      final x0 = world.player.px;
      expect(world.stepPlayerWalk(), isFalse);
      expect(world.player.px, x0);
    });

    test('camera eases onto the player and lands EXACTLY (f.e arrival test)',
        () {
      world.camera
        ..mapPxW = 35 * kTile
        ..mapPxH = 28 * kTile
        ..setBoundsPx(0, 0, 35 * kTile, 28 * kTile)
        ..target = world.player;
      world.player.tileX = 20; // px 328
      world.player.tileY = 14; // py 240
      for (var i = 0; i < 500; i++) {
        world.stepFrame();
      }
      // The arrival test is `==`, so the integrator must land dead on target —
      // a float/rounding drift here would hang every blocking map_setMapView.
      expect([world.camera.x, world.camera.y], [328 - 120, 240 - 160]);
    });
  });
}

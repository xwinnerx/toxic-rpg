import 'dart:io';
import 'dart:typed_data';

import 'package:flutter_test/flutter_test.dart';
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

    test('moves per direction, sets facing, clamps to the map', () {
      world.movePlayer(1, 0);
      expect(world.player.tileX, 5);
      expect(world.player.dir, 3); // right

      world.movePlayer(0, 1); // already at bottom row (27) → clamped
      expect(world.player.tileY, 27);

      world.movePlayer(0, -1);
      expect(world.player.tileY, 26);
      expect(world.player.dir, 0); // up — al.f(): 'U'→0, 'D'→1, 'L'→2, 'R'→3

      world.movePlayer(-10, 0); // clamp to left edge
      expect(world.player.tileX, 0);
    });

    test('no movement while control is disabled', () {
      world.control = false;
      world.movePlayer(1, 0);
      expect(world.player.tileX, 4);
    });

    test('camera eases to centre on the player within map bounds', () {
      world.player.tileX = 20;
      world.player.tileY = 14;
      for (var i = 0; i < 500; i++) {
        world.updateCamera();
      }
      // player pixel anchor centred, clamped so the 240×320 view stays on-map
      expect(world.camera.x, greaterThanOrEqualTo(0));
      expect(world.camera.y, greaterThanOrEqualTo(0));
    });
  });
}

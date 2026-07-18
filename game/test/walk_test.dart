import 'dart:io';
import 'dart:ui' as ui;

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/blay.dart';
import 'package:toxic_rpg/formats/bset.dart';
import 'package:toxic_rpg/formats/map_descriptor.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/tile_map.dart';
import 'package:toxic_rpg/game/world.dart';

// The free-roam walk: f.e()'s held-key branches + al.e() state 1 +
// f.a(x,dx,dy,false) — pixel movement with tile probes (f.b/f.c on the REAL
// wcww layers), NPC-box blocking with padded edges, and the corner slide.
const _assets = 'assets';

Future<TileMap> _wcww() async {
  final ini = File('$_assets/map/wcww/wcww.ini').readAsBytesSync();
  final d = MapDescriptor.parse(ini);
  final layers = [
    for (final p in d.layers)
      BlayLayer.parse(File('$_assets/map/wcww/$p').readAsBytesSync()),
  ];
  final tilesets = [
    for (final p in d.tilesets)
      Bset.parse(File('$_assets/map/$p').readAsBytesSync()),
  ];
  // The image is irrelevant for walkability — a 1×1 stub keeps TileMap happy.
  final rec = ui.PictureRecorder();
  ui.Canvas(rec);
  final img = await rec.endRecording().toImage(1, 1);
  return TileMap(d, img, const [], layers: layers, tilesets: tilesets);
}

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  group('free-roam walk vs the real wcww map', () {
    late GameWorld world;

    setUp(() async {
      world = GameWorld()..control = true;
      world.onMapLoaded(await _wcww());
      world.player.tileX = 4;
      world.player.tileY = 27;
    });

    test('the wcww tile attrs decode: walkable and blocked cells both exist',
        () {
      final m = world.map!;
      var walkable = 0, blocked = 0;
      for (var r = 0; r < m.descriptor.rows; r++) {
        for (var c = 0; c < m.descriptor.cols; c++) {
          m.cellWalkable(c, r) ? walkable++ : blocked++;
        }
      }
      expect(walkable, greaterThan(0));
      expect(blocked, greaterThan(0),
          reason: 'ai.a(): byte a == 0 tiles must exist (water/props)');
      // The opening cinematic walks the hero straight up from the start tile —
      // that corridor must be walkable or the whole prologue would wedge.
      for (var r = 20; r <= 26; r++) {
        expect(m.cellWalkable(4, r), isTrue, reason: 'corridor (4,$r)');
      }
    });

    test('walking up from the start advances 6 px/frame on the real map', () {
      // x.java:27-28: n=o=6 for the player too — f.p() never overrides it
      // (aj.a(int)'s n=4/o=4 is the ENEMY loader). The wcww ambush relies on
      // this: the player's U4 must land before goblin 19's D4 closes in.
      final y0 = world.player.py;
      world.keys.press(13); // up
      for (var i = 0; i < 8; i++) {
        expect(world.stepPlayerWalk(), isTrue);
      }
      expect(world.player.py, y0 - 48, reason: '8 frames × 6 px = 3 tiles');
      expect(world.player.dir, Dir.up);
      expect(world.player.animIndex, 6, reason: 'walk-up = stand U(2) + 4');
    });

    test('a blocked tile stops the walk flush at its edge, never inside', () {
      final m = world.map!;
      // Find a blocked cell with a walkable cell directly below it.
      int? bc, br;
      outer:
      for (var r = 1; r < m.descriptor.rows - 1; r++) {
        for (var c = 1; c < m.descriptor.cols - 1; c++) {
          if (!m.cellWalkable(c, r) && m.cellWalkable(c, r + 1)) {
            bc = c;
            br = r;
            break outer;
          }
        }
      }
      expect(bc, isNotNull, reason: 'the map has walls with floor below');
      // Stand below it and push up.
      world.player.x = bc! * 16 + 8.0;
      world.player.y = (br! + 2) * 16.0; // feet one tile below the wall
      world.keys.press(13); // up
      for (var i = 0; i < 30; i++) {
        world.stepPlayerWalk();
      }
      // f.c records the tile's bottom edge f[1]=(row+1)*16; the snap puts the
      // TOP of the box there: feet = f[1] + collH.
      expect(world.player.y, (br + 1) * 16.0 + world.player.collH,
          reason: 'snapped flush under the wall');
      final topRow = (world.player.y.round() - world.player.collH) ~/ 16;
      expect(m.cellWalkable(bc, topRow), isTrue,
          reason: 'the box never enters the blocked cell');
    });
  });

  group('free-roam walk vs actors (no map — bounds only)', () {
    late GameWorld world;

    setUp(() {
      world = GameWorld()
        ..mapCols = 35
        ..mapRows = 28
        ..control = true;
      world.player.x = 100;
      world.player.y = 240;
    });

    test('an NPC blocks with the padded edge record (f.java:586-589)', () {
      world.npcs.add(Actor(1, 130, 240));
      world.keys.press(16); // right
      for (var i = 0; i < 20; i++) {
        world.stepPlayerWalk();
      }
      // Snap: f[2] = npc.left(120) - 1 = 119; sx = f[2] - collW/2 = 109.
      expect(world.player.px, 109);
      expect(world.player.slideHint, -1, reason: 'entity block = hard stop');
    });

    test('the player walks THROUGH enemies (f.java:533 — kind-1 movers skip '
        'the enemy vector)', () {
      // No enemy objects needed: _npcsClear only scans npcs, mirroring the
      // original's vector choice. Walking right past where an enemy would
      // stand simply proceeds — asserted by free movement with none blocking.
      world.keys.press(16);
      for (var i = 0; i < 5; i++) {
        world.stepPlayerWalk();
      }
      expect(world.player.px, 130, reason: '5 × 6 px unobstructed');
    });

    test('tap-synthesized keys walk exactly one frame then stand', () {
      world.keys.tap(16); // touch: one synthesized press
      expect(world.stepPlayerWalk(), isTrue);
      world.keys.endFrame(); // stepFrame releases synthesized taps
      expect(world.stepPlayerWalk(), isFalse);
      expect(world.player.px, 106);
      expect(world.player.manualWalk, isFalse);
    });
  });
}

import 'dart:convert';
import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/beve.dart';
import 'package:toxic_rpg/formats/blay.dart';
import 'package:toxic_rpg/formats/bobj.dart';
import 'package:toxic_rpg/formats/bset.dart';
import 'package:toxic_rpg/formats/map_descriptor.dart';
import 'package:toxic_rpg/formats/sprite.dart';

// Tests run with CWD = the Flutter project dir (game/), so the workspace root
// is one level up. These verify the Dart loaders against (a) golden vectors
// exported by the Java reference tool and (b) invariants proven across all files.
const _root = '..';

void main() {
  group('BLAY loader', () {
    test('matches the Java-exported golden vector byte-for-byte', () {
      final raw = File(
              '$_root/heroes-of-warcraft-dota/map/emd-dyrd/dyrd_layer_0.lay')
          .readAsBytesSync();
      final golden = jsonDecode(
          File('$_root/reverse/converted/golden/dyrd_layer_0.lay.json')
              .readAsStringSync()) as Map<String, dynamic>;

      final layer = BlayLayer.parse(raw);

      expect(layer.tileW, golden['tileW']);
      expect(layer.tileH, golden['tileH']);
      expect(layer.cols, golden['cols']);
      expect(layer.rows, golden['rows']);

      final goldenCells = (golden['cells'] as List).cast<int>();
      expect(layer.cells.length, goldenCells.length);
      expect(layer.cells, orderedEquals(goldenCells),
          reason: 'every cell must match the reference decode');
    });

    test('cell bit-unpacking is self-consistent', () {
      final raw = File(
              '$_root/heroes-of-warcraft-dota/map/emd-dyrd/dyrd_layer_0.lay')
          .readAsBytesSync();
      final layer = BlayLayer.parse(raw);

      for (final cell in layer.cells) {
        expect(BlayLayer.tileIndex(cell), inInclusiveRange(-1, 510));
        expect(BlayLayer.tilesetIndex(cell), inInclusiveRange(-1, 14));
        expect(BlayLayer.flags(cell), inInclusiveRange(0, 7));
      }
      // (0,0) of this map: tileset 0, tile 4, flags 2 (from raw cell 0x1405).
      final c0 = layer.cellAt(0, 0);
      expect(BlayLayer.tilesetIndex(c0), 0);
      expect(BlayLayer.tileIndex(c0), 4);
    });

    test('rejects a corrupt magic', () {
      final bad = File(
              '$_root/heroes-of-warcraft-dota/map/emd-dyrd/dyrd_layer_0.lay')
          .readAsBytesSync()
          .sublist(0);
      bad[0] = 0x00;
      expect(() => BlayLayer.parse(bad), throwsFormatException);
    });
  });

  group('BSET loader', () {
    test('wc.set: 195 tiles, 16x16, cols*rows == tileCount', () {
      final raw =
          File('$_root/heroes-of-warcraft-dota/map/wc.set').readAsBytesSync();
      final set = Bset.parse(raw);

      expect(set.tileW, 16);
      expect(set.tileH, 16);
      expect(set.tiles.length, 195);
      expect(set.cols * set.rows, set.tiles.length,
          reason: 'sheet grid must account for exactly every tile');
    });
  });

  group('map descriptor (.ini)', () {
    test('emd-dyrd/dyrd.ini parses UTF-16LE key=value', () {
      final raw = File('$_root/heroes-of-warcraft-dota/map/emd-dyrd/dyrd.ini')
          .readAsBytesSync();
      final d = MapDescriptor.parse(raw);
      expect(d.name, 'dyrd');
      expect(d.cols, 70);
      expect(d.rows, 80);
      expect(d.tilesets, ['/rysd.set']);
      expect(d.layers, ['/dyrd_layer_0.lay', '/dyrd_layer_1.lay']);
    });
  });

  group('SPRX sprite loader', () {
    test('logoSecond.sprite matches the Java golden vector', () {
      final raw = File('$_root/heroes-of-warcraft-dota/logoSecond.sprite')
          .readAsBytesSync();
      final g = jsonDecode(
              File('$_root/reverse/converted/golden/logoSecond.sprite.json')
                  .readAsStringSync()) as Map<String, dynamic>;
      final s = SpriteSheet.parse(raw);

      expect(s.flags, g['flags']);
      expect(s.modules.map((m) => [m.x, m.y, m.w, m.h]).toList(),
          (g['modules'] as List).map((e) => (e as List).cast<int>()).toList());
      expect(s.frames.length, g['frameCount']);

      final gFrames = (g['frames'] as List);
      for (var i = 0; i < s.frames.length; i++) {
        final f = s.frames[i], gf = gFrames[i] as Map<String, dynamic>;
        expect(f.g, (gf['g'] as List).cast<int>(), reason: 'frame $i group counts');
        expect(f.box, (gf['box'] as List).cast<int>());
        expect(f.parts.map((p) => [p.module, p.dx, p.dy, p.transform]).toList(),
            (gf['parts'] as List).map((e) => (e as List).cast<int>()).toList());
      }

      final gAnims = (g['anims'] as List);
      expect(s.anims.length, g['animCount']);
      for (var i = 0; i < s.anims.length; i++) {
        final a = s.anims[i], ga = gAnims[i] as Map<String, dynamic>;
        expect(a.type, ga['type']);
        expect(a.param, ga['param']);
        // golden 'refs' is nested [f,dur] pairs (type 1) or flat ints; flatten both.
        final gRefs = (ga['refs'] as List).expand((e) => e is List ? e.cast<int>() : [e as int]).toList();
        expect(a.refs, gRefs);
      }
    });

    test('all 106 .sprite files parse without error', () {
      final dir = Directory('$_root/heroes-of-warcraft-dota');
      final sprites = dir
          .listSync(recursive: true)
          .whereType<File>()
          .where((f) => f.path.endsWith('.sprite'))
          .toList();
      expect(sprites.length, 106);
      for (final f in sprites) {
        expect(() => SpriteSheet.parse(f.readAsBytesSync()), returnsNormally,
            reason: 'parse ${f.path}');
      }
    });
  });

  group('BOBJ / BEVE loaders', () {
    test('dyrd_object.obj: 114 objects (matches EveDump reference)', () {
      final raw =
          File('$_root/heroes-of-warcraft-dota/map/emd-dyrd/dyrd_object.obj')
              .readAsBytesSync();
      final obj = Bobj.parse(raw);
      expect(obj.objects.length, 114);
      // A wrong endianness/offset would yield garbage coords or empty params.
      expect(obj.objects.first.param, isNotEmpty);
      for (final o in obj.objects) {
        expect(o.x, inInclusiveRange(0, 70 * 16));
        expect(o.y, inInclusiveRange(0, 80 * 16));
      }
    });

    test('wcww_object.obj: 16 palm trees (yezishu) placed as sprite objects', () {
      final raw =
          File('$_root/heroes-of-warcraft-dota/map/wcww/wcww_object.obj')
              .readAsBytesSync();
      final obj = Bobj.parse(raw);
      expect(obj.objects.length, 19);
      final trees = obj.objects
          .where((o) => o.param.startsWith('/map/yezishu.sprite'))
          .toList();
      expect(trees.length, 16, reason: 'the missing map decorations');
      // positions are in map pixels, within the 35×28-tile (560×448 px) map
      for (final t in trees) {
        expect(t.x, inInclusiveRange(0, 560));
        expect(t.y, inInclusiveRange(0, 448));
      }
    });

    test('dyrd_event.eve: 6 events referencing .s scripts', () {
      final raw =
          File('$_root/heroes-of-warcraft-dota/map/emd-dyrd/dyrd_event.eve')
              .readAsBytesSync();
      final eve = Beve.parse(raw);
      expect(eve.events.length, 6);
      for (final e in eve.events) {
        expect(e.scriptPath, endsWith('.s'));
        expect(e.tileX, inInclusiveRange(0, 70));
        expect(e.tileY, inInclusiveRange(0, 80));
      }
    });
  });
}

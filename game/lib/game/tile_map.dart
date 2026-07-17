import 'dart:typed_data';
import 'dart:ui' as ui;

import 'package:flutter/services.dart' show rootBundle;

import '../formats/blay.dart';
import '../formats/bobj.dart';
import '../formats/bset.dart';
import '../formats/map_descriptor.dart';
import '../formats/sprite.dart';

/// A loaded tileset: its BSET grid + the decoded sheet image.
class _Tileset {
  final Bset bset;
  final ui.Image sheet;
  _Tileset(this.bset, this.sheet);
}

/// A placed decoration/object (from the map's BOBJ), positioned in map pixels.
class MapSprite {
  final double x, y;
  final SpriteSheet sheet;
  final ui.Image image;
  const MapSprite(this.x, this.y, this.sheet, this.image);
}

/// Loads a map (descriptor + tilesets + BLAY layers) from bundled assets and
/// flattens all layers into a single [ui.Image] — the "pre-flatten static
/// layers" optimization (see PLAN.md F1-S3).
class TileMap {
  final MapDescriptor descriptor;
  final ui.Image image; // full rendered tile layers, cols*tileW × rows*tileH
  final List<MapSprite> objects; // BOBJ decorations, drawn dynamically (y-sorted)

  /// Retained for walkability (`f.c(int,int)` iterates every layer's tile
  /// attr): the raw layers + their tilesets, in descriptor order.
  final List<BlayLayer> layers;
  final List<Bset> tilesets;

  TileMap(this.descriptor, this.image, this.objects,
      {this.layers = const [], this.tilesets = const []});

  /// `f.c(col,row)` — true when EVERY layer's tile at the cell is walkable
  /// (`ai.a()`: the first attr byte != 0). An empty cell passes. (The second
  /// `s.a && ai.a() > 0` roof-mode condition is not ported — no ported map
  /// sets it.) Does NOT record collision edges — the caller does (world).
  bool cellWalkable(int col, int row) {
    if (col < 0 || col >= descriptor.cols || row < 0 || row >= descriptor.rows) {
      return false;
    }
    for (var i = 0; i < layers.length; i++) {
      final cell = layers[i].cellAt(col, row);
      final tsi = BlayLayer.tilesetIndex(cell);
      if (tsi < 0 || tsi >= tilesets.length) continue;
      final ti = BlayLayer.tileIndex(cell);
      final tiles = tilesets[tsi].tiles;
      if (ti < 0 || ti >= tiles.length) continue;
      if (tiles[ti].a == 0) return false; // !ai.a() → blocked
    }
    return true;
  }

  int get pixelWidth => image.width;
  int get pixelHeight => image.height;

  static Future<TileMap> load(String mapId) async {
    final mapDir = 'assets/map/$mapId';
    final dirs = <String>[mapDir, 'assets/map'];

    // Files inside a map dir use the "base" name (part after the first '-'),
    // e.g. dir "emd-dyrd" → dyrd.ini / dyrd_layer_0.lay (same rule as RcDump.java).
    final base =
        mapId.contains('-') ? mapId.substring(mapId.indexOf('-') + 1) : mapId;
    final descriptor =
        MapDescriptor.parse(await _resolve('$base.ini', dirs));

    // Tilesets, in descriptor order (BLAY cell tileset-index → this list).
    final tilesets = <_Tileset>[];
    for (final tsPath in descriptor.tilesets) {
      final bset = Bset.parse(await _resolve(tsPath, dirs));
      final sheet = await _decodeImage(await _resolve('$tsPath.png', dirs));
      tilesets.add(_Tileset(bset, sheet));
    }

    // Layers.
    final layers = <BlayLayer>[];
    for (final layPath in descriptor.layers) {
      layers.add(BlayLayer.parse(await _resolve(layPath, dirs)));
    }

    final image = await _flatten(layers, tilesets);
    final objects = await _loadObjects(descriptor, dirs);
    return TileMap(descriptor, image, objects,
        layers: layers, tilesets: [for (final t in tilesets) t.bset]);
  }

  /// Parse the map's BOBJ and load each sprite-object (type carries
  /// "spritePath,pngPath"). Sheets/images are cached across repeats (e.g. trees).
  static Future<List<MapSprite>> _loadObjects(
      MapDescriptor d, List<String> dirs) async {
    final out = <MapSprite>[];
    final objPath = d.object;
    if (objPath == null || objPath.isEmpty) return out;
    final Bobj bobj;
    try {
      bobj = Bobj.parse(await _resolve(objPath, dirs));
    } catch (_) {
      return out;
    }
    final sheets = <String, SpriteSheet>{};
    final images = <String, ui.Image>{};
    for (final o in bobj.objects) {
      final p = o.param.split(',');
      if (p.length < 2 || !p[0].endsWith('.sprite')) continue; // skip id-only objects
      try {
        var sheet = sheets[p[0]];
        if (sheet == null) {
          sheet = SpriteSheet.parse(await _resolve(p[0], dirs));
          sheets[p[0]] = sheet;
        }
        var img = images[p[1]];
        if (img == null) {
          img = await _decodeImage(await _resolve(p[1], dirs));
          images[p[1]] = img;
        }
        out.add(MapSprite(o.x.toDouble(), o.y.toDouble(), sheet, img));
      } catch (_) {/* missing asset → skip */}
    }
    return out;
  }

  static Future<ui.Image> _flatten(
      List<BlayLayer> layers, List<_Tileset> tilesets) async {
    final tileW = layers.first.tileW, tileH = layers.first.tileH;
    final cols = layers.first.cols, rows = layers.first.rows;

    final recorder = ui.PictureRecorder();
    final canvas = ui.Canvas(recorder);
    final paint = ui.Paint()
      ..filterQuality = ui.FilterQuality.none
      ..isAntiAlias = false;

    for (final layer in layers) {
      for (var y = 0; y < layer.rows; y++) {
        for (var x = 0; x < layer.cols; x++) {
          final cell = layer.cellAt(x, y);
          final tsIdx = BlayLayer.tilesetIndex(cell);
          final tIdx = BlayLayer.tileIndex(cell);
          if (tsIdx < 0 || tIdx < 0 || tsIdx >= tilesets.length) continue;
          final ts = tilesets[tsIdx];
          if (tIdx >= ts.bset.tiles.length) continue;
          final src = ui.Rect.fromLTWH(ts.bset.srcX(tIdx).toDouble(),
              ts.bset.srcY(tIdx).toDouble(), tileW.toDouble(), tileH.toDouble());
          final dst = ui.Rect.fromLTWH((x * tileW).toDouble(),
              (y * tileH).toDouble(), tileW.toDouble(), tileH.toDouble());

          // Cell flip flags (bits 9-11 = MIDP transform): 1=flipY, 2=flipX, 3=both.
          final flags = BlayLayer.flags(cell);
          if (flags == 0) {
            canvas.drawImageRect(ts.sheet, src, dst, paint);
          } else {
            final cx = dst.center.dx, cy = dst.center.dy;
            canvas.save();
            canvas.translate(cx, cy);
            canvas.scale(flags & 2 != 0 ? -1 : 1, flags & 1 != 0 ? -1 : 1);
            canvas.translate(-cx, -cy);
            canvas.drawImageRect(ts.sheet, src, dst, paint);
            canvas.restore();
          }
        }
      }
    }

    final picture = recorder.endRecording();
    return picture.toImage(cols * tileW, rows * tileH);
  }

  static Future<Uint8List> _resolve(String iniPath, List<String> dirs) async {
    final base = iniPath.split('/').last;
    for (final d in dirs) {
      try {
        final data = await rootBundle.load('$d/$base');
        // Slice this asset's bytes, not the whole shared buffer.
        return data.buffer.asUint8List(data.offsetInBytes, data.lengthInBytes);
      } catch (_) {/* try next dir */}
    }
    throw StateError('asset not found: "$iniPath" in $dirs');
  }

  static Future<ui.Image> _decodeImage(Uint8List bytes) async {
    final codec = await ui.instantiateImageCodec(bytes);
    return (await codec.getNextFrame()).image;
  }
}

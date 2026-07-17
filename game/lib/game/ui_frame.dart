import 'dart:convert';
import 'dart:typed_data';
import 'dart:ui' as ui;

import 'package:flutter/painting.dart';

/// A port of the engine's `am` class — the game's **UI frame** (9-patch box),
/// defined by a `/ui/kN.ini` + its PNG. Used for dialogue boxes, the speaker
/// name plate, menus, etc. Do NOT hand-draw panels: load the real frame.
///
/// The `.ini` is plain ASCII with GBK comments:
/// ```
/// Image=/ui/k6.png
/// A00..A03 leftTop(x,y,w,h)   A10.. leftDown   A20.. rightTop   A30.. rightDown
/// B00..B04 leftBorder(x,y,w,h,offset)  B1.. top   B2.. right   B3.. down
/// ISGROUND=1   C0=a65b4e            // interior fill colour(s)
/// ```
/// Draw order (am.a): ground fill → tiled borders → corners on top.
class UiFrame {
  // corners[0..3] = leftTop, leftDown, rightTop, rightDown → [x,y,w,h]
  final List<List<int>> corners;
  // borders[0..3] = left, top, right, down → [x,y,w,h,offset]
  final List<List<int>> borders;
  final int ground; // ISGROUND (0 = no fill; else index into [colors]+1)
  final List<int> colors; // C0..Cn as 0xRRGGBB
  final ui.Image image;

  UiFrame(this.corners, this.borders, this.ground, this.colors, this.image);

  static const _x = 0, _y = 1, _w = 2, _h = 3, _off = 4;
  static const _lt = 0, _ld = 1, _rt = 2, _rd = 3;
  static const _left = 0, _top = 1, _right = 2, _down = 3;

  /// Parse a `kN.ini` (ASCII body; GBK comment bytes are ignored) + its image.
  factory UiFrame.parse(Uint8List ini, ui.Image image) {
    final kv = <String, String>{};
    // Latin-1 decode keeps the ASCII keys intact and never throws on GBK bytes.
    for (final raw in latin1.decode(ini, allowInvalid: true).split('\n')) {
      final line = raw.trim();
      if (line.isEmpty || line.startsWith('#')) continue;
      final i = line.indexOf('=');
      if (i <= 0) continue;
      kv[line.substring(0, i).trim()] = line.substring(i + 1).trim();
    }
    int num(String k, [int d = 0]) => int.tryParse(kv[k] ?? '') ?? d;

    final corners = [
      for (var c = 0; c < 4; c++)
        [for (var f = 0; f < 4; f++) num('A$c$f')]
    ];
    final borders = [
      for (var b = 0; b < 4; b++)
        [for (var f = 0; f < 5; f++) num('B$b$f')]
    ];
    final colors = <int>[];
    for (var i = 0; kv.containsKey('C$i'); i++) {
      colors.add(int.tryParse(kv['C$i']!, radix: 16) ?? 0);
    }
    return UiFrame(corners, borders, num('ISGROUND'), colors, image);
  }

  Color _c(int rgb) => Color(0xFF000000 | rgb);

  void _blit(ui.Canvas canvas, ui.Paint p, List<int> src, double dx, double dy,
      {int? clipW, int? clipH}) {
    final w = (clipW ?? src[_w]).toDouble(), h = (clipH ?? src[_h]).toDouble();
    if (w <= 0 || h <= 0) return;
    canvas.drawImageRect(
        image,
        Rect.fromLTWH(src[_x].toDouble(), src[_y].toDouble(), w, h),
        Rect.fromLTWH(dx, dy, w, h),
        p);
  }

  /// Draw the frame filling (x, y, w, h) — `am.d()` type 0 (the 9-patch).
  void draw(ui.Canvas canvas, double x, double y, double w, double h) {
    final p = Paint()..filterQuality = FilterQuality.none;
    final lb = borders[_left], tb = borders[_top];
    final rb = borders[_right], db = borders[_down];

    // 1. Ground fill, inset by the border thicknesses (am.b).
    if (ground != 0 && ground != 10 && colors.isNotEmpty) {
      final gx = x + lb[_off] + lb[_w], gy = y + tb[_off] + tb[_h];
      final gw = w - lb[_w] - lb[_off] - rb[_w] - rb[_off];
      final gh = h - tb[_h] - tb[_off] - db[_h] - db[_off];
      if (gw > 0 && gh > 0) {
        canvas.drawRect(Rect.fromLTWH(gx, gy, gw, gh),
            Paint()..color = _c(colors[(ground - 1).clamp(0, colors.length - 1)]));
      }
    }

    // 2. Borders — TILED with a partial remainder (am.c).
    final lt = corners[_lt], ld = corners[_ld];
    final rt = corners[_rt], rd = corners[_rd];

    // left (vertical)
    var cy = y + lt[_h];
    final leftEnd = y + h - ld[_h];
    while (cy < leftEnd) {
      _blit(canvas, p, lb, x + lb[_off], cy,
          clipH: (leftEnd - cy).clamp(0, lb[_h]).toInt());
      cy += lb[_h];
    }
    // top (horizontal)
    var cx = x + lt[_w];
    final topEnd = x + w - rt[_w];
    while (cx < topEnd) {
      _blit(canvas, p, tb, cx, y + tb[_off],
          clipW: (topEnd - cx).clamp(0, tb[_w]).toInt());
      cx += tb[_w];
    }
    // right (vertical)
    cy = y + rt[_h];
    final rightEnd = y + h - rd[_h];
    while (cy < rightEnd) {
      _blit(canvas, p, rb, x + w - rb[_w] - rb[_off], cy,
          clipH: (rightEnd - cy).clamp(0, rb[_h]).toInt());
      cy += rb[_h];
    }
    // down (horizontal)
    cx = x + ld[_w];
    final downEnd = x + w - rd[_w];
    while (cx < downEnd) {
      _blit(canvas, p, db, cx, y + h - db[_h] - db[_off],
          clipW: (downEnd - cx).clamp(0, db[_w]).toInt());
      cx += db[_w];
    }

    // 3. Corners last (am.a).
    _blit(canvas, p, lt, x, y);
    _blit(canvas, p, ld, x, y + h - ld[_h]);
    _blit(canvas, p, rt, x + w - rt[_w], y);
    _blit(canvas, p, rd, x + w - rd[_w], y + h - rd[_h]);
  }
}

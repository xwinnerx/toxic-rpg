import 'dart:ui' as ui;

import 'package:flutter/painting.dart';

/// The engine's `ae` scene transition: a **pixelated mosaic dissolve** on a 16px
/// grid. Each cell holds a level 0..16; a growing dot pattern (2px dot → plus →
/// filled circle → full 16px block) is drawn per level, swept column by column.
///
/// Runs cover→reveal: black blocks grow over the old scene (cover), then shrink
/// away to reveal the new one (reveal). The owner draws the map underneath once
/// [mapVisible] is true. Advanced on the fixed step.
class MosaicTransition {
  static const double vw = 240, vh = 320;
  static const int cell = 16;
  static const int maxLevel = 16;
  // ae advances the sweep ONE column per 80 ms frame and every active cell's
  // level by ONE per paint — a full direction is ~(cols+levels) ≈ 33 frames
  // (~2.6 s), and odd levels DO render (the earlier 2/3 pacing halved the
  // dissolve and only ever showed even patterns).
  static const int levelStep = 1;
  static const int sweepStep = 1;

  final int cols;
  final int rows;
  final List<List<int>> level;
  int _sweep = 0;
  bool _revealing = false;
  bool done = false;

  /// Once the old scene is fully covered, the owner should draw the map beneath.
  bool get mapVisible => _revealing;

  MosaicTransition()
      : cols = (vw / cell).ceil() + 2,
        rows = (vh / cell).ceil() + 1,
        level = List.generate(
            (vw / cell).ceil() + 2, (_) => List.filled((vh / cell).ceil() + 1, 0));

  void step() {
    if (done) return;
    _sweep = (_sweep + sweepStep).clamp(0, cols);
    for (var c = 0; c < _sweep; c++) {
      for (var r = 0; r < rows; r++) {
        if (_revealing) {
          level[c][r] = (level[c][r] - levelStep).clamp(0, maxLevel);
        } else {
          level[c][r] = (level[c][r] + levelStep).clamp(0, maxLevel);
        }
      }
    }
    if (_sweep >= cols) {
      final last = level[cols - 1];
      final reached =
          last.every((v) => _revealing ? v <= 0 : v >= maxLevel);
      if (reached) {
        if (!_revealing) {
          _revealing = true; // covered → now reveal the map
          _sweep = 0;
        } else {
          done = true;
        }
      }
    }
  }

  void render(ui.Canvas canvas) {
    final p = Paint()..color = const Color(0xFF000000);
    for (var c = 0; c < cols; c++) {
      for (var r = 0; r < rows; r++) {
        final lv = level[c][r];
        if (lv <= 0) continue;
        // ae draws every active cell TWICE — at (x, y-8) and (x-24, y) — a
        // staggered double lattice, denser than one pattern per cell.
        _dots(canvas, (c * cell).toDouble(), (r * cell - 8).toDouble(), lv, p);
        _dots(canvas, (c * cell - 24).toDouble(), (r * cell).toDouble(), lv, p);
      }
    }
  }

  // ae.a(g, x, y, level): the growing dot pattern within a 16px cell.
  void _dots(ui.Canvas c, double x, double y, int lv, Paint p) {
    void r(double bx, double by, double w, double h) =>
        c.drawRect(Rect.fromLTWH(bx, by, w, h), p);
    if (lv > 13) {
      // ae: any level ABOVE 13 is the full 16px block (14/15/16 alike);
      // levels 11-13 are the 13px circle.
      r(x, y, 16, 16);
    } else if (lv >= 11) {
      final bx = x + (cell - 13) / 2, by = y + (cell - 13) / 2;
      c.drawOval(Rect.fromLTWH(bx, by, 13, 13), p);
    } else if (lv >= 9) {
      final bx = x + (cell - 10) / 2, by = y + (cell - 10) / 2;
      r(bx + 3, by, 3, 9);
      r(bx, by + 3, 9, 3);
      r(bx + 1, by + 1, 7, 7);
    } else if (lv >= 7) {
      final bx = x + (cell - 8) / 2, by = y + (cell - 8) / 2;
      r(bx + 3, by, 2, 8);
      r(bx, by + 3, 8, 2);
      r(bx + 1, by + 1, 6, 6);
    } else if (lv >= 5) {
      final bx = x + (cell - 6) / 2, by = y + (cell - 6) / 2;
      r(bx + 2, by, 2, 6);
      r(bx, by + 2, 6, 2);
      r(bx + 1, by + 1, 4, 4);
    } else if (lv >= 3) {
      final bx = x + (cell - 4) / 2, by = y + (cell - 4) / 2;
      r(bx + 1, by, 2, 4);
      r(bx, by + 1, 4, 2);
    } else {
      r(x + (cell - 2) / 2, y + (cell - 2) / 2, 2, 2);
    }
  }
}

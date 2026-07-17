import 'dart:ui' as ui;

import 'package:flutter/painting.dart';

import 'world.dart';

/// Renders the cutscene dialogue (M4a) over the map, in the 240×320 design space:
///   - `main_say`      → a panel at the bottom, tap to continue (blinking »).
///   - `main_toSelectSay` → the same panel with selectable option rows.
///   - `main_toCue`    → a lighter centered subtitle band (timed).
/// [blink] 0..1 pulses the advance marker; [selection] highlights a choice row.
/// Glyphs are limited to the subset font (Latin+Cyrillic+punct) — no ▼/▶.
void renderDialogue(ui.Canvas canvas, Dialogue d,
    {String? font, double blink = 1, int selection = 0}) {
  const vw = 240.0, vh = 320.0;

  if (d.cue) {
    // Centered subtitle band (af toCue is a positioned line; we band it).
    final lines = _wrap(d.text, vw - 40, 11, font);
    final h = lines.length * 15.0 + 10;
    final top = vh * 0.5 - h / 2;
    canvas.drawRect(Rect.fromLTWH(0, top, vw, h),
        Paint()..color = const Color(0xB3000000));
    var y = top + 6;
    for (final ln in lines) {
      _line(canvas, ln, vw / 2, y, const Color(0xFFF2ECDA), 11, font,
          center: true);
      y += 15;
    }
    return;
  }

  // Bottom dialogue panel.
  final box = Rect.fromLTWH(6, vh - 94, vw - 12, 88);
  final rr = RRect.fromRectAndRadius(box, const Radius.circular(4));
  canvas.drawRRect(rr, Paint()..color = const Color(0xE6101018));
  canvas.drawRRect(
      rr,
      Paint()
        ..color = const Color(0xFF6B6250)
        ..style = PaintingStyle.stroke
        ..strokeWidth = 1.5);

  final lines = _wrap(d.text, box.width - 16, 11, font);
  var y = box.top + 7;
  final maxTextLines = d.options != null ? 2 : 5;
  for (var i = 0; i < lines.length && i < maxTextLines; i++) {
    _line(canvas, lines[i], box.left + 8, y, const Color(0xFFF2ECDA), 11, font);
    y += 14;
  }

  if (d.options != null) {
    for (var i = 0; i < d.options!.length; i++) {
      final oy = box.top + 44 + i * 17;
      final sel = i == selection;
      if (sel) {
        canvas.drawRect(Rect.fromLTWH(box.left + 6, oy - 1, box.width - 12, 15),
            Paint()..color = const Color(0x33FFFFFF));
      }
      _line(canvas, '${sel ? '» ' : '   '}${d.options![i]}', box.left + 10, oy,
          sel ? const Color(0xFFEBB24A) : const Color(0xFFB9BEC9), 11, font);
    }
  } else {
    final a = 0.35 + 0.65 * blink;
    _line(canvas, '»', box.right - 16, box.bottom - 15,
        const Color(0xFFEBB24A).withValues(alpha: a), 11, font);
  }
}

/// Where a tap in [options] mode lands (design-space y) → option index, or -1.
int dialogueOptionAt(double designY, int optionCount) {
  const box = Rect.fromLTWH(6, 320.0 - 94, 240.0 - 12, 88);
  for (var i = 0; i < optionCount; i++) {
    final oy = box.top + 44 + i * 17;
    if (designY >= oy - 1 && designY <= oy + 15) return i;
  }
  return -1;
}

List<String> _wrap(String text, double maxWidth, double size, String? font) {
  final out = <String>[];
  for (final para in text.split('\n')) {
    final words = para.split(' ');
    var line = '';
    for (final w in words) {
      final trial = line.isEmpty ? w : '$line $w';
      if (_measure(trial, size, font) > maxWidth && line.isNotEmpty) {
        out.add(line);
        line = w;
      } else {
        line = trial;
      }
    }
    out.add(line);
  }
  return out;
}

double _measure(String s, double size, String? font) {
  final tp = TextPainter(
    text: TextSpan(text: s, style: TextStyle(fontSize: size, fontFamily: font)),
    textDirection: TextDirection.ltr,
  )..layout();
  return tp.width;
}

void _line(ui.Canvas canvas, String s, double x, double y, Color color,
    double size, String? font,
    {bool center = false}) {
  final tp = TextPainter(
    text: TextSpan(
        text: s,
        style: TextStyle(
            color: color, fontSize: size, height: 1.1, fontFamily: font)),
    textAlign: center ? TextAlign.center : TextAlign.left,
    textDirection: TextDirection.ltr,
  )..layout();
  tp.paint(canvas, Offset(center ? x - tp.width / 2 : x, y));
}

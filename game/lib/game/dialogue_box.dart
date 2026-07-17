import 'dart:ui' as ui;

import 'package:flutter/painting.dart';

import '../formats/sprite.dart';
import 'sprite_renderer.dart';
import 'ui_frame.dart';
import 'world.dart';

/// The dialogue box, ported 1:1 from the engine's `b` class (`b.f(Graphics)`)
/// and its setup in `af.a(String,int,int,boolean)`:
///
///   - the box is the **`/ui/k6.ini` frame** (`am` 9-patch), NOT a hand-drawn
///     panel: `x=4, w=af.b-8 (232), h=lineH*3+16`, `y=af.c-lineH*3-5-16`
///     (or `y=5` for `sayUp`);
///   - text is **typed out** progressively, 3 visible lines that page on advance
///     (`b.a(Graphics)`), padding `l=8`, line pitch `b = fontH+2`;
///   - `\N` are **colour codes** indexed into [palette] (`b.java` static init);
///   - the speaker name (split at the fullwidth colon `：`) gets **its own k6
///     frame above the box**;
///   - the advance marker is the animated **`/ui/next.sprite`** at
///     `(x+w-10, y+h-8)`.
class DialogueRenderer {
  final UiFrame frame; // /ui/k6.ini
  final SpriteSheet? nextSheet; // /ui/next.sprite
  final ui.Image? nextPng;
  final AnimPlayer? nextAnim;
  final String? font;

  DialogueRenderer(this.frame,
      {this.nextSheet, this.nextPng, this.nextAnim, this.font});

  /// `b.java` static init: the text colour palette `\0..\8`.
  static const List<int> palette = [
    0xFFFCCC, 0xFFFF00, 0x00FFFF, 0x00FF00, 0xFF00FF,
    0xC0C0C0, 0x00FFFF, 0xFFFFFF, 0x000000,
  ];

  static const double vw = 240, vh = 320;
  static const double pad = 8; // b.l
  static const double fontSize = 11;
  static const double lineH = fontSize + 2; // b.b = af.a + 2
  static const int visibleLines = 3; // b.g — the style arg passed by af (g = 3)
  static const double frameSec = 0.08; // af.a — the engine's 80 ms frame

  // ---- text state, ported from `b` (which owns layout AND drawing) ----
  //
  // The engine lays text out on a FIXED CHARACTER GRID: `b.a(String)` computes
  // `j = (boxW - pad*2) / charW` chars per line, where `charW = af.b + 1` and
  // `af.b = font.stringWidth("宽")` (af.java:1259) — i.e. the width of a CJK
  // cell. That grid only works because every Chinese glyph is one cell wide.
  // Cyrillic is half-width, so the same grid would yield ~16 chars/line and
  // absurd spacing; this is the documented "text layout is metric-driven,
  // re-tune after translation" case, so we word-wrap by measured width instead.
  // Everything else below IS the original: 1 char/frame typing, 3-line pages.
  List<String> _lines = const [];
  Dialogue? _cur;
  int _page = 0; // b.i / g — index of the current 3-line page
  int _revealed = 0; // chars typed on this page (b.a[] + b.h, collapsed)

  /// Adopt [d] as the live line, re-laying it out — the port of `b.a(String)`.
  /// Idempotent: re-syncing the same Dialogue keeps the typing/paging state.
  void sync(Dialogue d) {
    if (identical(_cur, d)) return;
    _cur = d;
    _page = 0;
    _revealed = 0;
    _lines = d.cue
        ? const []
        : _wrap(splitSpeaker(d.text).$2, boxW - pad * 2);
  }

  int get _pageStart => _page * visibleLines;
  bool get _lastPage => _pageStart + visibleLines >= _lines.length;

  /// Chars on the current page (the typing target).
  int get _pageChars {
    var n = 0;
    for (var i = _pageStart; i < _lines.length && i < _pageStart + visibleLines; i++) {
      n += _lines[i].length;
    }
    return n;
  }

  bool get pageComplete => _revealed >= _pageChars;

  /// True once the whole line has been shown — `b.d`. Only then does a tap
  /// close the box (and only then does a select list appear, `b.c(Graphics)`
  /// case 3).
  bool get atEnd => _cur == null || _cur!.cue || (_lastPage && pageComplete);

  /// Type one more character — `b.a(Graphics)` does this once per 80 ms frame.
  void step() {
    if (!pageComplete) _revealed++;
  }

  /// A tap/OK — the port of `b.f()`: first fill the page, then page on.
  void advance() {
    if (!pageComplete) {
      _revealed = _pageChars; // h = g; a[i..] = j
    } else if (!_lastPage) {
      _page++; // i += g
      _revealed = 0; // h = 1
    }
  }

  /// Reveal everything (for static goldens/screenshots).
  void showAll() => _revealed = _pageChars;

  double get boxX => 4;
  double get boxW => vw - 8; // af.b - 8
  double get boxH => lineH * visibleLines + 16;
  double boxY(bool up) => up ? 5 : vh - lineH * visibleLines - 5 - 16;

  /// Split "Имя: текст" / "名字：текст" → (name, body) as `b.a(String)` does
  /// (it searches the fullwidth colon 65306); we accept the ASCII one too.
  static (String?, String) splitSpeaker(String s) {
    var i = s.indexOf('：');
    if (i < 0) i = s.indexOf(':');
    if (i <= 0 || i > 24) return (null, s);
    return (s.substring(0, i).trim(), s.substring(i + 1).trim());
  }

  /// Render [d] at its current typing/paging state (call [sync] first, or let
  /// this do it) — the port of `b.f(Graphics)`.
  void render(ui.Canvas canvas, Dialogue d,
      {int selection = 0, bool up = false}) {
    sync(d);
    final (name, body) = splitSpeaker(d.text);

    if (d.cue) {
      // main_toCue is a bare positioned line in the engine — no k6 frame.
      final lines = _wrap(body, vw - 24);
      var y = vh * 0.5 - lines.length * lineH / 2;
      for (final ln in lines) {
        _text(canvas, ln, vw / 2, y, palette[0], center: true);
        y += lineH;
      }
      return;
    }

    final x = boxX, y = boxY(up), w = boxW, h = boxH;
    frame.draw(canvas, x, y, w, h);

    // Text: the current page, typed out, honouring \N colour runs.
    var shown = 0;
    for (var i = 0; i < visibleLines; i++) {
      final li = _pageStart + i;
      if (li >= _lines.length) break;
      final full = _lines[li];
      final take = (_revealed - shown).clamp(0, full.length);
      shown += full.length;
      if (take <= 0) break;
      _runs(canvas, full.substring(0, take), x + pad, y + pad + i * lineH);
    }

    // The select list only appears once the text has fully shown (b.c case 3).
    if (d.options != null && atEnd) {
      for (var i = 0; i < d.options!.length; i++) {
        final oy = y + pad + (visibleLines - d.options!.length + i) * lineH;
        final sel = i == selection;
        _text(canvas, d.options![i], x + w / 2, oy,
            sel ? palette[1] : palette[0],
            center: true);
      }
    } else if (nextSheet != null && nextPng != null) {
      // b.f: a.a(c + e - 10, d + f - 8) — the animated next arrow.
      renderSpriteFrame(canvas, nextSheet!, nextPng!,
          nextAnim?.spriteFrame ?? 0, x + w - 10, y + h - 8,
          Paint()..filterQuality = FilterQuality.none);
    }

    // Speaker plate: its own k6 frame above the box (b.f last block).
    if (name != null && name.isNotEmpty) {
      final nw = _measure(name) + pad * 4;
      final nh = lineH + pad;
      final ny = y - fontSize - 2;
      frame.draw(canvas, x + pad, ny, nw, nh);
      _text(canvas, name, x + pad * 2 + 8, ny + pad / 2, palette[0]);
    }
  }

  // Draw a line, switching colour on \N runs (default palette[0]).
  void _runs(ui.Canvas canvas, String s, double x, double y) {
    var color = palette[0];
    var dx = x;
    var buf = StringBuffer();
    void flush() {
      if (buf.isEmpty) return;
      final t = buf.toString();
      _text(canvas, t, dx, y, color);
      dx += _measure(t);
      buf = StringBuffer();
    }

    for (var i = 0; i < s.length; i++) {
      final c = s.codeUnitAt(i);
      if (c <= 8) {
        // control byte = colour index
        flush();
        color = palette[c.clamp(0, palette.length - 1)];
        continue;
      }
      buf.writeCharCode(c);
    }
    flush();
  }

  List<String> _wrap(String text, double maxWidth) {
    final out = <String>[];
    for (final para in text.split('\n')) {
      var line = '';
      for (final word in para.split(' ')) {
        final trial = line.isEmpty ? word : '$line $word';
        if (_measure(trial) > maxWidth && line.isNotEmpty) {
          out.add(line);
          line = word;
        } else {
          line = trial;
        }
      }
      out.add(line);
    }
    return out;
  }

  double _measure(String s) {
    final tp = TextPainter(
      text: TextSpan(
          text: s, style: TextStyle(fontSize: fontSize, fontFamily: font)),
      textDirection: TextDirection.ltr,
    )..layout();
    return tp.width;
  }

  void _text(ui.Canvas canvas, String s, double x, double y, int rgb,
      {bool center = false}) {
    if (s.isEmpty) return;
    final tp = TextPainter(
      text: TextSpan(
          text: s,
          style: TextStyle(
              color: Color(0xFF000000 | rgb),
              fontSize: fontSize,
              height: 1.1,
              fontFamily: font)),
      textDirection: TextDirection.ltr,
    )..layout();
    tp.paint(canvas, Offset(center ? x - tp.width / 2 : x, y));
  }

  /// Total wrapped lines for [d] (for paging).
  int lineCount(Dialogue d) =>
      _wrap(splitSpeaker(d.text).$2, boxW - pad * 2).length;

  /// Hit-test a design-space y against the option rows → index, or -1.
  int optionAt(double designY, int count, {bool up = false}) {
    final y = boxY(up);
    for (var i = 0; i < count; i++) {
      final oy = y + pad + (visibleLines - count + i) * lineH;
      if (designY >= oy && designY <= oy + lineH) return i;
    }
    return -1;
  }
}

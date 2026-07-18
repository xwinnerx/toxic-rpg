import 'dart:ui' as ui;

import 'package:flutter/painting.dart';

import '../engine/timing.dart';
import '../formats/sprite.dart';
import 'mosaic_transition.dart';
import 'sprite_renderer.dart';

/// The prologue presentation, ported from the engine's `af.b(Graphics)` (book),
/// `f.b` case 1 (loader) and `ae` (transition):
///
///   1. [BookPhase.story] — a page-turning book. The `start.sprite` sprite plays
///      real animations (via [AnimPlayer]): anim 0 = opening; **odd** anims are
///      page-turns (played with the text hidden); **even** anims are the held
///      illustration shown while that page's text scrolls up beneath the panel.
///      When a page scrolls off, it advances to the next turn; when the turn hits
///      its last frame it flips to the hold and starts the next page. Done when
///      the sprite reaches the last anim.
///   2. [BookPhase.loading] — the native preloader (`ui/jindu` bar + quote + %).
///   3. [BookPhase.transition] — the `ae` pixelated mosaic dissolve into the map.
///
/// Everything advances on the original 80 ms frame clock (`af.a`).
enum BookPhase { story, loading, transition, finished }

/// Optional font family for all book/loader text (null → framework default).
String? bookFontFamily;

/// Hero aphorisms shown on the loading screen (`f.b` case 1), in Russian.
const List<List<String>> loadingQuotes = [
  ['Война рождает героев и смывает всю грязь и муть', '— Паттон'],
  [
    'Мужество и упорство — волшебный талисман: перед ним отступают трудности и исчезают любые преграды',
    '— Джон Куинси Адамс'
  ],
  [
    'Герой не просто храбрее обычных людей — он умеет продлевать пятиминутную храбрость до бесконечности',
    '— Эмерсон'
  ],
  ['За каждым героем скрывается своя трагедия', '— Фицджеральд'],
  ['Даже герой не свободен от изъянов', '— Ларошфуко'],
  ['Настоящий герой тот, у кого хватает мужества принять свою судьбу', '— Гессе'],
  [
    'Герой — тот, кто всё делает до конца, от начала и до предела, не отвлекаясь ни на что',
    '— Бодлер'
  ],
  ['Кто слаб волей, тому не достичь и мудрости', '— Мо-цзы'],
  ['Честолюбие и воля — Полярная звезда в бескрайней тьме ночи', '— Неизвестный'],
  [
    'Герой — это тот, кто в решающий миг делает то, что нужно ради блага людей',
    '— Фучик'
  ],
  ['Герой делает всё, что в его силах, — а обычный человек на это не способен',
    '— Ромен Роллан'],
];

class BookScene {
  final SpriteSheet sheet;
  ui.Image? png; // start.png illustration (null in logic-only tests)
  ui.Image? jindu; // ui/jindu.png loader bar track
  final List<List<String>> pages; // each page = its author-broken lines

  // --- design viewport (af.b × af.c) ---
  static const double vw = 240, vh = 320;

  // --- book layout (af.b) ---
  static const double panelW = 160, panelH = 90, panelTop = 65;
  double get _panelCx => vw / 2;
  double get _panelCy => panelTop + panelH / 2; // ~110
  // 14007390 decimal = 0xD5BC5E (parchment yellow-tan) — the previous
  // 0xD5B69E was a two-hex-digit mis-transcription of this same constant.
  static const Color panelColor = Color(0xFFD5BC5E);
  static const double textTop = 190; // c/2+30
  static const double textStart = 300; // c-20
  static const double lineH = 14;
  static const double fadeBand = 30;

  // --- native pacing (the engine frame, af.a = 80 ms) ---
  /// Seconds per engine frame. Named `frameMs` historically but measured in
  /// SECONDS — kept as an alias so callers keep working; prefer [kFrameSeconds].
  static const double frameMs = kFrameSeconds;
  static const double scrollPerFrame = 2; // af.b: this.j -= 2
  static const int loadingFrames = 12; // f.b: B ~1..12 → 100%

  BookPhase phase = BookPhase.story;
  final AnimPlayer spr; // the book illustration animator
  late final double _illustOx, _illustOy; // fixed origin (stable across frames)
  int page = 0;
  double scroll = 0;
  bool textVisible = true; // false during a page-turn (af.b: l = -1000)
  int _loadStep = 0;
  bool mapReady = false;
  int quoteIndex = 0;
  MosaicTransition? mosaic;

  double get progress => (_loadStep / loadingFrames).clamp(0.0, 1.0);
  List<String> get quote => loadingQuotes[quoteIndex % loadingQuotes.length];

  /// During the transition, whether the map should be drawn beneath the mosaic.
  bool get mapVisibleInTransition =>
      phase == BookPhase.transition && (mosaic?.mapVisible ?? true);

  /// Last sprite anim of the sequence: page 0→anim0, page p→anim 2p (af.b done
  /// condition `spr.anim == this.f`).
  int get _lastAnim => (2 * (pages.length - 1)).clamp(0, sheet.anims.length - 1);

  void Function()? onStoryDone;
  void Function()? onFinished;

  BookScene(this.sheet, this.png, this.pages, {this.jindu, this.quoteIndex = 0})
      : spr = AnimPlayer(sheet, anim: 0) {
    // Fixed illustration origin: centre the union of the used frames on the
    // panel, so the page-turn animation plays in place (no per-frame jitter).
    var b = Rect.zero;
    final upto = sheet.frames.length.clamp(0, 16);
    for (var i = 0; i < upto; i++) {
      final fb = spriteFrameBounds(sheet, i);
      if (fb == Rect.zero) continue;
      b = b == Rect.zero ? fb : b.expandToInclude(fb);
    }
    _illustOx = _panelCx - b.center.dx;
    _illustOy = _panelCy - b.center.dy;
  }

  factory BookScene.fromLore(SpriteSheet sheet, ui.Image? png, List<String> lore,
      {ui.Image? jindu, int quoteIndex = 0}) {
    final pages = [
      for (final p in lore)
        p.split('/n').map((l) => l.trim()).where((l) => l.isNotEmpty).toList()
    ].where((p) => p.isNotEmpty).toList();
    return BookScene(sheet, png, pages.isEmpty ? [<String>[]] : pages,
        jindu: jindu, quoteIndex: quoteIndex);
  }

  double get _pageEnd =>
      textStart + pages[page].length * lineH - textTop + lineH;

  double _acc = 0;
  void update(double dt) {
    // Clamp dt (PLAN.md F0-S3): a boot/font-load frame spike must not flood the
    // accumulator and fast-forward the whole book.
    _acc += dt.clamp(0.0, 0.1);
    var guard = 0;
    while (_acc >= frameMs && guard++ < 5) {
      _acc -= frameMs;
      _step();
    }
    if (_acc > frameMs) _acc = 0; // drop any residual backlog
  }

  void _step() {
    switch (phase) {
      case BookPhase.story:
        _stepStory();
        break;
      case BookPhase.loading:
        final cap = mapReady ? loadingFrames : loadingFrames - 1;
        if (_loadStep < cap) _loadStep++;
        if (mapReady && _loadStep >= loadingFrames) {
          phase = BookPhase.transition;
          mosaic = MosaicTransition();
        }
        break;
      case BookPhase.transition:
        mosaic!.step();
        if (mosaic!.done) {
          phase = BookPhase.finished;
          onFinished?.call();
        }
        break;
      case BookPhase.finished:
        break;
    }
  }

  void _stepStory() {
    // 1. Scroll the current page; when it clears the top, turn the page (af.b).
    if (textVisible) {
      scroll += scrollPerFrame;
      if (scroll >= _pageEnd) {
        if (spr.animIndex >= _lastAnim) {
          _enterLoading();
          return;
        }
        textVisible = false; // hide text (l = -1000) during the turn
        page++;
        spr.setAnim(spr.animIndex + 1); // start the odd "turn" anim
      }
    }
    // 2. Advance the illustration animation.
    spr.step(frameMs * 1000);
    // 3. When an odd (turn) anim finishes → flip to the hold and reveal text.
    if (spr.animIndex.isOdd && spr.isLastFrame) {
      spr.setAnim(spr.animIndex + 1);
      scroll = 0;
      textVisible = true;
    }
  }

  void skip() {
    if (phase == BookPhase.story) _enterLoading();
  }

  void notifyMapReady() => mapReady = true;

  void _enterLoading() {
    phase = BookPhase.loading;
    _loadStep = 0;
    onStoryDone?.call();
  }

  // ---------------------------------------------------------------- rendering
  void render(ui.Canvas canvas) {
    // During the mosaic COVER the loader stays beneath the growing blocks; only
    // once covered (mapVisible) does the owner's map show through the REVEAL.
    final covering = phase == BookPhase.transition && !mapVisibleInTransition;
    if (phase == BookPhase.story || phase == BookPhase.loading || covering) {
      canvas.drawRect(const Rect.fromLTWH(0, 0, vw, vh),
          Paint()..color = const Color(0xFF000000));
    }
    switch (phase) {
      case BookPhase.story:
        _renderPanel(canvas);
        _renderIllustration(canvas);
        if (textVisible) _renderText(canvas);
        _renderSkipHint(canvas);
        break;
      case BookPhase.loading:
        _renderLoader(canvas);
        break;
      case BookPhase.transition:
        if (covering) _renderLoader(canvas); // dissolve OVER the loader
        mosaic?.render(canvas);
        break;
      case BookPhase.finished:
        break;
    }
  }

  void _renderPanel(ui.Canvas canvas) {
    canvas.drawRect(
      Rect.fromCenter(
          center: Offset(_panelCx, _panelCy), width: panelW, height: panelH),
      Paint()..color = panelColor,
    );
  }

  final _spritePaint = Paint()..filterQuality = FilterQuality.none;

  void _renderIllustration(ui.Canvas canvas) {
    final img = png;
    if (img == null) return;
    renderSpriteFrame(
        canvas, sheet, img, spr.spriteFrame, _illustOx, _illustOy, _spritePaint);
  }

  void _renderText(ui.Canvas canvas) {
    final lines = pages[page];
    for (var i = 0; i < lines.length; i++) {
      final y = textStart - scroll + i * lineH;
      if (y < textTop - lineH || y > vh) continue;
      final opacity = ((y - textTop) / fadeBand).clamp(0.0, 1.0);
      _text(canvas, lines[i], _panelCx, y,
          color: const Color(0xFFFFFFFF).withValues(alpha: opacity),
          size: 12,
          anchorCenter: true);
    }
  }

  void _renderSkipHint(ui.Canvas canvas) {
    _text(canvas, 'нажмите — пропустить', vw - 3, vh - 12,
        color: const Color(0x99FFFFFF), size: 9, align: TextAlign.right);
  }

  void _renderLoader(ui.Canvas canvas) {
    final qh = _text(canvas, quote[0], 20, 130,
        color: const Color(0xFFFFFFFF), size: 12, maxWidth: vw - 40);
    _text(canvas, quote[1], vw - 20, 130 + qh + 2,
        color: const Color(0xFFDBDBDB), size: 11, align: TextAlign.right);

    const barW = 110.0, barX = vw / 2 - 55;
    final track = jindu;
    if (track != null) {
      final tw = track.width.toDouble(), th = track.height.toDouble();
      canvas.drawImageRect(track, Rect.fromLTWH(0, 0, tw, th),
          Rect.fromLTWH(vw / 2 - tw / 2, 310 - th, tw, th), _spritePaint);
    }
    canvas.drawRect(Rect.fromLTWH(barX, 302, barW * progress, 2),
        Paint()..color = const Color(0xFF53E0FF));
    _text(canvas, '${(progress * 100).round()}%', vw / 2 + 10, 288,
        color: const Color(0xFFFFFFFF), size: 11);
  }

  double _text(ui.Canvas canvas, String text, double x, double y,
      {required Color color,
      required double size,
      TextAlign align = TextAlign.left,
      double? maxWidth,
      bool anchorCenter = false}) {
    if (text.isEmpty) return 0;
    final tp = TextPainter(
      text: TextSpan(
          text: text,
          style: TextStyle(
              color: color,
              fontSize: size,
              height: 1.15,
              fontFamily: bookFontFamily)),
      textAlign: align,
      textDirection: TextDirection.ltr,
    )..layout(maxWidth: maxWidth ?? (vw - 24));
    double dx;
    if (anchorCenter || align == TextAlign.center) {
      dx = x - tp.width / 2;
    } else if (align == TextAlign.right) {
      dx = x - tp.width;
    } else {
      dx = x;
    }
    tp.paint(canvas, Offset(dx, y));
    return tp.height;
  }
}

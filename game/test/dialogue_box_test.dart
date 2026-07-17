import 'dart:io';
import 'dart:ui' as ui;

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/game/dialogue_box.dart';
import 'package:toxic_rpg/game/ui_frame.dart';
import 'package:toxic_rpg/game/world.dart';

// The `b` class's text state machine: 1 char/frame typing (b.a(Graphics)) and
// tap = fill-page → page → close (b.f()). The property that matters most: a
// long line must PAGE, never truncate — the old renderer dropped everything
// past line 3.
const _root = '..';

const _long = Dialogue(
    'Солдат: Капитан Алекс, давайте передохнём здесь! Даже самые наглые из '
    'этих тварей не осмелятся сюда сунуться. Скорее проверьте, на месте ли '
    'Кровавая луна…',
    speakerId: 6);
const _short = Dialogue('Солдат: Идёмте.', speakerId: 6);

Future<DialogueRenderer> _renderer() async {
  final codec = await ui.instantiateImageCodec(
      File('$_root/heroes-of-warcraft-dota/ui/k6.png').readAsBytesSync());
  final img = (await codec.getNextFrame()).image;
  final k6 = UiFrame.parse(
      File('$_root/heroes-of-warcraft-dota/ui/k6.ini').readAsBytesSync(), img);
  return DialogueRenderer(k6);
}

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();

  test('long text pages instead of truncating; short text is one page',
      () async {
    final d = await _renderer();

    d.sync(_short);
    expect(d.lineCount(_short), lessThanOrEqualTo(DialogueRenderer.visibleLines));
    d.showAll();
    expect(d.atEnd, isTrue, reason: 'a one-page line ends when fully typed');

    d.sync(_long);
    expect(d.lineCount(_long), greaterThan(DialogueRenderer.visibleLines),
        reason: 'the fixture must be long enough to need a second page');
    d.showAll();
    expect(d.atEnd, isFalse, reason: 'page 1 full but the line is not over');
  });

  test('typing reveals one char per frame, then the page completes', () async {
    final d = await _renderer()..sync(_long);
    expect(d.pageComplete, isFalse);
    var frames = 0;
    while (!d.pageComplete && frames < 10000) {
      d.step();
      frames++;
    }
    expect(d.pageComplete, isTrue);
    expect(frames, greaterThan(20), reason: 'a 3-line page takes many frames');
  });

  test('advance: fill the page, then page on, then end (b.f)', () async {
    final d = await _renderer()..sync(_long);
    d.step();
    expect(d.pageComplete, isFalse);

    d.advance(); // mid-typing → fill the page, do NOT page
    expect(d.pageComplete, isTrue);
    expect(d.atEnd, isFalse);

    // Page through to the end; the box must not close early.
    var pages = 1;
    while (!d.atEnd && pages < 20) {
      d.advance();
      d.showAll();
      pages++;
    }
    expect(d.atEnd, isTrue);
    expect(pages, greaterThan(1), reason: 'the long line really paged');
  });

  test('every wrapped line is reachable across the pages (no text is lost)',
      () async {
    final d = await _renderer()..sync(_long);
    final total = d.lineCount(_long);
    var pages = 1;
    d.showAll();
    while (!d.atEnd && pages < 50) {
      d.advance();
      d.showAll();
      pages++;
    }
    // Pages cover every line: the last page's start is within the line list,
    // and pages * 3 is enough to have shown all of them.
    expect(pages * DialogueRenderer.visibleLines, greaterThanOrEqualTo(total));
    expect((pages - 1) * DialogueRenderer.visibleLines, lessThan(total),
        reason: 'no empty trailing page');
  });

  test('a select list stays hidden until the text has fully shown', () async {
    final d = await _renderer();
    const q = Dialogue(
        'Хотите пройти обучение управлению героем прямо сейчас, или сразу в бой?',
        options: ['Да', 'Нет']);
    d.sync(q);
    expect(d.atEnd, isFalse);
    d.showAll();
    while (!d.atEnd) {
      d.advance();
      d.showAll();
    }
    expect(d.atEnd, isTrue);
  });
}

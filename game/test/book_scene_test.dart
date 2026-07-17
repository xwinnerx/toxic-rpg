import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/book_scene.dart';

// The prologue presenter's logic (paging, phase transitions, skip) is image-free
// and driven by fixed dt, so it can be exercised headlessly. The illustration is
// the real /start.sprite (30 frames, 9 anims) parsed from the source jar.
const _root = '..';

SpriteSheet _startSheet() => SpriteSheet.parse(
    File('$_root/heroes-of-warcraft-dota/start.sprite').readAsBytesSync());

// Pump the scene forward by [seconds] in small fixed steps (like the game loop).
void _pump(BookScene b, double seconds, {double dt = 1 / 60}) {
  for (var t = 0.0; t < seconds; t += dt) {
    b.update(dt);
  }
}

void main() {
  final sheet = _startSheet();
  final lore = [
    'a/nb/nc',
    'd/ne/nf/ng',
    'h/ni',
  ];

  group('BookScene', () {
    test('fromLore splits each page on the /n line marker', () {
      final b = BookScene.fromLore(sheet, null, lore);
      expect(b.pages.length, 3);
      expect(b.pages[0], ['a', 'b', 'c']);
      expect(b.pages[1], ['d', 'e', 'f', 'g']);
      expect(b.pages[2], ['h', 'i']);
      expect(b.phase, BookPhase.story);
      expect(b.page, 0);
    });

    test('story auto-advances through pages then enters loading', () {
      final b = BookScene.fromLore(sheet, null, lore);
      var storyDone = 0;
      b.onStoryDone = () => storyDone++;

      // Enough time to scroll every page fully past the top.
      _pump(b, 60);

      expect(b.phase, BookPhase.loading,
          reason: 'after the last page scrolls off, loading begins');
      expect(storyDone, 1, reason: 'onStoryDone fires exactly once');
    });

    test('the illustration frame stays within the sheet', () {
      final b = BookScene.fromLore(sheet, null, lore);
      for (var i = 0; i < 4000; i++) {
        b.update(1 / 60);
        expect(b.spr.spriteFrame, inInclusiveRange(0, sheet.frames.length - 1));
      }
    });

    test('page turns advance the sprite through opening→turn→hold anims', () {
      final b = BookScene.fromLore(sheet, null, lore);
      expect(b.spr.animIndex, 0, reason: 'starts on the opening anim');
      // Drive until the story ends; the sprite must have advanced past anim 0
      // (i.e. real page-turn anims played), not stayed on one banded frame.
      final seen = <int>{};
      for (var i = 0; i < 4000 && b.phase == BookPhase.story; i++) {
        b.update(1 / 60);
        seen.add(b.spr.animIndex);
      }
      expect(seen.length, greaterThan(2),
          reason: 'opening + turn + hold anims all played');
      expect(seen.contains(1), isTrue, reason: 'an odd page-turn anim ran');
    });

    test('skip() jumps straight from story to loading', () {
      final b = BookScene.fromLore(sheet, null, lore);
      var storyDone = 0;
      b.onStoryDone = () => storyDone++;
      b.update(1 / 60); // barely into the story
      expect(b.phase, BookPhase.story);

      b.skip();
      expect(b.phase, BookPhase.loading);
      expect(storyDone, 1);

      b.skip(); // idempotent once past the story
      expect(storyDone, 1);
    });

    // Preloader fills over ~loadingFrames native steps; the mosaic dissolve then
    // covers + reveals (a few seconds of fixed steps).
    final loadingTime = BookScene.loadingFrames * BookScene.frameMs;

    test('the preloader fills to 100% before leaving, even if the map is instant',
        () {
      final b = BookScene.fromLore(sheet, null, lore);
      b.skip();
      b.notifyMapReady(); // map ready immediately
      b.update(loadingTime / 3);
      expect(b.phase, BookPhase.loading,
          reason: 'the bar takes ~loadingFrames steps to fill, stays visible');
      expect(b.progress, lessThan(1.0));
      _pump(b, loadingTime);
      expect(b.progress, 1.0);
      expect(b.phase, isNot(BookPhase.loading));
    });

    test('mosaic transition reveals the map and finishes exactly once', () {
      final b = BookScene.fromLore(sheet, null, lore);
      var finished = 0;
      b.onFinished = () => finished++;
      b.skip();
      b.notifyMapReady();
      _pump(b, loadingTime + 6.0); // loader fill + full mosaic dissolve
      expect(b.phase, BookPhase.finished);
      expect(finished, 1);
    });

    test('mosaic covers before it reveals the map', () {
      final b = BookScene.fromLore(sheet, null, lore);
      b.skip();
      b.notifyMapReady();
      _pump(b, loadingTime);
      expect(b.phase, BookPhase.transition);
      expect(b.mapVisibleInTransition, isFalse,
          reason: 'map hidden until the cover phase completes');
      _pump(b, 6.0);
      expect(b.phase, BookPhase.finished);
    });

    test('a map load slower than the steps still gates the transition', () {
      final b = BookScene.fromLore(sheet, null, lore);
      b.skip();
      _pump(b, 2.0); // well past the fill time, but map not ready yet
      expect(b.phase, BookPhase.loading);
      expect(b.progress, lessThan(1.0), reason: 'held just short of 100%');
      b.notifyMapReady();
      _pump(b, loadingTime);
      expect(b.phase, isNot(BookPhase.loading),
          reason: 'once ready it fills and advances past loading');
    });
  });
}

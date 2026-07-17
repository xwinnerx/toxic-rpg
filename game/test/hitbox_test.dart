import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/sprite_renderer.dart';

// M5 step 3: the sprite loader must KEEP the group-2 rects — they are the hit
// volumes (ac.a() / ac.a(ac)), not "aux" data. The loader used to read and
// discard them, which silently made every attack a no-op.
const _root = '..';

SpriteSheet _load(String name) =>
    SpriteSheet.parse(File('$_root/heroes-of-warcraft-dota/$name').readAsBytesSync());

void main() {
  test('group-2 rects survive the load, across the whole jar', () {
    final files = Directory('$_root/heroes-of-warcraft-dota')
        .listSync(recursive: true)
        .whereType<File>()
        .where((f) => f.path.endsWith('.sprite'));
    var withRects = 0, framesWithRects = 0;
    for (final f in files) {
      final s = SpriteSheet.parse(f.readAsBytesSync());
      var any = false;
      for (final fr in s.frames) {
        // The declared count and the parsed list must agree, or the reader has
        // drifted and every later field in the file is garbage.
        expect(fr.rects.length, fr.g[1],
            reason: '${f.path}: group-2 count vs parsed rects');
        for (final r in fr.rects) {
          expect(r.length, 4);
        }
        if (fr.rects.isNotEmpty) {
          framesWithRects++;
          any = true;
        }
      }
      if (any) withRects++;
    }
    // Measured against the jar before the fix; pins the loss if it regresses.
    expect(withRects, 52, reason: '52 of 106 sprites carry hit volumes');
    expect(framesWithRects, 758);
  });

  test('an idle frame has NO hit volume; an attack frame does (the hit model)',
      () {
    // The player's hit volume is the /effect.sprite overlay, not the sword.
    final effect = _load('effect.sprite');
    final rects = [for (final f in effect.frames) f.rect0];
    expect(rects.any((r) => r != null), isTrue,
        reason: 'effect.sprite must carry hit volumes at all');
    // A zero w/h means "cannot hit this frame" — that is how the engine gates
    // damage to the swing's active frames rather than by a timer.
    final empty = rects.where((r) => r == null || r[2] == 0 || r[3] == 0).length;
    final live = rects.where((r) => r != null && r[2] != 0 && r[3] != 0).length;
    expect(live, greaterThan(0), reason: 'some frames must be able to hit');
    expect(empty, greaterThan(0),
        reason: 'and some must not — else the player would hit permanently');
  });

  test('aabbOverlap is inclusive on the edges (t.java:387)', () {
    // Touching boxes DO collide: the engine uses <=, not <.
    expect(aabbOverlap(0, 0, 10, 10, 10, 0, 10, 10), isTrue,
        reason: 'ax + aw == bx still counts');
    expect(aabbOverlap(0, 0, 10, 10, 11, 0, 10, 10), isFalse);
    // A zero dimension short-circuits to false.
    expect(aabbOverlap(0, 0, 0, 10, 0, 0, 10, 10), isFalse);
    expect(aabbOverlap(0, 0, 10, 10, 0, 0, 10, 0), isFalse);
  });

  test('spritesCollide offsets each volume by its owner\'s position', () {
    final effect = _load('effect.sprite');
    final live = effect.frames.indexWhere(
        (f) => f.rect0 != null && f.rect0![2] != 0 && f.rect0![3] != 0);
    expect(live, greaterThanOrEqualTo(0));
    // Same sprite, same spot → overlaps itself.
    expect(spritesCollide(effect, live, 0, 0, effect, live, 0, 0), isTrue);
    // Far apart → no.
    expect(spritesCollide(effect, live, 0, 0, effect, live, 5000, 5000), isFalse);
  });
}

import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/combat.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/sprite_renderer.dart';

// M5 step 8: the player→enemy hit scan (f.B()). The player damages an enemy
// whenever the player's effect.sprite CURRENT frame has a non-empty collision
// rect overlapping the enemy's body — NO attack-state check. i-frames gate it
// to one hit per 4 frames.
const _root = '..';

SpriteSheet _sheet(String name) => SpriteSheet.parse(
    File('$_root/heroes-of-warcraft-dota/$name').readAsBytesSync());

EnemyDb _db() => EnemyDb(DbTable.parse(
    File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db').readAsBytesSync()));

/// An effect frame index whose collision rect is non-empty (a live swing).
int _liveEffectFrame(SpriteSheet effect) => effect.frames.indexWhere(
    (f) => f.rect0 != null && f.rect0![2] != 0 && f.rect0![3] != 0);

/// A dj body frame with a non-empty rect (so the two volumes can overlap).
int _liveBodyFrame(SpriteSheet dj) => dj.frames.indexWhere(
    (f) => f.rect0 != null && f.rect0![2] != 0 && f.rect0![3] != 0);

Combatant _player() =>
    Combatant(attack: 5, defence: 0, hitRate: 100, hp: 100);

Enemy _goblin(SpriteSheet dj, int bodyFrame, {double x = 0, double y = 0}) {
  final en = _db().type(1)!;
  final e = Enemy(en, 1, 0, 0);
  e
    ..x = x
    ..y = y
    ..bodySheet = dj
    ..bodyFrame = bodyFrame;
  return e;
}

void main() {
  test('an idle/empty effect frame connects with nothing', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    // frame 0 of effect is idle → empty rect → no volume.
    final idle = effect.frames.indexWhere(
        (f) => f.rect0 == null || f.rect0![2] == 0 || f.rect0![3] == 0);
    expect(idle, greaterThanOrEqualTo(0));
    final goblin = _goblin(dj, _liveBodyFrame(dj));
    final sparks = scanPlayerHits(
        effect, idle, 0, 0, _player(), [goblin], JavaRandom(1));
    expect(sparks, isEmpty, reason: 'no hit volume this frame → no damage');
    expect(goblin.hp, 80);
  });

  test('a live swing frame overlapping a goblin damages it, once', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final ef = _liveEffectFrame(effect);
    final bf = _liveBodyFrame(dj);
    // Co-locate the two so their rects certainly overlap.
    final goblin = _goblin(dj, bf, x: 0, y: 0);
    final sparks = scanPlayerHits(
        effect, ef, 0, 0, _player(), [goblin], JavaRandom(1));
    expect(sparks, hasLength(1), reason: 'the swing connected');
    expect(goblin.hp, 79, reason: '5 - 4 = 1 damage (O1)');
    expect(goblin.iframes, 3, reason: 'a hit arms 3 i-frames');
  });

  test('i-frames gate to exactly one hit per 4 frames', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final ef = _liveEffectFrame(effect);
    final goblin = _goblin(dj, _liveBodyFrame(dj));
    final rng = JavaRandom(1);
    final player = _player();

    var hits = 0;
    var hp = goblin.hp;
    // 12 frames of the swing held on the goblin: hits should land on frames
    // 0, 4, 8 (i-frames 3,2,1 block the three between each).
    for (var frame = 0; frame < 12; frame++) {
      final sparks =
          scanPlayerHits(effect, ef, 0, 0, player, [goblin], rng);
      if (sparks.isNotEmpty) {
        hits++;
        expect(goblin.hp, lessThan(hp), reason: 'a landed hit lowers HP');
        hp = goblin.hp;
      }
      goblin.tickIframes(); // aj.e()'s per-frame i-frame decrement
    }
    expect(hits, 3, reason: 'one hit on frames 0, 4, 8 — one per 4 frames');
  });

  test('a dead-HP enemy in the die/emerge state is not scanned', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final ef = _liveEffectFrame(effect);
    final goblin = _goblin(dj, _liveBodyFrame(dj))..state = EnemyState.die;
    final sparks = scanPlayerHits(
        effect, ef, 0, 0, _player(), [goblin], JavaRandom(1));
    expect(sparks, isEmpty);
  });

  test('a far-away goblin is not hit', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final ef = _liveEffectFrame(effect);
    final goblin = _goblin(dj, _liveBodyFrame(dj), x: 5000, y: 5000);
    final sparks = scanPlayerHits(
        effect, ef, 0, 0, _player(), [goblin], JavaRandom(1));
    expect(sparks, isEmpty);
    expect(goblin.hp, 80);
  });
}

import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/engine/timing.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/combat.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/sprite_renderer.dart';

// Reproduces the LIVE swing exactly: a real attack anim PLAYED frame-by-frame
// (not a hand-picked hitbox frame) against a goblin one tile to the right, at
// the real tile anchors. Catches the wiring/geometry the browser couldn't
// confirm.
const _root = '..';

SpriteSheet _sheet(String n) =>
    SpriteSheet.parse(File('$_root/heroes-of-warcraft-dota/$n').readAsBytesSync());

void main() {
  test('a played attack-right swing connects with a goblin one tile right', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final db = EnemyDb(DbTable.parse(
        File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db').readAsBytesSync()));

    // Player at tile (4,27): anchor (72, 448). Goblin at (5,27): (88, 448).
    final px = spriteAnchorX(4).toDouble(), py = spriteAnchorY(27).toDouble();
    final goblin = Enemy(db.type(1)!, 1, 5, 27, dir: Dir.left)
      ..bodySheet = dj;
    final bodyAnim = AnimPlayer(dj, anim: 1); // stand-left, as the render loop sets

    final player = Combatant(attack: 10, defence: 0, hitRate: 100, hp: 100);
    final rng = JavaRandom(1);

    // Play attack-right (anim 17) for a full cycle, scanning each frame like
    // main.dart's _stepAttack does — feeding the goblin its live body frame.
    final effectAnim = AnimPlayer(effect, anim: 17);
    var landed = 0;
    for (var f = 0; f < 8; f++) {
      goblin.tickIframes();
      bodyAnim.step(kFrameMs);
      goblin.bodyFrame = bodyAnim.spriteFrame;
      effectAnim.step(kFrameMs);
      final sparks = scanPlayerHits(
          effect, effectAnim.spriteFrame, px, py, player, [goblin], rng);
      if (sparks.isNotEmpty) landed++;
    }
    expect(landed, greaterThan(0),
        reason: 'the played swing must connect at its active frames');
    expect(goblin.hp, lessThan(80), reason: 'HP dropped');
  });

  test('every facing swing connects with an adjacent goblin', () {
    final effect = _sheet('effect.sprite');
    final dj = _sheet('dj.sprite');
    final db = EnemyDb(DbTable.parse(
        File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db').readAsBytesSync()));

    // Attack anim base per facing (aj.j, d==0): D 8, L 11, U 14, R 17.
    // Place the goblin in the matching direction, one tile away.
    final cases = <(int dir, int base, int gTileDx, int gTileDy)>[
      (Dir.right, 17, 1, 0),
      (Dir.left, 11, -1, 0),
      (Dir.down, 8, 0, 1),
      (Dir.up, 14, 0, -1),
    ];
    for (final c in cases) {
      final px = spriteAnchorX(10).toDouble(), py = spriteAnchorY(10).toDouble();
      final goblin = Enemy(db.type(1)!, 1, 10 + c.$3, 10 + c.$4)..bodySheet = dj;
      final body = AnimPlayer(dj, anim: 0);
      goblin.bodyFrame = body.spriteFrame;
      final player = Combatant(attack: 10, defence: 0, hitRate: 100, hp: 100);
      final anim = AnimPlayer(effect, anim: c.$2);
      var landed = 0;
      for (var f = 0; f < 8; f++) {
        goblin.tickIframes();
        anim.step(kFrameMs);
        final s = scanPlayerHits(
            effect, anim.spriteFrame, px, py, player, [goblin], JavaRandom(1));
        if (s.isNotEmpty) landed++;
      }
      expect(landed, greaterThan(0),
          reason: 'facing dir=${c.$1} (anim ${c.$2}) must reach the goblin');
    }
  });
}

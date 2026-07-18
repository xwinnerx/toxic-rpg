import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/world.dart';

// al.f() state 2's player-overlap revert is gated on `al.m:Z` — the SAUNTER
// enable, default FALSE (the only write is addNpcSaunter; the al ctor's
// `iconst_1; putfield m:B` is the DIFFERENT inherited byte, a CFR collision
// that once read as "collision on by default"). So a PLAIN routed NPC walks
// straight through/onto the player, and only a sauntering one reverts.
void main() {
  test('a plain routed NPC walks THROUGH the player (al.m:Z default false)',
      () {
    final w = GameWorld();
    w.player
      ..tileX = 7
      ..tileY = 14; // anchor (120, 240)

    // A goblin two tiles above, routed straight down ONTO the player's tile.
    final gob = Actor.atTile(19, 7, 12)..setRoute('D2');
    w.npcs.add(gob);
    for (var i = 0; i < 100 && gob.walking; i++) {
      w.stepRoutes();
    }
    expect(gob.walking, isFalse, reason: 'the route completes unobstructed');
    expect(gob.y, w.player.y, reason: 'lands exactly on the scripted tile');
  });

  test('a SAUNTER-flagged NPC reverts the overlapping step (al.m:Z set)', () {
    final w = GameWorld();
    w.player
      ..tileX = 7
      ..tileY = 14;

    final gob = Actor.atTile(19, 7, 12)
      ..collision = true // what addNpcSaunter's al.a(String,int,byte[]) sets
      ..setRoute('D2');
    w.npcs.add(gob);
    for (var i = 0; i < 200; i++) {
      w.stepRoutes();
      expect(gob.collidesWith(w.player), isFalse,
          reason: 'the revert keeps the boxes disjoint');
    }
    expect(gob.y, lessThan(w.player.y), reason: 'frozen short, above');
  });

  test('a route clear of the player still lands exactly (no false stop)', () {
    final w = GameWorld();
    w.player
      ..tileX = 0
      ..tileY = 0;

    // Far from the player: the walk must complete normally, grid-aligned.
    final npc = Actor.atTile(8, 10, 10)..setRoute('R3');
    w.npcs.add(npc);
    for (var i = 0; i < 100 && npc.walking; i++) {
      w.stepRoutes();
    }
    expect(npc.walking, isFalse, reason: 'the route completed');
    expect(npc.x, spriteAnchorX(13).toDouble()); // 10 + 3 tiles right
    expect(npc.y, spriteAnchorY(10).toDouble());
  });
}

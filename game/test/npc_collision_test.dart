import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/world.dart';

// al.f() state 2: a walking NPC reverts any step that would overlap the
// player's collision box (q=20, r=10), so it stops ONE box short instead of
// walking onto the hero — the prologue ambush "surround", not a pile-on.
void main() {
  test('an NPC routed onto the player stops a collision-box short', () {
    final w = GameWorld();
    w.player
      ..tileX = 7
      ..tileY = 14; // anchor (120, 240)

    // A goblin two tiles above, routed straight down onto the player's tile.
    final gob = Actor.atTile(19, 7, 12)..setRoute('D2');
    w.npcs.add(gob);

    for (var i = 0; i < 200; i++) {
      w.stepRoutes();
      // It must NEVER share the player's box while approaching.
      expect(gob.collidesWith(w.player), isFalse,
          reason: 'the goblin never walks onto the hero');
    }
    // It ends up directly above the hero (tile 13), not on him (tile 14).
    final gTileY = (gob.y / kTile).floor() - 1;
    expect(gTileY, 13);
    expect(gob.y, lessThan(w.player.y), reason: 'stopped above the player');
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

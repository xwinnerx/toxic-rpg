import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/game/actor.dart';

// The `al` route state machine: "U6R3U1" = up 6 tiles, right 3, up 1, walked at
// 6 px/frame (x.java default), one al.f() per 80 ms frame.
void main() {
  test('parseRoute splits <dir><count> pairs and stops at junk', () {
    expect(Actor.parseRoute('U6R3U1'), ['U6', 'R3', 'U1']);
    expect(Actor.parseRoute('U4'), ['U4']);
    expect(Actor.parseRoute(''), isEmpty);
    expect(Actor.parseRoute('U1XX'), ['U1']); // bad pair ends the route
  });

  test('a route walks the actor exactly N tiles and then stops', () {
    final a = Actor.atTile(1, 5, 10);
    final x0 = a.x, y0 = a.y;
    a.setRoute('U2');
    var guard = 0;
    while (a.walking && guard++ < 500) {
      a.step();
    }
    expect(a.x, x0, reason: 'a vertical route must not drift sideways');
    expect(a.y, y0 - 2 * kTile, reason: 'U2 = two tiles up');
    expect(a.walking, isFalse);
  });

  test('multi-leg route ends on the right tile and restores facing', () {
    final a = Actor.atTile(1, 5, 10, dir: Dir.right);
    a.setRoute('U6R3U1');
    var guard = 0;
    while (a.walking && guard++ < 2000) {
      a.step();
    }
    expect(a.x, spriteAnchorX(5 + 3));
    expect(a.y, spriteAnchorY(10 - 7));
    expect(a.dir, Dir.right, reason: 'al.f restores this.d when the route ends');
  });

  test('a 0-count step only turns, it does not move', () {
    final a = Actor.atTile(1, 5, 10, dir: Dir.down);
    final x0 = a.x, y0 = a.y;
    a.setRoute('L0');
    var guard = 0;
    while (a.walking && guard++ < 50) {
      a.step();
    }
    expect([a.x, a.y], [x0, y0]);
  });

  test('facing + anim follow the source tables (walk = stand + 4)', () {
    final a = Actor.atTile(1, 5, 10);
    // stand D=0, L=1, U=2, R=3
    a.dir = Dir.down;
    expect(a.animIndex, 0);
    a.dir = Dir.left;
    expect(a.animIndex, 1);
    a.dir = Dir.up;
    expect(a.animIndex, 2);
    a.dir = Dir.right;
    expect(a.animIndex, 3);

    a.setRoute('L4');
    a.step(); // state 1 → picks the leg, faces left, targets
    a.step(); // state 2 → moving
    expect(a.dir, Dir.left);
    expect(a.moving, isTrue);
    expect(a.animIndex, 5, reason: 'walk-left = stand-left(1) + 4');
  });

  test('speed is per-axis and defaults to 6 px/frame (x.java)', () {
    final a = Actor.atTile(1, 5, 10);
    expect([a.speedX, a.speedY], [6, 6]);
    final y0 = a.y;
    a.setRoute('U9');
    a.step(); // take the leg
    a.step(); // one frame of movement
    expect(y0 - a.y, 6);

    final b = Actor.atTile(2, 5, 10)..speedY = 2;
    final by0 = b.y;
    b.setRoute('U9');
    b.step();
    b.step();
    expect(by0 - b.y, 2);
  });
}

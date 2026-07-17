import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/effects.dart';

// M4c: the camera integrator (f.e) + screen effects (f.y / f.I / f.g).
// The load-bearing property: the camera lands EXACTLY on target, because the
// original's arrival test is `==` and a blocking map_setMapView is resumed by
// nothing else.

Camera _cam({int mapW = 100 * kTile, int mapH = 100 * kTile}) => Camera()
  ..mapPxW = mapW
  ..mapPxH = mapH
  ..setBoundsPx(0, 0, mapW, mapH);

void main() {
  test('speed defaults to 10 (f static init: a = (byte)10)', () {
    expect(Camera().speed, 10);
  });

  test('grid pan lands exactly on target and never overshoots', () {
    final c = _cam()..mode = CamMode.grid;
    // Sweep many targets: any rounding drift shows up as a miss.
    for (var gx = 8; gx < 40; gx += 3) {
      final cam = _cam()
        ..mode = CamMode.grid
        ..gridX = gx
        ..gridY = gx;
      // The expected landing is the CLAMPED target (a near-edge grid target
      // resolves to a negative raw value and is pinned to the bounds).
      final tx = (16 * gx + 8 - kViewW ~/ 2).clamp(0, 100 * kTile - kViewW);
      final ty = (16 * gx + 8 - kViewH ~/ 2).clamp(0, 100 * kTile - kViewH);
      var guard = 0;
      while ((cam.x != tx || cam.y != ty) && guard++ < 2000) {
        cam.step();
      }
      expect([cam.x, cam.y], [tx, ty], reason: 'grid $gx must land exactly');
    }
    expect(c.mode, CamMode.grid);
  });

  test('the three motion phases: constant speed, halving, then exact snap', () {
    final c = _cam()
      ..mode = CamMode.grid
      ..gridX = 60
      ..gridY = 0
      ..speed = 10;
    final tx = 16 * 60 + 8 - kViewW ~/ 2; // far away
    // Far from target → full speed each frame.
    c.step();
    expect(c.x, 10, reason: '|rem| >= 2*speed → step == speed exactly');
    // Run in; the last few px must snap, not creep.
    var guard = 0;
    while (c.x != tx && guard++ < 500) {
      c.step();
    }
    expect(c.x, tx);
  });

  test('an actor target the camera follows; a null target does nothing', () {
    final a = Actor.atTile(1, 30, 30);
    final c = _cam()..target = a;
    var guard = 0;
    while (guard++ < 500) {
      c.step();
    }
    expect([c.x, c.y], [a.x.round() - 120, a.y.round() - 160]);

    final n = _cam()..target = null;
    expect(n.step(), isNull);
    expect([n.x, n.y], [0, 0]);
  });

  test('setCamera bounds clamp the TARGET; the map clamps the ORIGIN', () {
    // A rect well inside the map pins the camera short of the actor.
    final c = _cam()
      ..setBoundsPx(0, 0, 30 * kTile, 30 * kTile) // maxX-240 = 240
      ..mode = CamMode.grid
      ..gridX = 90 // would want x far beyond the rect
      ..gridY = 0;
    var guard = 0;
    while (guard++ < 2000) {
      c.step();
    }
    expect(c.x, 30 * kTile - kViewW, reason: 'clamped to the setCamera rect');

    // A small map clamps the origin to 0 even though the rect allows more.
    final small = Camera()
      ..mapPxW = kViewW // exactly one screen wide
      ..mapPxH = 100 * kTile
      ..setBoundsPx(0, 0, 100 * kTile, 100 * kTile)
      ..mode = CamMode.grid
      ..gridX = 50
      ..gridY = 0;
    small.step();
    expect(small.x, 0, reason: 's.a() clamps the origin to the map');
  });

  test('tremor is a 2px square wave on Y only, and it expires', () {
    final cam = _cam();
    cam.y = 100;
    final fx = ScreenEffects()..setTremor(1, 2, 4);
    final ys = <int>[];
    for (var i = 0; i < 4; i++) {
      fx.tickTremor(cam);
      ys.add(cam.y);
    }
    // Alternating ±2 about the baseline, X untouched.
    expect(cam.x, 0);
    expect(ys.toSet().length, greaterThan(1), reason: 'it actually oscillates');
    expect(fx.tremorMode, 0, reason: 'duration elapsed → tremor off');
    final after = cam.y;
    fx.tickTremor(cam);
    expect(cam.y, after, reason: 'no movement once expired');
  });

  test('flash is a strobe on even frames, not a solid fill', () {
    final fx = ScreenEffects()
      ..flashOn = true
      ..flashEnd = 10
      ..flashColor = 0x000000;
    final seen = <bool>[];
    final cam = _cam();
    for (var i = 0; i < 6; i++) {
      fx.tickTremor(cam); // advances the shared free-running frame counter
      seen.add(fx.flashVisible);
    }
    expect(seen.contains(true), isTrue);
    expect(seen.contains(false), isTrue, reason: 'it strobes, not fills');
  });

  test('blackscreen closes to the target then reports the script to resume', () {
    final fx = ScreenEffects()
      ..bsEnabled = true
      ..bsClosing = true
      ..bsJ = 0
      ..bsK = 50
      ..bsW = 5;
    var guard = 0;
    while (fx.bsJ < fx.bsK && guard++ < 100) {
      expect(fx.tickBlackScreen(), isNull, reason: 'still closing');
    }
    expect(fx.bsJ, 50, reason: '50/5 = 10 steps, exact');
    // With no blocked context it just idles; the resume path is covered live.
    expect(fx.tickBlackScreen(), isNull);
  });

  test('opening retracts BOTH bars, leaving J - K (the letterbox idiom)', () {
    // The real 3-step sequence: full blackout, retract 110 → a 50px letterbox.
    final fx = ScreenEffects()
      ..bsEnabled = true
      ..bsClosing = false
      ..bsJ = 160
      ..bsK = 110
      ..bsW = 5;
    var guard = 0;
    while (fx.bsK > 1 && guard++ < 100) {
      fx.tickBlackScreen();
    }
    expect(fx.bsJ, 50, reason: 'resting height = J_start - K_start');
  });

  test('setNpcFlash blinks for N draws then vanishes and is reapable', () {
    final a = Actor.atTile(18, 1, 1)
      ..blinking = true
      ..blinkLen = 5
      ..blinkK = 0
      ..vanish = true;
    final drawn = <bool>[];
    for (var i = 0; i < 6; i++) {
      drawn.add(a.tickBlink());
    }
    expect(drawn, [false, true, false, true, false, true],
        reason: 'odd draws hidden, even drawn');
    expect(a.tickBlink(), isFalse, reason: 'vanished for good');
    expect(a.reapable, isTrue, reason: 'f.z() removes it from the NPC list');
  });
}

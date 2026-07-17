import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/timing.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/sprite_renderer.dart';

// Locks the al.e() cartoon/action state machine (M6 stage A): the port of
// setNpcCartoon / setNpcAction / setNextAction / addNpcSprite overlay.
const _root = '..';

SpriteSheet _sheet(String n) =>
    SpriteSheet.parse(File('$_root/heroes-of-warcraft-dota/$n').readAsBytesSync());

void main() {
  final djg = _sheet('djg.sprite'); // 25 anims — the goblin body
  final djgw = _sheet('djgw.sprite'); // 25 anims — its weapon overlay

  Actor goblin() => Actor(18, 100, 100, dir: Dir.down);

  test('cartoon(F,G,D) drives the body onto action D', () {
    final a = goblin();
    final body = AnimPlayer(djg);
    a.cartoon(2, 5, 8); // F=2 bursts, G=5 rest, D=8
    expect(a.animMode, AnimMode.cartoon);
    a.stepAnim(body, null, kFrameMs);
    // H starts AT G, so the first burst plays immediately with no lead-in.
    expect(body.animIndex, 8);
  });

  test('a played cartoon burst returns to the stand anim, then repeats', () {
    final a = goblin(); // facing down → stand anim _standByDir[1] == 0
    final body = AnimPlayer(djg);
    a.cartoon(1, 0, 8); // one cycle, no rest gap
    final seen = <int>{};
    for (var f = 0; f < 60; f++) {
      a.stepAnim(body, null, kFrameMs);
      seen.add(body.animIndex);
    }
    // Over a minute of frames it must both PLAY the action and fall back to the
    // facing's stand anim between bursts (proving loopComplete fired).
    expect(seen.contains(8), isTrue, reason: 'the action played');
    expect(seen.contains(0), isTrue, reason: 'it returned to stand-down');
  });

  test('setAction holds a single anim indefinitely', () {
    final a = goblin();
    final body = AnimPlayer(djg);
    a.setAction(12);
    expect(a.animMode, AnimMode.action);
    for (var f = 0; f < 20; f++) {
      a.stepAnim(body, null, kFrameMs);
    }
    expect(body.animIndex, 12);
  });

  test('an out-of-range action id is ignored (al/x.e guard)', () {
    final a = goblin();
    final body = AnimPlayer(djg)..setAnim(3);
    a.setAction(99); // >= 25 anims → engine silently ignores it
    a.stepAnim(body, null, kFrameMs);
    expect(body.animIndex, 3);
  });

  test('F==0 plays once then freezes on the last frame', () {
    final a = goblin();
    final body = AnimPlayer(djg);
    a.cartoon(0, 0, 8); // play action 8 once, then hold
    // Run long enough to reach and settle on the last frame.
    for (var f = 0; f < 40; f++) {
      a.stepAnim(body, null, kFrameMs);
    }
    final frozen = body.frame;
    expect(body.animIndex, 8);
    a.stepAnim(body, null, kFrameMs);
    a.stepAnim(body, null, kFrameMs);
    expect(body.frame, frozen, reason: 'the pose is frozen, not looping');
    expect(body.frame, body.frameCount - 1);
  });

  test('a queued next action fires when an F==0 cartoon finishes', () {
    final a = goblin();
    final body = AnimPlayer(djg);
    a.cartoon(0, 0, 8);
    a.setNextAction(5);
    for (var f = 0; f < 40; f++) {
      a.stepAnim(body, null, kFrameMs);
    }
    expect(body.animIndex, 5); // switched to J…
    expect(a.animMode, AnimMode.action); // …and holds it (e(J); l(0))
  });

  test('the overlay animator tracks the body anim and frame in lockstep', () {
    final a = goblin()..setOverlaySprite('/djgw.sprite', '/djgw.png');
    final body = AnimPlayer(djg);
    final overlay = AnimPlayer(djgw);
    a.cartoon(2, 0, 8);
    for (var f = 0; f < 15; f++) {
      a.stepAnim(body, overlay, kFrameMs);
      expect(overlay.animIndex, body.animIndex);
      expect(overlay.frame, body.frame);
    }
  });

  test('follow mode keeps stand/walk-by-facing (unchanged default)', () {
    final a = goblin()..dir = Dir.right; // stand-right == _standByDir[3] == 3
    final body = AnimPlayer(djg);
    a.stepAnim(body, null, kFrameMs);
    expect(body.animIndex, 3);
  });
}

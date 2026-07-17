import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/vm.dart';

// M4a: the wcww opening cutscene runs top-to-bottom, blocking on dialogue and
// resuming on input (trace-parity, headless — no UI needed). Uses the
// authoritative .rc-unpacked script.
const _root = '..';

SModule _wcww() => SModule.parse(
    '/map/wcww/wcww.s',
    File('$_root/reverse/converted/scripts/map/wcww/wcww.s').readAsBytesSync());

void main() {
  group('wcww.s cutscene (M4a dialogue backbone)', () {
    late ScriptEngine engine;
    late GameWorld world;

    setUp(() {
      engine = ScriptEngine();
      world = GameWorld();
      registerGameHandlers(engine, world);
      registerCutsceneHandlers(engine, world);
      final m = _wcww();
      engine.addModule(m);
      engine.spawn(m, 'main');
    });

    var _now = 0;
    // Tick (advancing the clock past any sleep()) until dialogue appears or the
    // script finishes.
    void runToDialogue() {
      for (var i = 0; i < 200; i++) {
        if (world.dialogue != null || engine.idle) return;
        _now += 3000; // clear the longest sleep() (2000 ms)
        engine.tick(_now);
      }
    }

    test('first line blocks the VM with the soldier speaking', () {
      _now = 0;
      engine.tick(0); // run from the top to the first blocking command
      expect(world.dialogue, isNotNull, reason: 'VM suspended on a main_say');
      expect(world.dialogue!.text, contains('阿历克斯队长'));
      expect(world.dialogue!.speakerId, 6);
      // The map-name banner was set on the way in.
      expect(world.mapName, '王城外围');
    });

    test('advancing steps through the scripted dialogue in order', () {
      _now = 0;
      engine.tick(0);
      final lines = <String>[];
      var guard = 0;
      while (world.dialogue != null && guard++ < 400) {
        lines.add(world.dialogue!.text);
        if (world.dialogue!.options != null) {
          world.chooseSelect(1); // skip the tutorial ("否")
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      // Reached the end without an unhandled command (else dispatch throws).
      expect(guard, lessThan(400), reason: 'cutscene terminated');
      expect(engine.idle, isTrue, reason: 'the main context returned');
      // The scripted order held: soldier line, then the footsteps cue.
      expect(lines.first, contains('阿历克斯队长'));
      expect(lines[1], contains('脚步声'));
      expect(lines.length, greaterThan(25), reason: 'the full cinematic played');
      // The Yes/No tutorial prompt appeared as a choice.
      expect(lines.any((l) => l.contains('新手教学')), isTrue);
    });

    test('choosing "yes" plays the movement/attack tutorial dialogue', () {
      _now = 0;
      engine.tick(0);
      var sawTutorial = false;
      var guard = 0;
      while (world.dialogue != null && guard++ < 400) {
        final d = world.dialogue!;
        if (d.options != null) {
          world.chooseSelect(0); // "是" → tutorial
        } else {
          if (d.text.contains('持续移动') || d.text.contains('攻击')) {
            sawTutorial = true;
          }
          world.advanceDialogue();
        }
        runToDialogue();
      }
      expect(sawTutorial, isTrue, reason: 'the teach-keys dialogue ran');
      expect(engine.idle, isTrue);
    });
  });
}

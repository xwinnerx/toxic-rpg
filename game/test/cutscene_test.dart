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

    void init() {
      engine = ScriptEngine();
      world = GameWorld();
      registerGameHandlers(engine, world);
      registerCutsceneHandlers(engine, world);
      final m = _wcww();
      engine.addModule(m);
      engine.spawn(m, 'main');
    }

    setUp(init);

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

    // Structural (translation-agnostic): play the cutscene, choosing option
    // [pick] at the tutorial prompt. Returns the dialogue records seen.
    List<Dialogue> playThrough(int pick) {
      _now = 0;
      engine.tick(0);
      final seen = <Dialogue>[];
      var guard = 0;
      while (world.dialogue != null && guard++ < 500) {
        seen.add(world.dialogue!);
        if (world.dialogue!.options != null) {
          world.chooseSelect(pick);
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      return seen;
    }

    test('first line blocks the VM on a tap-to-continue say', () {
      _now = 0;
      engine.tick(0);
      final d = world.dialogue;
      expect(d, isNotNull, reason: 'VM suspended on a main_say');
      expect(d!.cue, isFalse);
      expect(d.options, isNull);
      expect(d.speakerId, 6, reason: 'the soldier speaks first');
      expect(world.mapName, isNotNull, reason: 'map-name banner was set');
    });

    test('the full cinematic plays: cue, choice, and a clean return', () {
      final seen = playThrough(1); // skip the tutorial
      expect(engine.idle, isTrue, reason: 'the main context returned');
      expect(seen.length, greaterThan(25), reason: 'the whole cinematic ran');
      expect(seen.any((d) => d.cue), isTrue, reason: 'a timed cue appeared');
      expect(seen.any((d) => d.options != null), isTrue,
          reason: 'the Yes/No tutorial prompt appeared');
    });

    test('choosing "yes" adds the tutorial dialogue vs choosing "no"', () {
      final withTut = playThrough(0).length; // 是 → tutorial branch
      init(); // reset the VM + world for a second run
      final without = playThrough(1).length; // 否 → skip
      expect(withTut, greaterThan(without),
          reason: 'the teach-keys branch adds lines');
    });
  });
}

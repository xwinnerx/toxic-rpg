import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/camera_fx.dart';
import 'package:toxic_rpg/game/enemy_handlers.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/sprite_renderer.dart';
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
    late AnimPlayer heroAnim; // drives the player's cast-anim gate (aj.k())

    // The skill system reads real data: skill.db + the /skillN sheets (M6-C).
    SpriteSheet? sheet(String base) {
      final f = File('$_root/heroes-of-warcraft-dota$base.sprite');
      return f.existsSync() ? SpriteSheet.parse(f.readAsBytesSync()) : null;
    }

    void init() {
      engine = ScriptEngine();
      world = GameWorld()
        ..skillDb = DbTable.parse(
            File('$_root/heroes-of-warcraft-dota/gamedb/skill.db')
                .readAsBytesSync())
        ..skillSheets = sheet;
      heroAnim = AnimPlayer(sheet('/actor1')!);
      // start.s seeds the hero before the map script runs; without it the
      // relative routes (U4 …) walk from (0,0) into negative space.
      world.player.tileX = 4; // map_setPlayerTo(4, 27)
      world.player.tileY = 27;
      registerGameHandlers(engine, world);
      registerCameraHandlers(engine, world);
      registerEnemyHandlers(engine, world);
      registerCutsceneHandlers(engine, world);
      final m = _wcww();
      engine.addModule(m);
      engine.spawn(m, 'main');
    }

    setUp(init);

    var _now = 0;
    // A per-frame probe for tests that must observe transient state (an active
    // skill, a live effect) that can start AND finish between dialogues.
    void Function()? onFrame;
    // Every dialogue the run has shown, cues included — cues are not stopped
    // at (they cannot be tapped before minSkipMs; the blocking ones
    // auto-advance on the clock, exactly like the original's FIRE gate).
    final seenAll = <Dialogue>[];
    Dialogue? _lastSeen;
    // Drive the VM *and* the actors on the engine's 80 ms frame until a
    // TAPPABLE dialogue appears or nothing can progress. Routes must be
    // pumped: a blocking map_setNpcRoute suspends the script until the walk
    // lands (al.f), so a VM-only loop deadlocks — and `engine.idle` is true
    // during that walk, which is why "idle" alone is not the stop condition.
    void runToDialogue() {
      for (var i = 0; i < 20000; i++) {
        final d = world.dialogue;
        if (d != null && !identical(d, _lastSeen)) {
          _lastSeen = d;
          seenAll.add(d);
        }
        if (d != null && !d.cue) return; // says/choices stop; cues play out
        if (d == null && engine.idle && !world.anyWalking && !world.anySkillActive) {
          return;
        }
        // Hold FIRE through cues, like a fast player: advanceDialogue's own
        // gate refuses it until minSkipMs has elapsed (af.java:576) — also
        // the only way past a durationMs==0 (key-only) cue.
        if (d != null && d.cue) world.advanceDialogue();
        engine.tick(_now);
        world.stepRoutes();

        world.stepFrame(); // camera + fx run on the same 80 ms frame
        world.tickCutscene(0.08); // cue elapsed/auto-advance (main does this)
        // The hero's animator runs every frame (main.dart does the same) —
        // without it map_playSkill never releases: the cast anim gates it.
        world.player.stepAnim(heroAnim, null, 80);
        onFrame?.call();
        _now += 80; // af.a — the frame the sleeps are counted in
      }
    }

    // Act as the player at a tutorial gate: press each taught key in turn.
    // Without this, map_setTeachKey blocks the cutscene forever (by design).
    void satisfyTeach() {
      var guard = 0;
      while (world.teaching && guard++ < 50) {
        world.keys.mask = world.teachKeys!.last;
        world.stepFrame();
        world.keys.reset();
      }
    }

    // Structural (translation-agnostic): play the cutscene, choosing option
    // [pick] at the tutorial prompt. Returns every dialogue seen (cues too —
    // the pump records them; they are never tap-stopped).
    List<Dialogue> playThrough(int pick) {
      _now = 0;
      seenAll.clear();
      _lastSeen = null;
      runToDialogue();
      var guard = 0;
      while ((world.dialogue != null || world.teaching) && guard++ < 500) {
        if (world.teaching) {
          satisfyTeach();
          runToDialogue();
          continue;
        }
        if (world.dialogue!.options != null) {
          world.chooseSelect(pick);
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      return List.of(seenAll);
    }

    // NB: many addNpc calls sit behind event-flag branches (`if (RA == 0) goto`),
    // so a fresh run spawns only some ids — assert the invariants, not an id.
    test('map_addNpc spawns NPCs on the engine anchor with real sprite paths',
        () {
      _now = 0;
      runToDialogue();
      expect(world.npcs, isNotEmpty);
      for (final n in world.npcs) {
        expect(n.spritePath, endsWith('.sprite'));
        expect(n.pngPath, endsWith('.png'));
        expect(File('$_root/heroes-of-warcraft-dota${n.spritePath}').existsSync(),
            isTrue,
            reason: '${n.spritePath} must exist in the jar');
        expect(n.x % 16, 8, reason: 'R = tileX*16 + 8');
        expect(n.y % 16, 0, reason: 'S = (tileY+1)*16');
        expect(n.dir, inInclusiveRange(0, 3));
      }
    });

    test('M6-A: the fight cartoons drive actors into cartoon/action + overlays',
        () {
      // The prologue ambush (ip 419-595): setPlayerCartoon/Action, setNpcCartoon
      // on the soldiers + goblins, and addNpcSprite (the djgw weapon overlay).
      // On a fresh world (event label 0 == 0) the whole fight branch runs.
      _now = 0;
      var playerActed = false, npcCartooned = false, overlayAttached = false;
      String? overlaySeen;
      runToDialogue();
      var guard = 0;
      while ((world.dialogue != null || world.teaching) && guard++ < 500) {
        if (world.player.animMode != AnimMode.follow) playerActed = true;
        for (final n in world.npcs) {
          if (n.animMode == AnimMode.cartoon) npcCartooned = true;
          if (n.overlaySprite != null) overlaySeen = n.overlaySprite;
        }
        overlayAttached = overlayAttached || overlaySeen != null;
        if (world.teaching) {
          satisfyTeach();
          runToDialogue();
          continue;
        }
        if (world.dialogue!.options != null) {
          world.chooseSelect(1); // 否 — skip the tutorial; the fight is already past
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      expect(playerActed, isTrue,
          reason: 'setPlayerCartoon/Action drove the hero (sword swing)');
      expect(npcCartooned, isTrue,
          reason: 'setNpcCartoon drove the soldiers/goblins (attack poses)');
      expect(overlayAttached, isTrue,
          reason: 'addNpcSprite attached the djgw weapon overlay');
      expect(overlaySeen, contains('djgw'),
          reason: 'the overlay is the goblin weapon sprite');
    });

    test('M6-B: beginBecome transforms the hero, then playerChange(0) reverts',
        () {
      _now = 0;
      var everBecame = false;
      runToDialogue();
      var guard = 0;
      while ((world.dialogue != null || world.teaching) && guard++ < 500) {
        if (world.heroBecome) everBecame = true;
        if (world.teaching) {
          satisfyTeach();
          runToDialogue();
          continue;
        }
        if (world.dialogue!.options != null) {
          world.chooseSelect(1);
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      expect(everBecame, isTrue,
          reason: 'beginBecome flips the hero into the Erix skin');
      expect(world.heroBecome, isFalse,
          reason: 'playerChange(0) reverts to Alex by the end');
      expect(world.becomeArmed, isFalse, reason: 'the ramp cleaned up');
    });

    test('M6-C: the death intro plays — both skills cast, effects spawn', () {
      // The visuals the "интро смерти" complaint was about: playSkill(13) —
      // Erix's doomsday killing the goblin ring (gated on his cast anim),
      // npcPlaySkill(22,17) — Dracula's lightning storm, and the addNpcEffect
      // /skill12 bursts (goblin hits 3-6, the drain (0,10)). These start AND
      // finish between dialogues, so they are sampled per-frame via [onFrame].
      _now = 0;
      var sawDoom = false, sawStorm = false, sawEffect = false;
      var sawDoomCopies = false, sawStormBolts = 0;
      onFrame = () {
        for (final s in world.skills) {
          if (s.def.id == 13) {
            sawDoom = true;
            if (s.copies.any((c) => c != null && c.visible)) {
              sawDoomCopies = true;
            }
          }
          if (s.def.id == 17) {
            sawStorm = true;
            var vis = 0;
            for (final c in s.copies) {
              if (c != null && c.visible) vis++;
            }
            if (vis > sawStormBolts) sawStormBolts = vis;
          }
        }
        if (world.fxEffects[0].isNotEmpty) sawEffect = true;
      };
      runToDialogue();
      var guard = 0;
      while ((world.dialogue != null || world.teaching) && guard++ < 500) {
        if (world.teaching) {
          satisfyTeach();
          runToDialogue();
          continue;
        }
        if (world.dialogue!.options != null) {
          world.chooseSelect(1);
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      onFrame = null;
      expect(sawDoom, isTrue,
          reason: 'playSkill(13) released through the cast-anim gate');
      expect(sawDoomCopies, isTrue, reason: 'the /skill7 ring became visible');
      expect(sawStorm, isTrue, reason: "npcPlaySkill(22,17) — Dracula's storm");
      expect(sawStormBolts, greaterThanOrEqualTo(2),
          reason: 'the staggered /skill8 bolts overlapped on screen');
      expect(sawEffect, isTrue,
          reason: 'addNpcEffect spawned /skill12 layer-0 bursts');
      expect(world.skills, isEmpty, reason: 'every skill ran to completion');
      expect(world.fxEffects[0], isEmpty, reason: 'every effect expired');
      expect(world.anySkillActive, isFalse,
          reason: 'no armed player cast left behind');
    });

    test('the ambush tableau: goblin 19 parks ABOVE the hero, no overlap', () {
      // op 257 walks the player U4 (6 px/frame — x.java's default; f.p()
      // never overrides it) while goblin 19 routes D4 head-on; the ring only
      // forms if the player lands first and collision parks the goblin one
      // box short. A slower player (the aj.a(int)=4 ENEMY speed, wrongly
      // applied once) let the goblin park inside him — this test pins it.
      // Sample at the TAUNT — the first tappable dialogue once goblin 19
      // exists with both walks landed. There is NO npc-vs-player collision
      // for plain routed NPCs (al.m:Z is the saunter gate, default false):
      // the ring is adjacent purely because the script's targets are — the
      // player's U4 ends at (7,12), n19's D4 at (7,11), one clean tile apart.
      _now = 0;
      var checked = false;
      runToDialogue();
      var guard = 0;
      while ((world.dialogue != null || world.teaching) && guard++ < 500) {
        final g = world.npcById(19);
        if (!checked &&
            g != null &&
            !g.walking &&
            !world.player.walking &&
            world.dialogue != null) {
          checked = true;
          expect(g.y, lessThan(world.player.y),
              reason: 'goblin 19 stands ABOVE the hero (smaller feet-y)');
          expect(g.collidesWith(world.player), isFalse,
              reason: 'the scripted targets leave one clean tile between them');
        }
        if (world.teaching) {
          satisfyTeach();
          runToDialogue();
          continue;
        }
        if (world.dialogue!.options != null) {
          world.chooseSelect(1);
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      expect(checked, isTrue, reason: 'the tableau was actually sampled');
    });

    test('a blocking route gates the script: no walking → no progress', () {
      _now = 0;
      runToDialogue();
      // Play until the script parks on a walk (map_setNpcRoute with block=1).
      var guard = 0;
      while (world.dialogue != null && !world.anyWalking && guard++ < 100) {
        world.advanceDialogue();
        runToDialogue();
      }
      expect(world.anyWalking, isTrue,
          reason: 'the cinematic really does walk actors');

      // VM-only ticks can never clear it — only al.f() landing the walk does.
      final stuck = world.dialogue;
      for (var i = 0; i < 300; i++) {
        engine.tick(_now);
        _now += 80;
      }
      expect(world.dialogue, stuck, reason: 'no progress without route steps');
      expect(world.anyWalking, isTrue);
    });

    test('map_setTeachKey gates the script until EVERY taught key is pressed',
        () {
      // The tutorial branch: 1026: map_setTeachKey("2","4","6","8", 4, 1).
      _now = 0;
      runToDialogue();
      var guard = 0;
      while (world.dialogue != null && !world.teaching && guard++ < 200) {
        if (world.dialogue!.options != null) {
          world.chooseSelect(0); // 是 — take the tutorial
        } else {
          world.advanceDialogue();
        }
        runToDialogue();
      }
      expect(world.teaching, isTrue, reason: 'the cinematic reaches the teach');
      expect(world.teachAll, isTrue, reason: 'all 3 real calls pass requireAll=1');
      expect(world.control, isTrue,
          reason: 'setTeachKey ENABLES control — the player must be able to press');
      final taught = List<int>.from(world.teachKeys!);
      expect(taught.length, greaterThan(0));

      // Pressing nothing never releases it, however long the world runs.
      for (var i = 0; i < 200; i++) {
        engine.tick(_now);
        world.stepFrame();
        _now += 80;
      }
      expect(world.teaching, isTrue, reason: 'no keys → still gated');

      // Press them one at a time: each ticks off, and only the LAST resumes.
      for (var i = 0; i < taught.length; i++) {
        expect(world.teaching, isTrue, reason: 'key $i of ${taught.length}');
        world.keys.mask = taught[i]; // hold exactly this key
        world.stepFrame();
        world.keys.reset();
      }
      expect(world.teaching, isFalse, reason: 'every taught key pressed → resume');
    });

    test('first line blocks the VM on a tap-to-continue say', () {
      _now = 0;
      runToDialogue();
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
      expect(engine.idle, isTrue,
          reason: 'the tutorial branch also returns cleanly');
      expect(world.teaching, isFalse, reason: 'no teach left pending');
      init(); // reset the VM + world for a second run
      final without = playThrough(1).length; // 否 → skip
      expect(withTut, greaterThan(without),
          reason: 'the teach-keys branch adds lines');
    });
  });
}

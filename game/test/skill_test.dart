import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/effects.dart';
import 'package:toxic_rpg/game/skill_effect.dart';
import 'package:toxic_rpg/game/world.dart';

// M6-C: the ao skill player + f effect entities, against the REAL skill.db and
// skill sprites. Trig/isqrt expectations come from the JDK oracle (TrigRef —
// t.java:35-71 transcribed verbatim and executed on JDK 25).
const _root = '..';

SpriteSheet? _sheet(String base) {
  final f = File('$_root/heroes-of-warcraft-dota$base.sprite');
  if (!f.existsSync()) return null;
  return SpriteSheet.parse(f.readAsBytesSync());
}

DbTable _skillDb() => DbTable.parse(
    File('$_root/heroes-of-warcraft-dota/gamedb/skill.db').readAsBytesSync());

void main() {
  group('t.java fixed-point trig (the JDK oracle vectors)', () {
    test('tSin/tCos match the oracle across the sweep', () {
      // "sweep x:sin,cos" printed by scratchpad TrigRef.java on JDK 25.
      const sweep = {
        -1000: (0, 1000), -923: (462, 881), -846: (820, 564),
        -769: (991, 118), -692: (930, -354), -615: (658, -747),
        -538: (234, -968), -461: (-240, -967), -384: (-662, -742),
        -307: (-933, -348), -230: (-990, 124), -153: (-816, 569),
        -76: (-457, 884), 1: (5, 1000), 78: (467, 878), 155: (823, 558),
        232: (992, 112), 309: (928, -360), 386: (653, -750),
        463: (229, -970), 540: (-247, -966), 617: (-667, -737),
        694: (-934, -342), 771: (-989, 130), 848: (-812, 574),
        925: (-451, 887), 1002: (11, 999), 1079: (473, 875),
        1156: (826, 553), 1233: (993, 105), 1310: (925, -365),
        1387: (648, -754), 1464: (223, -971), 1541: (-252, -964),
        1618: (-672, -734), 1695: (-937, -336), 1772: (-988, 136),
        1849: (-809, 579), 1926: (-445, 889),
      };
      sweep.forEach((x, sc) {
        expect(tSin(x), sc.$1, reason: 'tSin($x)');
        expect(tCos(x), sc.$2, reason: 'tCos($x)');
      });
      expect(tSin(250), 1000, reason: 'sin(quarter turn) normalises to 1000');
    });

    test('tIsqrt matches t.c (Newton integer sqrt)', () {
      const v = {0: 0, 1: 1, 2: 1, 3: 1, 4: 2, 8: 2, 9: 3, 10: 3, 15: 3,
        16: 4, 24: 4, 25: 5, 80: 8, 81: 9, 99: 9, 100: 10};
      v.forEach((n, r) => expect(tIsqrt(n), r, reason: 'isqrt($n)'));
    });
  });

  group('skill.db → SkillDef (ao.a(int) + the param parse)', () {
    final db = _skillDb();

    test('row 13 "Doomsday": type 12, /skill7, the full param set', () {
      final d = SkillDef.load(db, 13)!;
      expect(d.type, 12, reason: 'col8 效果类型 — NOT the skill id');
      expect(d.spx, 6);
      expect(skillSpritePath(d.spx), '/skill7');
      expect(d.anims, [0, 1, 1, 1, 1, 2], reason: '"0,1*4,2" N*M expansion');
      expect(d.num, 5);
      expect(d.s, 20);
      expect(d.r, 80);
      expect(d.time, 20);
      expect(d.tre, 1);
      expect(d.effspx, 6);
      expect(d.effact, 3);
      expect(d.worldSorted, isFalse, reason: 't=0');
    });

    test('row 17 "Lightning Storm": type 28, /skill8, 9 bolts, defaults', () {
      final d = SkillDef.load(db, 17)!;
      expect(d.type, 28);
      expect(skillSpritePath(d.spx), '/skill8');
      expect(d.anims, [13, 12]);
      expect(d.num, 9);
      expect(d.time, 0);
      expect(d.tre, 0);
      expect(d.effspx, -1, reason: 'no end-burst');
      expect(d.worldSorted, isTrue, reason: 't defaults to 1');
    });
  });

  group('SkillPlayer (ao) against the real sprites', () {
    SkillPlayer make(int id, Actor caster, {Camera? cam, ScreenEffects? fx}) {
      final def = SkillDef.load(_skillDb(), id, facing: caster.dir)!;
      return SkillPlayer(def, caster,
          camera: cam ?? Camera(),
          fx: fx ?? ScreenEffects(),
          rng: JavaRandom(12345),
          sheets: _sheet)
        ..init();
    }

    test('type 12 ring: oracle positions, delays i*3, hold, shrink, burst', () {
      final caster = Actor(0, 100, 200);
      final fx = ScreenEffects();
      final sp = make(13, caster, fx: fx);

      // Ring positions: angle[i] = i*72-180; offset = (sin,cos)·80/1000 from
      // the oracle: (-500:0,-1000) (-300:-948,-307) (-100:-585,805)
      // (100:585,805) (300:948,-307). Copy 0 sits straight ABOVE the caster.
      final expected = [(100, 120), (25, 176), (54, 264), (146, 264), (175, 176)];
      for (var n = 0; n < 5; n++) {
        expect((sp.copies[n]!.x, sp.copies[n]!.y), expected[n], reason: 'copy $n');
        expect(sp.copies[n]!.delay, n * 3, reason: 'delay $n');
      }

      // The hold phase: at i == time (20) the horizontal shake arms (mode 2
      // amp 1, unbounded), the ring not yet moving.
      for (var t = 0; t < 20; t++) {
        sp.tick();
      }
      expect(sp.i, 20);
      expect(fx.tremorMode, 2, reason: 'f.a(2,1,0) fires exactly at i==time');
      expect(fx.tremorAmp, 1);
      expect(sp.copies[0]!.x, 100, reason: 'no orbit while i <= time');

      // Then the ring spirals: radius −3/frame, angle +20°/frame.
      sp.tick();
      expect(sp.r, 77);
      expect(sp.copies[0], isNotNull);

      // Run to completion: copy 0's removal hands off to the /skill7 anim-3
      // burst (+30 px Y, vertical shake amp 4), and the finish stops the shake.
      var sawBurst = false, sawVert4 = false;
      var guard = 0;
      while (sp.active && guard++ < 300) {
        sp.tick();
        if (sp.burstVisible) sawBurst = true;
        if (fx.tremorMode == 1 && fx.tremorAmp == 4) sawVert4 = true;
      }
      expect(sp.active, isFalse, reason: 'the doomsday finishes');
      expect(sawBurst, isTrue, reason: 'ao.b(0) showed the end-burst');
      expect(sawVert4, isTrue, reason: 'the burst handoff shook f.a(1,4,0)');
      expect(fx.tremorMode, 0, reason: 'f.a(0,2,0) stopped the shake');
      expect(sp.copies.every((c) => c == null), isTrue);
    });

    test('type 28 grid: 3×3 cells + jitter, delays i*4, shake pulses, ends',
        () {
      final caster = Actor(0, 120, 160);
      final fx = ScreenEffects();
      final cam = Camera()
        ..x = 32
        ..y = 48;
      final sp = make(17, caster, cam: cam, fx: fx);

      expect(sp.copies.length, 9);
      for (var n = 0; n < 9; n++) {
        final c = sp.copies[n]!;
        expect(c.delay, n * 4, reason: 'delay $n');
        // Cell centres ±cell/3 jitter, camera-offset: x ∈ col*80+40±26+cam.x.
        final col = n % 3, row = n ~/ 3;
        expect(c.x, inInclusiveRange(40 + col * 80 - 26 + 32, 40 + col * 80 + 26 + 32),
            reason: 'x of bolt $n');
        expect(c.y, inInclusiveRange(80 + row * 80 - 26 + 48, 80 + row * 80 + 26 + 48),
            reason: 'y of bolt $n');
      }

      var sawVert4 = false;
      var guard = 0;
      while (sp.active && guard++ < 300) {
        sp.tick();
        if (fx.tremorMode == 1 && fx.tremorAmp == 4) sawVert4 = true;
      }
      expect(sp.active, isFalse, reason: 'the storm finishes (~45 ticks)');
      expect(guard, lessThan(80), reason: 'bolt+impact per copy, delays i*4');
      expect(sawVert4, isTrue, reason: 'impact frames pulse f.a(1,4,0)');
      expect(fx.tremorMode, 0, reason: 'tre=0 stops the shake per completion');
      expect(sp.burst, isNull, reason: 'no effspx on row 17');
    });
  });

  group('effect entities (f.a(IILx;I)V + f.d())', () {
    test('spawn anchors mid-body and lives loops×cycle ticks', () {
      final w = GameWorld()..skillSheets = _sheet;
      final npc = Actor(21, 100, 200)..curFrameH = 40;
      w.spawnActorEffect(0, 12, npc, 3);
      expect(w.fxEffects[0], hasLength(1));
      final e = w.fxEffects[0].first;
      expect((e.x, e.y), (100, 180), reason: '(o, p − n()/2)');
      expect(e.ap.animIndex, 12, reason: 'the anim is the CONSTANT 12');

      // Anim 12 = 3 frames, type 0: first tick shows frame 0, each cycle ends
      // on the wrap tick — 3 loops die on tick 1 + 3×3 = 10, not before.
      for (var t = 0; t < 9; t++) {
        w.tickEffects();
      }
      expect(w.fxEffects[0], hasLength(1), reason: 'alive through tick 9');
      w.tickEffects();
      expect(w.fxEffects[0], isEmpty, reason: 'removed on the wrap of loop 3');
    });

    test('layer 1 offsets (+5, +10) and anim -1 spawns nothing', () {
      final w = GameWorld()..skillSheets = _sheet;
      final npc = Actor(6, 100, 200)..curFrameH = 40;
      w.spawnActorEffect(1, 3, npc, 1);
      expect((w.fxEffects[1].first.x, w.fxEffects[1].first.y), (105, 190));
      w.spawnActorEffect(0, -1, npc, 1);
      expect(w.fxEffects[0], isEmpty);
    });
  });
}

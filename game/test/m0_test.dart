import 'dart:typed_data';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/engine/timing.dart';
import 'package:toxic_rpg/state/flags.dart';
import 'package:toxic_rpg/state/save_codec.dart';

void main() {
  group('coords (tile=16, bottom-center anchor)', () {
    test('sprite anchor matches f.java (x*16+8, (y+1)*16)', () {
      expect(spriteAnchorX(4), 4 * 16 + 8);
      expect(spriteAnchorY(27), (27 + 1) * 16);
      expect(kViewW, 240);
      expect(kViewH, 320);
    });
  });

  group('camera', () {
    test('setCamera stores tile bounds as pixels', () {
      final c = Camera()..setBoundsTiles(0, 0, 100, 100);
      expect([c.minX, c.minY, c.maxX, c.maxY], [0, 0, 1600, 1600]);
    });

    test('centerOn clamps to bounds', () {
      final c = Camera()..setBoundsTiles(0, 0, 100, 100);
      c.centerOn(800, 800);
      expect(c.x, 800 - kViewW / 2);
      expect(c.y, 800 - kViewH / 2);
      // near the far edge it clamps to maxX-viewW
      c.centerOn(5000, 5000);
      expect(c.x, (1600 - kViewW).toDouble());
    });

    test('map smaller than the viewport pins at min', () {
      final c = Camera()..setBoundsTiles(0, 0, 10, 10); // 160px < 240 view
      c.centerOn(80, 80);
      expect(c.x, 0);
    });

    test('follow eases and eventually arrives (blocking pan)', () {
      final c = Camera()
        ..setBoundsTiles(0, 0, 100, 100)
        ..speed = 4;
      var arrived = false;
      for (var i = 0; i < 1000 && !arrived; i++) {
        arrived = c.follow(800, 800);
      }
      expect(arrived, isTrue);
      expect(c.x, 800 - kViewW / 2);
    });
  });

  group('fixed timestep', () {
    test('one exact step runs one tick', () {
      var ticks = 0;
      final s = FixedStepper();
      expect(s.advance(kLogicalTickSeconds, () => ticks++), 1);
      expect(ticks, 1);
    });

    test('clamps a huge dt and caps steps (no spiral of death)', () {
      var ticks = 0;
      final s = FixedStepper(maxStepsPerFrame: 5);
      final ran = s.advance(10.0, () => ticks++); // 10s would be 250 ticks
      expect(ran, lessThanOrEqualTo(5));
      expect(ticks, ran);
      expect(s.pending, lessThan(kLogicalTickSeconds)); // backlog dropped
    });

    test('accumulates fractional dt across calls', () {
      var ticks = 0;
      final s = FixedStepper();
      s.advance(0.03, () => ticks++); // <1 step
      expect(ticks, 0);
      s.advance(0.03, () => ticks++); // 0.06 total → 1 step
      expect(ticks, 1);
    });
  });

  group('flags', () {
    test('label transient, saveLabel persistent across resetRun', () {
      final f = Flags();
      f.setLabel(5, 3);
      f.setSaveLabel(2, 9);
      expect(f.getLabel(5), 3);
      f.resetRun();
      expect(f.getLabel(5), 0, reason: 'Label cleared on new run');
      expect(f.getSaveLabel(2), 9, reason: 'SaveLabel survives');
    });
  });

  group('save codec (big-endian, versioned)', () {
    test('primitive round-trip', () {
      final w = SaveWriter()
        ..u8(200)
        ..u16(50000)
        ..i32(-123456)
        ..boolean(true)
        ..utf('等级5/n王城');
      final r = SaveReader(w.takeBytes());
      expect(r.u8(), 200);
      expect(r.u16(), 50000);
      expect(r.i32(), -123456);
      expect(r.boolean(), isTrue);
      expect(r.utf(), '等级5/n王城');
    });

    test('SaveLabel milestones round-trip with version', () {
      final f = Flags();
      f.setSaveLabel(0, 7);
      f.setSaveLabel(49, -1);
      final bytes = writeSaveLabels(f);

      final restored = Flags();
      readSaveLabels(bytes, restored);
      expect(restored.getSaveLabel(0), 7);
      expect(restored.getSaveLabel(49), -1);
    });

    test('rejects an unknown version', () {
      final bad = (SaveWriter()..i32(999)).takeBytes();
      expect(() => readSaveLabels(bad, Flags()), throwsStateError);
    });
  });
}

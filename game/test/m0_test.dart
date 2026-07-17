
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

    test('f.o(): snapToPlayer centres instantly, in actor mode', () {
      final c = Camera()
        ..mapPxW = 1600
        ..mapPxH = 1600
        ..setBoundsTiles(0, 0, 100, 100);
      c.snapToPlayer(_Target(800, 800));
      expect([c.x, c.y], [800 - kViewW ~/ 2, 800 - kViewH ~/ 2]);
      expect(c.mode, CamMode.actor);
    });

    test('a map smaller than the viewport pins the origin at 0 (s.a clamp)', () {
      final c = Camera()
        ..mapPxW = 160 // 160px < the 240 view
        ..mapPxH = 160
        ..setBoundsTiles(0, 0, 10, 10);
      c.snapToPlayer(_Target(80, 80));
      expect([c.x, c.y], [0, 0]);
    });

    test('the integrator arrives EXACTLY — the blocking-pan contract', () {
      final c = Camera()
        ..mapPxW = 1600
        ..mapPxH = 1600
        ..setBoundsTiles(0, 0, 100, 100)
        ..target = _Target(800, 800);
      for (var i = 0; i < 1000; i++) {
        c.step();
      }
      // `f.e` resumes a blocked script on `cam == target` — an inexact landing
      // would hang map_setMapView forever.
      expect([c.x, c.y], [800 - kViewW ~/ 2, 800 - kViewH ~/ 2]);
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

/// A bare CameraTarget (the camera follows an `x`; no actor layer needed here).
class _Target implements CameraTarget {
  @override
  final double x;
  @override
  final double y;
  const _Target(this.x, this.y);
}

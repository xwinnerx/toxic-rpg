import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/game/become_fx.dart';

// The f.j(Graphics) become screen — the cosine table (j.c()/j.b(int,int)),
// the V-shaped wave parameter and the sheet-swap midpoint, all pure int math
// transcribed from j.java:668-731 / f.java:6115-6136. The table is diffed
// in full against the JDK oracle (reverse/tools/CosRef.java → cos_ref.txt),
// per the repo rule that anything numeric gets a Java reference.
void main() {
  test('cos100 matches the JDK oracle for every observable input', () {
    final lines = File('../reverse/converted/cos_ref.txt').readAsLinesSync();
    expect(lines.length, 363, reason: 'd = -1..361 inclusive');
    for (final line in lines) {
      final i = line.indexOf(':');
      final d = int.parse(line.substring(0, i));
      final v = int.parse(line.substring(i + 1));
      expect(cos100(d), v, reason: 'j.c($d)');
    }
  });

  test('cos100: anchors, int-lerp between them, out-of-range → 0', () {
    // The 16 anchors of j.c().
    const anchors = {0: 100, 22: 92, 45: 70, 68: 37, 90: 0, 112: -37,
      135: -70, 158: -92, 180: -100, 202: -92, 225: -70, 248: -37, 270: 0,
      292: 37, 315: 70, 338: 92};
    anchors.forEach((d, v) => expect(cos100(d), v, reason: 'anchor $d'));
    // j.b(0,22): e[11] = 100 + (92-100)*11/22 = 96 (Java int division).
    expect(cos100(11), 96);
    // j.b(68,90): e[80] = 37 + (0-37)*12/22 = 37 - 20 = 17.
    expect(cos100(80), 17);
    // j.b(158,180): e[170] = -92 + (-100+92)*12/22 = -92 - 4 = -96.
    expect(cos100(170), -96);
    // j.c() returns 0 outside [0,360) — including 360 itself (e[360] is
    // written by <clinit> but unreachable through the accessor).
    expect(cos100(360), 0);
    expect(cos100(-1), 0);
  });

  test('the V wave parameter and the sheet-swap midpoint', () {
    expect(becomeN9(0), 2000, reason: 'armed but not ramping → amplitude 0');
    expect(becomeN9(1000), 1000);
    expect(becomeN9(2000), 0, reason: 'midpoint → max shred (±100 px)');
    expect(becomeN9(3000), 1000);
    expect(becomeN9(4000), 2000, reason: 'ramp topped out → intact again');
    expect(becomeN9(4400), 2000, reason: 'n2 clamps at min(4000, S)');
    expect(becomeShowsNewSkin(1999), isFalse, reason: 'old sheet below s2/2');
    expect(becomeShowsNewSkin(2000), isTrue, reason: 'Erix sheet from s2/2');
  });

  test('row offsets: amplitude (2000−n9)/20 px, phase n9·360/1000 + 10°/row',
      () {
    int dx(int timer, int row) {
      final n9 = becomeN9(timer);
      return (2000 - n9) * cos100((n9 * 360 ~/ 1000 + row * 10) % 360) ~/ 2000;
    }

    // S=0: n9=2000 → every row lands unshifted (the intact silhouette that
    // sits on black through the dark dialogues before beginBecome).
    for (var r = 0; r < 22; r++) {
      expect(dx(0, r), 0, reason: 'row $r at S=0');
    }
    // S=2000: n9=0 → phase = row·10°, amplitude 100 px: the full sine curl.
    expect(dx(2000, 0), 100, reason: 'cos 0° = 100');
    expect(dx(2000, 9), 0, reason: 'cos 90° = 0');
    expect(dx(2000, 18), -100, reason: 'cos 180° = -100');
    // S=1500: n9=500 → amplitude 75 px, phase 180° + row·10°.
    expect(dx(1500, 0), -75, reason: '1500·cos(180°)/2000');
    expect(dx(1500, 9), 0, reason: 'phase 270°');
  });
}

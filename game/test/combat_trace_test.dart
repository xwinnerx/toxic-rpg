import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/game/combat.dart';

// M5 step 7: the damage formula (f.a(x,aj)), trace-parity vs a seeded JDK.
//
// reverse/tools/CombatOracle.java drives the SAME formula on java.util.Random
// and prints one CSV line per hit: seed,hit,draws,dodged,crit,staggered,damage,
// victimHp. This runs the Dart resolveHit from the same seed + stats and diffs
// line-for-line. The DRAW COUNT is as load-bearing as the values: the dodge
// roll short-circuits, so an eager second roll would desync every hit.
//
// Regenerate the reference:
//   java reverse/tools/CombatOracle.java > reverse/converted/combat_ref.txt
const _ref = '../reverse/converted/combat_ref.txt';

// The three scenarios, mirroring CombatOracle.main exactly.
class _Scn {
  final int seed;
  final Combatant Function() attacker;
  final Combatant Function() victim;
  final bool isPlayer;
  final int hits;
  const _Scn(this.seed, this.attacker, this.victim, this.isPlayer, this.hits);
}

final _scenarios = <_Scn>[
  _Scn(
      12345,
      () => Combatant(attack: 5, defence: 0, hitRate: 100, crit: 20, hp: 100),
      () => Combatant(attack: 11, defence: 4, dodge: 1, aiSub: 1, hp: 80),
      true,
      40),
  _Scn(
      999,
      () => Combatant(attack: 5, defence: 0, hitRate: 100, crit: 30, hp: 100),
      () => Combatant(attack: 20, defence: 6, dodge: 0, aiSub: 4, hp: 100),
      true,
      40),
  _Scn(
      7,
      () => Combatant(attack: 11, defence: 4, crit: 50, hp: 100),
      () => Combatant(attack: 5, defence: 0, aiSub: 1, hp: 45),
      false,
      20),
];

void main() {
  test('the JDK reference vector exists', () {
    expect(File(_ref).existsSync(), isTrue,
        reason: 'run: java reverse/tools/CombatOracle.java > $_ref');
  });

  test('resolveHit matches the seeded Java oracle line-for-line', () {
    final lines = File(_ref).readAsLinesSync().where((l) => l.trim().isNotEmpty);
    final bySeed = <int, List<List<String>>>{};
    for (final l in lines) {
      final p = l.split(',');
      bySeed.putIfAbsent(int.parse(p[0]), () => []).add(p);
    }

    for (final scn in _scenarios) {
      final rng = JavaRandom(scn.seed);
      final attacker = scn.attacker();
      final victim = scn.victim(); // HP accumulates across hits, as in the oracle
      final want = bySeed[scn.seed]!;
      expect(want.length, scn.hits, reason: 'seed ${scn.seed} row count');

      for (var i = 0; i < scn.hits; i++) {
        rng.draws = 0;
        final r = resolveHit(attacker, victim, rng,
            attackerIsPlayer: scn.isPlayer);
        victim.knockedDown = false; // each line is an independent swing (oracle)

        final row = want[i];
        // seed,hit,draws,dodged,crit,staggered,damage,victimHp
        expect(rng.draws, int.parse(row[2]),
            reason: 'seed ${scn.seed} hit $i: DRAW COUNT');
        expect(r.dodged ? 1 : 0, int.parse(row[3]),
            reason: 'seed ${scn.seed} hit $i: dodged');
        expect(r.crit ? 1 : 0, int.parse(row[4]),
            reason: 'seed ${scn.seed} hit $i: crit');
        expect(r.staggered ? 1 : 0, int.parse(row[5]),
            reason: 'seed ${scn.seed} hit $i: staggered');
        expect(r.damage, int.parse(row[6]),
            reason: 'seed ${scn.seed} hit $i: damage');
        expect(r.victimHp, int.parse(row[7]),
            reason: 'seed ${scn.seed} hit $i: victim HP');
      }
    }
  });

  test('the documented per-type draw counts hold (dodge short-circuit)', () {
    // type 1 (dodge 1, aiSub 1): 2 draws (dodge1 rarely hits, no stagger, crit).
    final r1 = JavaRandom(1);
    var draws1 = <int>{};
    for (var i = 0; i < 200; i++) {
      r1.draws = 0;
      final v = Combatant(attack: 11, defence: 4, dodge: 1, aiSub: 1, hp: 80);
      resolveHit(Combatant(attack: 5, defence: 0, hitRate: 100, hp: 100), v, r1,
          attackerIsPlayer: true);
      draws1.add(r1.draws);
    }
    expect(draws1.every((d) => d == 2 || d == 3), isTrue,
        reason: 'type 1 is 2 or 3 draws, never more');

    // type 85 (dodge 0, aiSub 4): ALWAYS 3 (never draw2, stagger always, crit).
    final r2 = JavaRandom(2);
    for (var i = 0; i < 200; i++) {
      r2.draws = 0;
      final v = Combatant(attack: 20, defence: 6, dodge: 0, aiSub: 4, hp: 100);
      resolveHit(Combatant(attack: 5, defence: 0, hitRate: 100, hp: 100), v, r2,
          attackerIsPlayer: true);
      v.knockedDown = false;
      expect(r2.draws, 3, reason: 'type 85 is always exactly 3 draws');
    }
  });

  test('O1 is real: unarmed player deals 1/hit into 80 HP; goblin deals 11', () {
    final rng = JavaRandom(42);
    // Player (atk 5) vs goblin (def 4): 1 damage.
    final goblin = Combatant(attack: 11, defence: 4, dodge: 1, aiSub: 1, hp: 80);
    final r = resolveHit(
        Combatant(attack: 5, defence: 0, hitRate: 100, hp: 100), goblin, rng,
        attackerIsPlayer: true);
    expect(r.damage, -1, reason: 'max(1, 5-4) — the O1 problem, from the data');

    // Goblin (atk 11) vs player (def 0): 11 damage.
    final player = Combatant(attack: 5, defence: 0, hp: 45);
    final r2 = resolveHit(goblin, player, rng, attackerIsPlayer: false);
    expect(r2.damage, -11);
  });
}

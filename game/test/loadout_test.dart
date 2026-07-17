import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/game/combat.dart';

// M5 step 13 (O1 fix): the prologue starting loadout — the Sergeant Major's
// novice sword + leather armour — applied from the REAL DB stats. This is the
// hardcode chosen over the full r/wearEquip system; the numbers must be the
// data's, not invented.
const _root = '..';

DbTable _db(String n) => DbTable.parse(
    File('$_root/heroes-of-warcraft-dota/gamedb/$n.db').readAsBytesSync());

void main() {
  test('the DB rows are the sergeant\'s gifts, with the expected stats', () {
    final w = _db('weapon');
    final sword = w.lookupId(1)!;
    expect(sword[1], contains('剑'), reason: '新手剑 — the novice sword');
    expect(w.intAt(sword, 8), 5, reason: 'weapon col8 初始攻击力 = +5 attack');
    expect(w.intAt(sword, 19), 15, reason: 'weapon col19 暴击率 = +15 crit');

    final r = _db('recovery');
    final armour = r.lookupId(26)!;
    expect(armour[1], contains('甲'), reason: '皮甲 — leather armour');
    expect(r.intAt(armour, 8), 8, reason: 'recovery col8 防御力 = +8 defence');
    expect(r.intAt(armour, 7), 15, reason: 'recovery col7 闪避 = +15 dodge');
  });

  test('applyStartingLoadout turns base 5/0 into 10 atk / 8 def / 15 crit/dodge',
      () {
    final player = Combatant(attack: 5, defence: 0, hitRate: 100, hp: 45);
    applyStartingLoadout(player, _db('weapon'), _db('recovery'));
    expect(player.attack, 10, reason: 'base 5 + novice sword 5');
    expect(player.defence, 8, reason: 'base 0 + leather armour 8');
    expect(player.crit, 15);
    expect(player.dodge, 15);
  });

  test('the equipped player deals a playable 6/hit into the goblin (not 1)', () {
    final player = Combatant(attack: 5, defence: 0, hitRate: 100, hp: 45);
    applyStartingLoadout(player, _db('weapon'), _db('recovery'));
    final goblin = Combatant(attack: 11, defence: 4, dodge: 1, aiSub: 1, hp: 80);

    // Find a non-crit hit to check the base number (crit doubles it).
    final rng = JavaRandom(1);
    var baseDmg = 0;
    for (var i = 0; i < 50 && baseDmg == 0; i++) {
      final before = goblin.hp;
      final r = resolveHit(player, goblin, rng, attackerIsPlayer: true);
      if (!r.dodged && !r.crit && !r.staggered && r.damage != 0) {
        baseDmg = before - goblin.hp;
      }
    }
    expect(baseDmg, 6, reason: 'attack 10 - defence 4 = 6 (O1 was 1)');

    // And the goblin now only chips the armoured player for 3.
    final player2 = Combatant(attack: 5, defence: 0, hitRate: 100, hp: 45);
    applyStartingLoadout(player2, _db('weapon'), _db('recovery'));
    final r2 = resolveHit(goblin, player2, JavaRandom(9), attackerIsPlayer: false);
    expect(r2.damage, -3, reason: 'goblin 11 - player defence 8 = 3');
  });
}

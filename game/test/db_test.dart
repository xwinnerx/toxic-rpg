import 'dart:io';
import 'dart:typed_data';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/db.dart';

// M5 step 2: the balance-table reader (u.java). Column indices come from the
// engine itself — aj.a(int) (aj.java:106-140) reads the enemy row as:
//   row[0] key/id · row[3] HP (k=i) · row[4] atk (v) · row[5] def (z)
//   row[7] dodge per-mille (A) · row[8] crit per-mille (x)
// and the M5 spec puts the sprite/png paths at col21/col22.
const _root = '..';

DbTable _db(String name) =>
    DbTable.parse(File('$_root/heroes-of-warcraft-dota/gamedb/$name').readAsBytesSync());

void main() {
  test('every shipped table parses and consumes its whole file', () {
    final dir = Directory('$_root/heroes-of-warcraft-dota/gamedb');
    final files = dir.listSync().whereType<File>().toList();
    expect(files.length, 7);
    for (final f in files) {
      final t = DbTable.parse(f.readAsBytesSync()); // asserts totalLen == size
      expect(t.rowCount, greaterThan(0), reason: f.path);
      expect(t.columnCount, greaterThan(0), reason: f.path);
      for (final r in t.rows) {
        expect(r.length, t.columnCount);
      }
      expect(t.keyColumn, lessThan(t.columnCount));
    }
  });

  test('enemy.db: 88 rows x 32 cols, keyed by column 0', () {
    final t = _db('enemy.db');
    expect([t.rowCount, t.columnCount], [88, 32]);
    expect(t.keyColumn, 0);
    // The key column really is the id: looking a row up returns itself.
    final first = t.rows.first;
    expect(t.lookup(first[0]), same(first));
  });

  test('enemy type 1 is the First Blood goblin: 80 HP, atk 11, def 4, /dj.sprite',
      () {
    final t = _db('enemy.db');
    final row = t.lookupId(1);
    expect(row, isNotNull, reason: 'map_addEnemy(1, …) must resolve');
    expect(t.intAt(row!, 3), 80, reason: 'HP (aj.a: k = i = row[3])');
    expect(t.intAt(row, 4), 11, reason: 'attack (v = row[4])');
    expect(t.intAt(row, 5), 4, reason: 'defence (z = row[5])');
    expect(row[21], contains('dj'), reason: 'the body sprite path (col21)');
  });

  test('enemy type 85 is the sword-trial foe and differs from type 1', () {
    final t = _db('enemy.db');
    final one = t.lookupId(1)!;
    final trial = t.lookupId(85);
    expect(trial, isNotNull);
    expect(trial![0], '85');
    // Both are melee (the spec's col20 == 1), but their AI subtype differs —
    // that is what drives the extra stagger RNG draw for type 85.
    expect(t.intAt(trial, 20), t.intAt(one, 20), reason: 'both melee');
  });

  test('actor.db: the player row keyed "1", attack 5 (the O1 problem)', () {
    final t = _db('actor.db');
    expect(t.rowCount, 1, reason: 'a single player row');
    final row = t.lookupId(1);
    expect(row, isNotNull);
    // Base attack 5 vs the goblin's defence 4 => 1 damage per hit against 80 HP.
    // That is genuinely what the data says; the missing piece is the Sergeant
    // Major's map_wearEquip before the fight (spec O1) — do NOT "balance" it.
    expect(t.intAt(row!, 3), 5, reason: 'player base attack');
  });

  test('values are UNSIGNED and stringified, as u.a(int) hands them out', () {
    final t = _db('enemy.db');
    for (final r in t.rows) {
      for (var c = 0; c < t.columnCount; c++) {
        if (t.types[c] == 1 || t.types[c] == 2) {
          final v = int.tryParse(r[c]);
          if (v != null) {
            expect(v, greaterThanOrEqualTo(0),
                reason: 'col $c is type ${t.types[c]} — must read unsigned');
          }
        }
      }
    }
  });

  test('a corrupt magic is rejected rather than silently misread', () {
    final bytes = File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db')
        .readAsBytesSync();
    final bad = Uint8List.fromList(bytes);
    bad[0] = 0x58;
    expect(() => DbTable.parse(bad), throwsStateError);
  });
}


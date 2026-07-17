import 'dart:typed_data';

/// The balance-table reader, ported from **`u.java`** (`u.a(String)`).
/// `gamedb/*.db` holds every stat in the game (enemies, the player, weapons,
/// skills, missions). `t.java`'s `t.a(path)` / `t.a(u, key)` are thin wrappers
/// over this — which is why grepping for `.db` only ever hits their callers.
///
/// Traps this reproduces rather than tidies:
///  * **Endianness is per-file, from a flag byte** (`(flags & 0x80) >> 7`), NOT
///    a global convention. The magic is big-endian *regardless* of it.
///  * **The data is row-major on disk** (row outer, column inner) even though
///    `u` stores each column as its own array. Reading column-major yields
///    plausible-looking garbage.
///  * **Values are unsigned and stringified at the API boundary.** `u.a(int)`
///    returns a `String[]` built with `"" + (v & 0xFF)` / `& 0xFFFF`, so callers
///    like `aj.a(int)` parse them straight back. [row] keeps that contract; use
///    [intAt] when you want the number.
class DbTable {
  /// Column names, in file order (UTF-16, often Chinese).
  final List<String> columns;

  /// Column type tags: 1 = u8, 2 = u16, 3 = i32, 4 = string.
  final List<int> types;

  /// `keyColIndex` — the column whose stringified value keys [lookup].
  final int keyColumn;

  /// Every row, every column, already stringified exactly as `u.a(int)` does.
  final List<List<String>> rows;

  /// `key -> row index`, built from the key column (`u`'s Hashtable).
  final Map<String, int> _index;

  DbTable(this.columns, this.types, this.keyColumn, this.rows, this._index);

  int get rowCount => rows.length;
  int get columnCount => columns.length;

  /// `u.a(String)` — the row for a key, or null. Keys are stringified numbers
  /// for every shipped table (e.g. an enemy type id).
  List<String>? lookup(String key) {
    final i = _index[key];
    return i == null ? null : rows[i];
  }

  /// Convenience: the row for an int key (`aj.a(int)` does `"" + id`).
  List<String>? lookupId(int id) => lookup('$id');

  /// A column of [row] parsed back to an int (0 if it will not parse — the
  /// original's own callers are equally lax).
  int intAt(List<String> row, int col) => int.tryParse(row[col]) ?? 0;

  /// Index of the first column whose name equals [name], or -1.
  int columnIndex(String name) => columns.indexOf(name);

  static const int _magicDb = 0x4442; // 'DB'

  factory DbTable.parse(Uint8List bytes) {
    final b = ByteData.sublistView(bytes);
    var p = 0;

    int u8() => bytes[p++];
    // The header's magic is read with le=0 hardcoded in u.java — always BE.
    int u16be() {
      final v = b.getUint16(p, Endian.big);
      p += 2;
      return v;
    }

    final magic = u16be();
    if (magic != _magicDb) {
      throw StateError('not a DB table: magic 0x${magic.toRadixString(16)}');
    }
    final version = u8();
    if (version != 1) throw StateError('unsupported DB version $version');

    final flags = u8();
    final little = (flags & 0x80) >> 7 == 1; // u.java: n5
    final enc = flags & 0xF; // u.java: n6 — must be 1 (UTF-16)
    if (enc != 1) throw StateError('unsupported DB encoding $enc');
    final order = little ? Endian.little : Endian.big;

    int u16() {
      final v = b.getUint16(p, order);
      p += 2;
      return v;
    }

    int i32() {
      final v = b.getInt32(p, order);
      p += 4;
      return v;
    }

    String str() {
      // u.a(is, le, enc): a byteLen, then byteLen/2 endian-aware u16 chars.
      final byteLen = u16();
      final n = byteLen ~/ 2;
      final units = <int>[];
      for (var i = 0; i < n; i++) {
        units.add(u16());
      }
      return String.fromCharCodes(units);
    }

    final totalLen = i32();
    if (totalLen != bytes.length) {
      throw StateError('DB length $totalLen != file ${bytes.length}');
    }
    final keyColumn = u8();
    final colCount = u8();
    if (keyColumn < 0 || keyColumn >= colCount) {
      throw StateError('DB key column $keyColumn out of range ($colCount)');
    }
    final rowCount = u16();

    final types = <int>[];
    final columns = <String>[];
    for (var i = 0; i < colCount; i++) {
      final t = u8();
      if (t < 1 || t > 4) throw StateError('DB column $i: bad type $t');
      types.add(t);
      columns.add(str());
    }

    // ROW-major: row outer, column inner (u.java's i3/i4 loops).
    final rows = <List<String>>[];
    final index = <String, int>{};
    for (var r = 0; r < rowCount; r++) {
      final row = <String>[];
      for (var c = 0; c < colCount; c++) {
        switch (types[c]) {
          case 1:
            row.add('${u8()}'); // "" + (v & 0xFF)
            break;
          case 2:
            row.add('${u16()}'); // "" + (v & 0xFFFF)
            break;
          case 3:
            row.add('${i32()}');
            break;
          default:
            row.add(str());
        }
      }
      rows.add(row);
      index[row[keyColumn]] = r; // last duplicate wins, as the Hashtable does
    }

    return DbTable(columns, types, keyColumn, rows, index);
  }
}

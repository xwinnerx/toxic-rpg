import 'dart:typed_data';

import 'flags.dart';
import 'save_codec.dart';

/// A save-slot snapshot — the per-slot `record{n}` blob (aq.java / f.f).
///
/// This is a MINIMAL but faithfully-ordered subset of the original save struct
/// (leading fields of f.d/f.e: map, player transform, level/exp/money, the
/// Label[200] progression array). Player stats, inventory and world objects get
/// appended in later phases (F5); the leading `version` int makes that safe.
/// SaveLabel[50] is NOT here — it lives in the global meta tier (`rmsN`).
class GameState {
  String mapName;
  int playerX; // tile
  int playerY; // tile
  int playerDir;
  int level;
  int exp;
  int money;
  final Int16List label; // p.a[200] — per-run progression flags

  GameState({
    required this.mapName,
    required this.playerX,
    required this.playerY,
    this.playerDir = 0,
    this.level = 1,
    this.exp = 0,
    this.money = 0,
    Int16List? label,
  }) : label = label ?? Int16List(Flags.labelCount);

  /// Fresh game: `main_initGame` + start.s chapter 1 = wcww, player at tile (4,27).
  factory GameState.newGame() =>
      GameState(mapName: 'wcww', playerX: 4, playerY: 27, playerDir: 0, level: 1);

  /// Menu slot label (the remaster's Russian form of "等级{lvl}\n{map}").
  String get slotLabel => 'Ур. $level · $mapName';

  Uint8List toBytes() {
    final w = SaveWriter()
      ..i32(kSaveVersion)
      ..utf(mapName)
      ..u16(playerX)
      ..u16(playerY)
      ..u8(playerDir)
      ..u16(level)
      ..i32(exp)
      ..i32(money)
      ..int16List(label);
    return w.takeBytes();
  }

  static GameState fromBytes(Uint8List bytes) {
    final r = SaveReader(bytes);
    final v = r.i32();
    if (v != kSaveVersion) {
      throw StateError('unsupported save version $v');
    }
    final mapName = r.utf();
    final px = r.u16(), py = r.u16(), dir = r.u8();
    final level = r.u16(), exp = r.i32(), money = r.i32();
    final label = r.int16List();
    return GameState(
      mapName: mapName,
      playerX: px,
      playerY: py,
      playerDir: dir,
      level: level,
      exp: exp,
      money: money,
      label: label,
    );
  }
}

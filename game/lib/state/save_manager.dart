import 'dart:typed_data';

import 'flags.dart';
import 'game_state.dart';
import 'save_codec.dart';
import 'save_store.dart';

/// The 3-tier persistence from the bytecode (aq.java / f.java):
///  1. per-slot `record{n}` — the full [GameState] blob;
///  2. global `rmsN` (meta) — slot labels + gold + persistent SaveLabel[50],
///     loaded at boot so the menu can list slots before any is opened;
///  3. in-RAM `event` — same-session map-transition snapshot (survives map
///     changes, not app exit).
class SaveManager {
  /// Menu shows slots 0..2 (slot 2 doubles as the in-game auto-save target).
  static const int slotCount = 3;
  static const String metaKey = 'rmsN';
  static const String eventKey = 'event';
  static String slotKey(int slot) => 'record$slot';

  final SaveStore store;

  /// Persistent global milestones (`p.b`), carried in the meta tier.
  final Int16List saveLabel = Int16List(Flags.saveLabelCount);
  int gold = 0;

  final List<String?> _labels = List.filled(slotCount, null);
  Uint8List? _event; // in-RAM transition snapshot

  SaveManager(this.store) {
    loadMeta();
  }

  bool hasSlot(int slot) => store.contains(slotKey(slot));
  String? slotLabel(int slot) => _labels[slot];

  /// Persist [gs] into [slot] and refresh the meta tier (label, gold, SaveLabel).
  void save(int slot, GameState gs) {
    store.write(slotKey(slot), gs.toBytes());
    _labels[slot] = gs.slotLabel;
    gold = gs.money;
    _writeMeta();
  }

  GameState? load(int slot) {
    final bytes = store.read(slotKey(slot));
    return bytes == null ? null : GameState.fromBytes(bytes);
  }

  void deleteSlot(int slot) {
    store.delete(slotKey(slot));
    _labels[slot] = null;
    _writeMeta();
  }

  // ---- in-RAM transition tier (map changes within a session) ----
  void snapshotEvent(GameState gs) => _event = gs.toBytes();
  GameState? restoreEvent() =>
      _event == null ? null : GameState.fromBytes(_event!);

  // ---- meta tier (rmsN) ----
  void _writeMeta() {
    final w = SaveWriter()
      ..i32(kSaveVersion)
      ..int16List(saveLabel)
      ..i32(gold)
      ..u8(slotCount);
    for (var i = 0; i < slotCount; i++) {
      final present = _labels[i] != null;
      w.boolean(present);
      if (present) w.utf(_labels[i]!);
    }
    store.write(metaKey, w.takeBytes());
  }

  /// Load the meta tier at boot (f.r): restores slot labels + gold + SaveLabel.
  void loadMeta() {
    final bytes = store.read(metaKey);
    if (bytes == null) return;
    final r = SaveReader(bytes);
    if (r.i32() != kSaveVersion) return;
    final sl = r.int16List();
    for (var i = 0; i < sl.length && i < saveLabel.length; i++) {
      saveLabel[i] = sl[i];
    }
    gold = r.i32();
    final n = r.u8();
    for (var i = 0; i < n && i < slotCount; i++) {
      _labels[i] = r.boolean() ? r.utf() : null;
    }
  }
}

import 'dart:typed_data';

/// Progression flags (foundation contract #4) — the ONLY persisted script state.
///
/// The VM is never serialized; all branching flows through two flag arrays
/// (p.java): [label] `p.a short[200]` is per-run/transient, [saveLabel]
/// `p.b short[50]` is a persistent global (milestones; `setSaveLabel` flushes
/// the meta store `rmsN` in the original). Scripts self-guard re-fires by
/// reading/writing these (`event_getLabel`/`setLabel`, `getSaveLabel`/`setSaveLabel`).
class Flags {
  static const int labelCount = 200;
  static const int saveLabelCount = 50;

  final Int16List label = Int16List(labelCount);
  final Int16List saveLabel = Int16List(saveLabelCount);

  int getLabel(int i) => label[i];
  void setLabel(int i, int v) => label[i] = v;

  int getSaveLabel(int i) => saveLabel[i];

  /// Persistent milestone. In the port this must also flush the meta save tier
  /// (M2) — TODO: hook to SaveStore when persistence lands.
  void setSaveLabel(int i, int v) => saveLabel[i] = v;

  /// New run / new game clears the transient Label array (SaveLabel survives).
  void resetRun() => label.fillRange(0, labelCount, 0);
}

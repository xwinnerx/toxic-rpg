import 'dart:typed_data';

/// Key→bytes persistence backend (the original's RMS record stores map onto this).
/// M2 uses [InMemorySaveStore]; a real backend (file / shared_preferences /
/// localStorage) is a drop-in swap for cross-launch persistence.
abstract class SaveStore {
  Uint8List? read(String key);
  void write(String key, Uint8List bytes);
  void delete(String key);
  bool contains(String key);
}

/// Session-scoped store — enough to round-trip and to demonstrate the menu loop.
class InMemorySaveStore implements SaveStore {
  final Map<String, Uint8List> _m = {};
  @override
  Uint8List? read(String key) => _m[key];
  @override
  void write(String key, Uint8List bytes) => _m[key] = bytes;
  @override
  void delete(String key) => _m.remove(key);
  @override
  bool contains(String key) => _m.containsKey(key);
}

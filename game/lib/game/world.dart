import '../engine/camera.dart';
import '../script/vm.dart';
import '../state/flags.dart';
import 'tile_map.dart';

/// The player actor — tile position + facing. Pixel anchor is bottom-center
/// (matches f.java: `tileX*16+8`, `(tileY+1)*16`).
class Player {
  int tileX = 0;
  int tileY = 0;
  int dir = 0; // 0 down · 1 up · 2 left · 3 right (Tier-0 convention)

  double get px => spriteAnchorX(tileX).toDouble();
  double get py => spriteAnchorY(tileY).toDouble();
}

/// One line of cutscene dialogue (M4a). [speakerId] is the NPC id whose portrait
/// shows (0 = player/narrator); [cue] lines are timed subtitles (`main_toCue`)
/// that auto-advance, others advance on a tap (`main_say`); [options] non-null
/// makes it a choice prompt (`main_toSelectSay`).
class Dialogue {
  final String text;
  final int speakerId;
  final int faceDir;
  final bool cue;
  final int durationMs;
  final List<String>? options;
  const Dialogue(this.text,
      {this.speakerId = 0,
      this.faceDir = 0,
      this.cue = false,
      this.durationMs = 0,
      this.options});
}

/// The in-world game state (the beginning of the f/ad "game screen"), driven by
/// the map_* / main_* script commands. Now runs the map cutscene (M4a): the VM
/// blocks on `main_say`/`toCue`/`toSelectSay` and resumes on input.
class GameWorld {
  TileMap? map;
  int mapCols = 0;
  int mapRows = 0;

  final Player player = Player();
  final Camera camera = Camera();
  final Flags flags = Flags();

  bool control = false;
  List<String> lore = const [];
  String? mapName; // map_showMapName

  // Active cutscene dialogue + the suspended VM context waiting on it.
  Dialogue? dialogue;
  ScriptContext? _dlgCtx;
  int lastSelect = 0; // result of the last main_toSelectSay
  double _cueTimer = 0;
  bool get dialogueActive => dialogue != null;

  // Intents the VM sets that the async controller acts on.
  String? pendingMapPath; // map_loadMap
  String? mapScriptPath; // temp_loadMapScript — the map cutscene to run
  String? pendingScript; // temp_toScript

  /// Called by the controller once a [TileMap] has loaded for [pendingMapPath].
  void onMapLoaded(TileMap m) {
    map = m;
    mapCols = m.descriptor.cols;
    mapRows = m.descriptor.rows;
    camera.setBoundsTiles(0, 0, mapCols, mapRows);
    camera.centerOn(player.px, player.py);
  }

  /// Move by a tile step if control is enabled; clamps to the map and sets facing.
  void movePlayer(int dx, int dy) {
    if (!control) return;
    if (dx > 0) {
      player.dir = 3;
    } else if (dx < 0) {
      player.dir = 2;
    } else if (dy > 0) {
      player.dir = 0;
    } else if (dy < 0) {
      player.dir = 1;
    }
    final maxX = mapCols > 0 ? mapCols - 1 : 1 << 20;
    final maxY = mapRows > 0 ? mapRows - 1 : 1 << 20;
    player.tileX = (player.tileX + dx).clamp(0, maxX);
    player.tileY = (player.tileY + dy).clamp(0, maxY);
  }

  /// One camera step, easing toward the player (call each fixed tick).
  void updateCamera() {
    if (mapCols > 0) camera.setBoundsTiles(0, 0, mapCols, mapRows);
    camera.follow(player.px, player.py);
  }

  // ---- cutscene dialogue (M4a) ----

  /// Show [d] and suspend the VM context [c] (null for a non-blocking cue) until
  /// the player advances or the cue times out.
  void beginDialogue(Dialogue d, ScriptContext? c) {
    dialogue = d;
    _dlgCtx = c;
    _cueTimer = d.durationMs / 1000.0;
    c?.suspend();
  }

  /// Advance a tap-to-continue line (ignored while a choice is pending).
  void advanceDialogue() {
    if (dialogue?.options != null) return;
    _resumeDialogue();
  }

  /// Pick option [i] of a choice prompt; feeds `main_getSelect`.
  void chooseSelect(int i) {
    if (dialogue?.options == null) return;
    lastSelect = i;
    _resumeDialogue();
  }

  void _resumeDialogue() {
    dialogue = null;
    final c = _dlgCtx;
    _dlgCtx = null;
    c?.resume();
  }

  /// Auto-advance timed cues; call each frame while a cutscene is active.
  void tickCutscene(double dt) {
    if (dialogue != null && dialogue!.cue && _dlgCtx != null) {
      _cueTimer -= dt;
      if (_cueTimer <= 0) _resumeDialogue();
    }
  }
}

/// Register the (Tier-0 subset of) script commands that drive the game screen,
/// bound to [w]. Enough to run start.s's New-Game branch and basic map play.
void registerGameHandlers(ScriptEngine e, GameWorld w) {
  // Story intro: main_setStart(sprite, png, "", page1, page2, page3, mode)
  e.on('main_setStart', (c, a) {
    w.lore = [for (var i = 3; i < a.length - 1; i++) a[i].s];
  });
  e.on('main_clearScript', (c, a) {});
  e.on('main_showMap', (c, a) {});
  e.on('main_toEffect', (c, a) {});

  e.on('map_loadMap', (c, a) => w.pendingMapPath = a[0].s);
  e.on('map_setPlayerTo', (c, a) {
    w.player.tileX = a[0].i;
    w.player.tileY = a[1].i;
    w.player.dir = a[2].i;
  });
  e.on('map_setPlayerDir', (c, a) => w.player.dir = a[0].i);
  e.on('map_setControl', (c, a) => w.control = a[0].i == 1);
  e.on('temp_loadMapScript', (c, a) => w.mapScriptPath = a[0].s); // Tier-0: stubbed
  e.on('temp_toScript', (c, a) => w.pendingScript = a[0].s);

  // Progression flags.
  e.on('event_setLabel', (c, a) => w.flags.setLabel(a[0].i, a[1].i));
  e.on('event_getLabel', (c, a) => c.reg(2).setInt(w.flags.getLabel(a[0].i)));

  // Commands other start.s branches touch — harmless no-ops for Tier-0.
  e.on('map_addMission', (c, a) {});
  e.on('map_setMissionLabel', (c, a) {});
  e.on('map_setTouchName', (c, a) {});
  e.on('main_gainProp', (c, a) {});
}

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

/// The in-world game state (the beginning of the f/ad "game screen"), driven by
/// the map_* / main_* script commands. Tier-0 scope: load a map, place & move a
/// player, follow with the camera. Combat/NPCs/cinematics come later.
class GameWorld {
  TileMap? map;
  int mapCols = 0;
  int mapRows = 0;

  final Player player = Player();
  final Camera camera = Camera();
  final Flags flags = Flags();

  bool control = false;
  List<String> lore = const [];

  // Intents the VM sets that the async controller acts on.
  String? pendingMapPath; // map_loadMap
  String? mapScriptPath; // temp_loadMapScript (Tier-0: not executed)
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

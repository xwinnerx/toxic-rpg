import '../engine/camera.dart';
import '../engine/input.dart';
import '../script/vm.dart';
import 'actor.dart';
import 'world.dart';

/// Camera + screen-effect script commands (M4c), ported from `f.java`.
///
/// Arg lists below are in SCRIPT PUSH order (the Java pops them in reverse);
/// each is confirmed against a real call in `reverse/scripts/map/*.txt`.
void registerCameraHandlers(ScriptEngine e, GameWorld w) {
  // map_setCamera(minXTile, minYTile, maxXTile, maxYTile) — a BOUNDS RECT, not
  // a move. `131: api map_setCamera(30, 18, 47, 37)`.
  e.on('map_setCamera',
      (c, a) => w.camera.setBoundsTiles(a[0].i, a[1].i, a[2].i, a[3].i));

  // map_setCameraSpeed(pxPerFrame). `808: api map_setCameraSpeed(8)`.
  e.on('map_setCameraSpeed', (c, a) => w.camera.speed = a[0].i);

  // map_setViewToPlayer(block) / map_setViewToNpc(id, block). Both CAN block,
  // but every shipped call passes 0 — the flag is honoured anyway.
  e.on('map_setViewToPlayer', (c, a) => aimCamera(w, w.player, c, a[0].i != 0));
  e.on('map_setViewToNpc', (c, a) {
    final n = w.npcById(a[0].i);
    if (n == null) return; // f.java logs and returns BEFORE the helper
    aimCamera(w, n, c, a[1].i != 0);
  });

  // map_setMapView(gridX, gridY) — the only blocking camera command in the
  // shipped game; the integrator resumes it on exact arrival.
  e.on('map_setMapView', (c, a) {
    w.camera
      ..gridX = a[0].i
      ..gridY = a[1].i
      ..mode = CamMode.grid;
    blockOnCamera(w, c, true);
  });

  // map_setToView(gridX, gridY) — instant snap, clamped to the MAP; the next
  // frame eases back inside the setCamera rect if it landed outside.
  e.on('map_setToView', (c, a) {
    w.camera.snapToGrid(a[0].i, a[1].i);
    blockOnCamera(w, c, false);
  });

  // Bounds pinning. setNowCamera freezes the camera on the current viewport;
  // setOldCamera restores whole-map bounds. Neither saves anything.
  e.on('map_setNowCamera', (c, a) => w.camera.setBoundsPx(w.camera.x,
      w.camera.y, w.camera.x + kViewW, w.camera.y + kViewH));
  e.on('map_setOldCamera',
      (c, a) => w.camera.setBoundsPx(0, 0, w.camera.mapPxW, w.camera.mapPxH));

  // map_tremorScreen(durationFrames) — mode 1 and amplitude 2 are hardcoded at
  // the call site (f.a(1, 2, e())); the script only picks the duration.
  e.on('map_tremorScreen', (c, a) => w.fx.setTremor(1, 2, a[0].i));

  // map_playFlash(colourHex, durationFrames). `804: api map_playFlash("000000", 10)`.
  e.on('map_playFlash', (c, a) {
    w.fx
      ..flashOn = true
      ..flashEnd = w.fx.frame + a[1].i
      ..flashColor = int.tryParse(a[0].s, radix: 16) ?? 0;
  });

  // map_setBlackScreen(enable, close, targetBarPx, stepPx) — ALWAYS blocks.
  // `196: api map_setBlackScreen(1, 1, 50, 5)`.
  e.on('map_setBlackScreen', (c, a) {
    w.fx
      ..bsW = a[3].i
      ..bsK = a[2].i
      ..bsClosing = a[1].i != 0;
    if (w.fx.bsClosing) w.fx.bsJ = 0; // close restarts from open
    w.fx.bsEnabled = a[0].i != 0;
    w.fx.bsBlocked = c;
    c.suspend();
  });

  // map_setNpcFlash(enable, blinkLen, vanish, npcId) — blink then (usually)
  // delete. `649: api map_setNpcFlash(1, 5, 1, 18)`. The handler's LAST step
  // in the bytecode also nulls the weapon overlay (`putfield al.k:Lac = null`)
  // — the ambush goblins' /djgw weapons vanish the instant the flash starts.
  e.on('map_setNpcFlash', (c, a) {
    final n = w.npcById(a[3].i);
    if (n == null) return;
    n
      ..vanish = a[2].i != 0
      ..blinkLen = a[1].i
      ..blinkK = 0
      ..blinking = a[0].i != 0
      ..overlaySprite = null // al.k = null
      ..overlayPng = null;
  });

  e.on('map_drawSun', (c, a) => w.fx.sun = true);

  // map_setTeachKey(key1..keyN, N, requireAll) — the tutorial gate. Variadic:
  // the Java pops requireAll, then N, then N key strings.
  // `1026: api map_setTeachKey("2", "4", "6", "8", 4, 1)` — press ALL four.
  // It ALWAYS blocks, and — unlike setPlayerRoute — it ENABLES control
  // (f.java: `this.g = a; a = true;`), because the player must be able to
  // press what is being taught. It also aims the camera at the player.
  e.on('map_setTeachKey', (c, a) {
    final requireAll = a[a.length - 1].i != 0;
    final n = a[a.length - 2].i;
    final masks = <int>[];
    for (var i = 0; i < n && i < a.length - 2; i++) {
      final m = Keys.teachMask[a[i].s];
      if (m != null) masks.add(m);
    }
    w.teachKeys = masks;
    w.teachAll = requireAll;
    w.beginTeach(c);
    aimCamera(w, w.player, c, false); // f.java: this.a((x)a, null, false)
    c.suspend();
  });
}

/// `f.a(i, boolean)` — the shared block gate. The `else` branch drops a pending
/// context **without resuming it**; that is faithful (no shipped script hits it,
/// so do not add a rescue).
void blockOnCamera(GameWorld w, ScriptContext c, bool block) {
  if (block) {
    w.camera.blocked = c;
    c.suspend();
  } else {
    w.camera.blocked = null;
  }
}

/// `f.a(x, i, boolean)` — point the camera at an actor, then gate.
void aimCamera(GameWorld w, Actor a, ScriptContext c, bool block) {
  w.camera
    ..target = a
    ..mode = CamMode.actor;
  blockOnCamera(w, c, block);
}

import 'dart:math';
import 'dart:ui' as ui;

import 'package:flame/components.dart';
import 'package:flame/events.dart';
import 'package:flame/game.dart';
import 'package:flame/text.dart';
import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

import 'engine/input.dart';
import 'engine/timing.dart';
import 'formats/sprite.dart';
import 'game/become_fx.dart';
import 'game/book_scene.dart';
import 'game/camera_fx.dart';
import 'game/cutscene.dart';
import 'game/dialogue_box.dart';
import 'game/enemy.dart';
import 'game/enemy_handlers.dart';
import 'game/combat.dart';
import 'game/actor.dart';
import 'formats/db.dart';
import 'i18n/prologue_ru.dart';
import 'game/sprite_renderer.dart';
import 'game/tile_map.dart';
import 'game/ui_frame.dart';
import 'game/world.dart';
import 'menu/menu_model.dart';
import 'script/s_module.dart';
import 'script/vm.dart';
import 'state/game_state.dart';
import 'state/save_manager.dart';
import 'state/save_store.dart';

/// The remaster's UI/story typeface — GNU Unifont, a 16px bitmap font (Cyrillic
/// + CJK) matching the original's device SIZE_SMALL system font. Menu/HUD/book.
const String kFont = 'Unifont';

void main() {
  bookFontFamily = kFont; // book/loader text uses the same pixel font
  runApp(const ToxicRpgApp());
}

class ToxicRpgApp extends StatelessWidget {
  const ToxicRpgApp({super.key});
  @override
  Widget build(BuildContext context) {
    final game = MenuGame();
    return MaterialApp(
      debugShowCheckedModeBanner: false,
      home: Scaffold(
        backgroundColor: const Color(0xFF0B0B0F),
        body: GestureDetector(
          behavior: HitTestBehavior.opaque,
          onTapDown: (d) => game.onScreenTap(d.localPosition),
          child: GameWidget(game: game, autofocus: true),
        ),
      ),
    );
  }
}

/// Design resolution = the original MIDP portrait viewport.
const double _dw = 240, _dh = 320;

const _items = ['Новая игра', 'Управление', 'Об игре', 'Ещё игры', 'Выход'];
const _headings = {2: 'Об игре', 1: 'Управление'};

/// Boot → menu (M1) → save/load (M2) → prologue Tier-0 (M3): New Game runs the
/// real begin.s/mainmenu.s/start.s bytecode, then walks the wcww map.
class MenuGame extends FlameGame with KeyboardEvents {
  final ScriptEngine engine = ScriptEngine();
  final GameWorld gameWorld = GameWorld();

  MenuModel? menu;
  GameState? started;
  String status = 'загрузка…';

  BookScene? book; // the prologue book/loader/transition (null outside it)
  SpriteSheet? _startSheet; // start.sprite — the book illustration
  ui.Image? _startPng;
  ui.Image? _jindu; // ui/jindu.png — the loader bar track
  DialogueRenderer? _dlg; // the /ui/k6.ini dialogue frame renderer

  // The hero. f.java `p()` builds the player actor from "/actor1.sprite" +
  // "/actor1.png" (then `f.b(aj)` makes it the player static). Its sword and
  // effect overlays are combat-only — M4e.
  SpriteSheet? _heroSheet;
  ui.Image? _heroPng;
  ui.Image? _heroBecomePng; // actor1_p0 — the Erix become skin
  SpriteSheet? _swordSheet; // the hero's sword overlay (f.p(): aj.a(sword))
  ui.Image? _swordPng; // sword2_0 — normal
  ui.Image? _swordBecomePng; // sword0_1 — become
  AnimPlayer? _heroSwordAnim;
  AnimPlayer? _heroAnim;

  // The tutorial hint (f.java `e(int,int)`): image id 46 = "key" (/key.png,
  // 88×22 = four 22×22 tiles) for the D-pad, and the animated /ann.sprite for
  // the fire/'0' keys. Anchored to the player's SCREEN position.
  ui.Image? _keyPng;
  SpriteSheet? _annSheet;
  ui.Image? _annPng;
  AnimPlayer? _annAnim;
  bool inGame = false;

  // NPC art, loaded lazily: map_addNpc names its sprite/png by path, and NPCs
  // appear as the cutscene runs. Anim state is per-actor, art is shared.
  final Map<String, (SpriteSheet, ui.Image)> _npcArt = {};
  final Set<String> _npcArtPending = {};
  final Map<int, AnimPlayer> _npcAnim = {};
  final Map<int, AnimPlayer> _npcOverlay = {}; // al.k — map_addNpcSprite overlays
  final Map<int, AnimPlayer> _enemyAnim = {}; // keyed by enemy handle

  // The player's /effect.sprite overlay — its current frame IS the attack
  // hitbox (f.B). Lockstep with the body anim (both 37 anims).
  SpriteSheet? _effectSheet;
  ui.Image? _effectPng;
  AnimPlayer? _effectAnim;
  bool _attacking = false; // a swing is in flight (FIRE)

  void _ensureNpcArt(String sprite, String png) {
    if (sprite.isEmpty ||
        _npcArt.containsKey(sprite) ||
        !_npcArtPending.add(sprite)) {
      return;
    }
    () async {
      try {
        final sd = await rootBundle.load('assets$sprite');
        _npcArt[sprite] = (
          SpriteSheet.parse(
              sd.buffer.asUint8List(sd.offsetInBytes, sd.lengthInBytes)),
          await _loadImage('assets$png'),
        );
      } catch (e) {
        // ignore: avoid_print
        print('npc art load failed ($sprite): $e');
      }
    }();
  }

  @override
  Future<void> onLoad() async {
    try {
      final begin = await _loadScript('/gamess/begin.s', 'begin.s');
      final mainmenu = await _loadScript('/gamess/mainmenu.s', 'mainmenu.s');
      engine.addModule(mainmenu);
      registerGameHandlers(engine, gameWorld); // map_*/start.s commands
      registerCameraHandlers(engine, gameWorld); // camera + screen fx (M4c)
      registerEnemyHandlers(engine, gameWorld); // map_addEnemy/… (M5)
      registerCutsceneHandlers(engine, gameWorld); // main_say/toCue/… (M4a)
      await _loadEnemyDb(); // enemy.db → gameWorld.enemyDb (aj.a static)
      await _loadStartAssets(); // book illustration, ready before New Game
      menu = MenuModel(engine)
        ..registerHandlers()
        ..saves = SaveManager(InMemorySaveStore());
      menu!.boot(begin);
      // Dev fast-path: ?scene=map / ?scene=book boot straight into that scene so a
      // single fresh-load screenshot can capture the live render.
      final scene = Uri.base.queryParameters['scene'];
      if (scene == 'map' || scene == 'book' || scene == 'fight') {
        started = GameState.newGame();
        final start = await _loadScript('/gamess/start.s', 'start.s');
        engine.addModule(start);
        engine.spawn(start, 'main');
        engine.runToIdle();
        if (scene == 'book' && gameWorld.lore.isNotEmpty && _startSheet != null) {
          final ruLore = [for (final p in gameWorld.lore) prologueRu[p] ?? p];
          book = BookScene.fromLore(_startSheet!, _startPng, ruLore, jindu: _jindu)
            ..onStoryDone = _enterMap
            ..onFinished = () {
              inGame = true;
              book = null;
            };
        } else {
          // Dev: ?scene=fight skips the opening cutscene, hands control over,
          // and spawns a live goblin next to the player so First Blood combat
          // can be exercised directly. Not a shipping path.
          await _enterMap(skipCutscene: scene == 'fight');
          inGame = true;
        }
        if (scene == 'fight') {
          gameWorld.control = true;
          gameWorld.enemiesRun = false; // stand still so the swing lines up
          gameWorld.player.dir = Dir.right; // face the goblin
          final t = gameWorld.enemyDb?.type(1);
          if (t != null) {
            gameWorld.enemies.add(Enemy(t, 1, gameWorld.player.tileX + 1,
                gameWorld.player.tileY, dir: Dir.left));
          }
        }
      }
    } catch (e, st) {
      status = 'Ошибка загрузки: $e';
      // ignore: avoid_print
      print('onLoad failed: $e\n$st');
    }
  }

  Future<void> _loadEnemyDb() async {
    try {
      final d = await rootBundle.load('assets/gamedb/enemy.db');
      gameWorld.enemyDb = EnemyDb(DbTable.parse(
          d.buffer.asUint8List(d.offsetInBytes, d.lengthInBytes)));
      // Player base stats from actor.db row "1" (attack 5, defence 0 — O1).
      final ad = await rootBundle.load('assets/gamedb/actor.db');
      final actor = DbTable.parse(
          ad.buffer.asUint8List(ad.offsetInBytes, ad.lengthInBytes));
      final row = actor.lookupId(1);
      final player = Combatant(
        attack: row == null ? 5 : actor.intAt(row, 3),
        defence: 0,
        hitRate: 100,
        hp: 45,
      );
      // The prologue starting loadout (Sergeant Major's sword + armour). O1 fix
      // via real DB stats; the full wearEquip/r system is deferred (see combat.dart).
      final weapon = DbTable.parse(
          (await rootBundle.load('assets/gamedb/weapon.db'))
              .buffer
              .asUint8List());
      final recovery = DbTable.parse(
          (await rootBundle.load('assets/gamedb/recovery.db'))
              .buffer
              .asUint8List());
      applyStartingLoadout(player, weapon, recovery);
      gameWorld.playerCombat = player;
      // The /effect.sprite overlay is the player's hit volume.
      final ed = await rootBundle.load('assets/effect.sprite');
      _effectSheet = SpriteSheet.parse(
          ed.buffer.asUint8List(ed.offsetInBytes, ed.lengthInBytes));
      _effectPng = await _loadImage('assets/effect.png');
      _effectAnim = AnimPlayer(_effectSheet!);
      // skill.db + the skill sprites (ao's spx table): the death-intro casts
      // (13 → /skill7, 17 → /skill8) and the shared /skill12 effect template
      // (f.a:Lac, loaded from ao.a[11] during the map-load state machine).
      final skd = await rootBundle.load('assets/gamedb/skill.db');
      gameWorld.skillDb = DbTable.parse(
          skd.buffer.asUint8List(skd.offsetInBytes, skd.lengthInBytes));
      for (final s in const ['/skill7', '/skill8', '/skill12']) {
        _ensureNpcArt('$s.sprite', '$s.png');
      }
      gameWorld.skillSheets = (base) => _npcArt['$base.sprite']?.$1;
    } catch (e) {
      // ignore: avoid_print
      print('enemy.db load failed: $e'); // addEnemy stays a no-op
    }
  }

  /// The player attack anim base per facing (aj.j, d==0): D 8, L 11, U 14, R 17.
  /// Both the body and the effect overlay play this — the effect's current
  /// frame carries the hitbox.
  static int _attackAnimBase(int dir) {
    switch (dir) {
      case Dir.up:
        return 14;
      case Dir.left:
        return 11;
      case Dir.right:
        return 17;
      default:
        return 8; // down
    }
  }

  /// FIRE — start a swing if in control and not already mid-swing. The keypress
  /// deals no damage (f.g); all damage is resolved in the per-frame hit scan.
  void _fire() {
    if (!inGame || gameWorld.dialogue != null || !gameWorld.control) return;
    if (_attacking || _effectAnim == null || _effectSheet == null) return;
    final base = _attackAnimBase(gameWorld.player.dir)
        .clamp(0, _effectSheet!.anims.length - 1);
    _attacking = true;
    _effectAnim!.setAnim(base);
    if (_heroSheet != null) {
      _heroAnim?.setAnim(base.clamp(0, _heroSheet!.anims.length - 1));
    }
  }

  Future<SModule> _loadScript(String path, String file) async {
    final data = await rootBundle.load('assets/scripts/gamess/$file');
    return SModule.parse(
        path, data.buffer.asUint8List(data.offsetInBytes, data.lengthInBytes));
  }

  Future<void> _loadStartAssets() async {
    try {
      final sd = await rootBundle.load('assets/start.sprite');
      _startSheet = SpriteSheet.parse(
          sd.buffer.asUint8List(sd.offsetInBytes, sd.lengthInBytes));
      _startPng = await _loadImage('assets/start.png');
      _jindu = await _loadImage('assets/ui/jindu.png');
      // The dialogue box is the game's own /ui/k6.ini frame + next.sprite arrow.
      final k6ini = await rootBundle.load('assets/ui/k6.ini');
      final k6 = UiFrame.parse(
          k6ini.buffer.asUint8List(k6ini.offsetInBytes, k6ini.lengthInBytes),
          await _loadImage('assets/ui/k6.png'));
      final hd = await rootBundle.load('assets/actor1.sprite');
      _heroSheet = SpriteSheet.parse(
          hd.buffer.asUint8List(hd.offsetInBytes, hd.lengthInBytes));
      _heroPng = await _loadImage('assets/actor1.png');
      // The pre-baked "Erix" become skin (actor1_p0.plte → recolored PNG); same
      // sprite geometry, swapped in when map_beginBecome completes.
      _heroBecomePng = await _loadImage('assets/actor1_p0.png');
      _heroAnim = AnimPlayer(_heroSheet!);

      // The hero's sword (f.p(): aj.a(j.a("/sword.sprite","sword2_0"))) — a
      // lockstep overlay drawn in his hand for every pose (paired 1:1 with
      // actor1's 138 frames). become swaps its palette to sword0_1.
      final swd = await rootBundle.load('assets/sword.sprite');
      _swordSheet = SpriteSheet.parse(
          swd.buffer.asUint8List(swd.offsetInBytes, swd.lengthInBytes));
      _swordPng = await _loadImage('assets/sword2_0.png');
      _swordBecomePng = await _loadImage('assets/sword0_1.png');
      _heroSwordAnim = AnimPlayer(_swordSheet!);

      _keyPng = await _loadImage('assets/key.png');
      final ad = await rootBundle.load('assets/ann.sprite');
      _annSheet = SpriteSheet.parse(
          ad.buffer.asUint8List(ad.offsetInBytes, ad.lengthInBytes));
      _annPng = await _loadImage('assets/ann.png');
      _annAnim = AnimPlayer(_annSheet!);

      final nd = await rootBundle.load('assets/ui/next.sprite');
      _dlg = DialogueRenderer(k6,
          nextSheet: SpriteSheet.parse(
              nd.buffer.asUint8List(nd.offsetInBytes, nd.lengthInBytes)),
          nextPng: await _loadImage('assets/ui/next.png'),
          font: kFont);
    } catch (e) {
      // Non-fatal: the book falls back to text-only if the illustration is absent.
      // ignore: avoid_print
      print('start assets load failed: $e');
    }
  }

  Future<ui.Image> _loadImage(String key) async {
    final d = await rootBundle.load(key);
    final codec = await ui.instantiateImageCodec(
        d.buffer.asUint8List(d.offsetInBytes, d.lengthInBytes));
    return (await codec.getNextFrame()).image;
  }

  double _csClockMs = 0; // cutscene VM wall-clock (drives sleeps)
  int _dlgSelection = 0; // highlighted choice row
  double _blink = 0; // advance-marker pulse
  double _typeAcc = 0; // dialogue typewriter accumulator (b types 1 char/frame)

  @override
  void update(double dt) {
    super.update(dt);
    book?.update(dt);
    if (inGame) {
      _blink = (_blink + dt) % 1.0;
      if (!engine.idle) {
        _csClockMs += dt.clamp(0.0, 0.1) * 1000; // clamp boot/frame spikes
        engine.tick(_csClockMs.round());
      }
      _typeDialogue(dt);
      _stepRoutes(dt);
      gameWorld.tickCutscene(dt);
    }
  }

  double _routeAcc = 0; // the 80 ms engine frame (af.a)

  /// One engine frame (80 ms, af.a) of everything the original runs in
  /// `af.e()` AFTER the VM step: actor routes (`al.f()`), then the camera
  /// integrator + screen effects (`f.d()` → `f.e()` → `f.y()`), then anims.
  /// Same clamp/backlog rule as the typewriter (P6).
  void _stepRoutes(double dt) {
    _routeAcc += dt.clamp(0.0, 0.1);
    const frame = kFrameSeconds;
    if (_routeAcc > frame * 4) _routeAcc = frame;
    while (_routeAcc >= frame) {
      _routeAcc -= frame;
      gameWorld.stepRoutes();
      // f.e()'s held-key walk (the input phase runs before the camera step in
      // stepFrame, so the camera eases onto the NEW position this frame). A
      // swing owns the body (else-if in the original input chain), so no
      // walking mid-attack.
      if (inGame && !_attacking) gameWorld.stepPlayerWalk();
      gameWorld.stepFrame();
      _annAnim?.step(frame * 1000); // the fire/'0' teach hint animates
      final ha = _heroAnim, hs = _heroSheet;
      if (ha != null && hs != null) {
        // While swinging (interactive M5 attack), _fire owns the body anim.
        // Otherwise al.e() drives it — cartoon/action from the cutscene script,
        // else stand/walk-by-facing.
        if (!_attacking) {
          gameWorld.player.stepAnim(ha, null, frame * 1000);
        } else {
          ha.step(frame * 1000);
        }
      }
      for (final n in gameWorld.npcs) {
        _ensureNpcArt(n.spritePath, n.pngPath);
        final art = _npcArt[n.spritePath];
        if (art == null) continue;
        final ap = _npcAnim.putIfAbsent(n.id, () => AnimPlayer(art.$1));
        // al.k — the lockstep weapon/effect overlay (map_addNpcSprite).
        AnimPlayer? ov;
        if (n.overlaySprite != null) {
          _ensureNpcArt(n.overlaySprite!, n.overlayPng ?? '');
          final oart = _npcArt[n.overlaySprite!];
          if (oart != null) {
            ov = _npcOverlay.putIfAbsent(n.id, () => AnimPlayer(oart.$1));
          }
        }
        n.stepAnim(ap, ov, frame * 1000);
      }
      // Enemies share the same lazy art cache; their anim follows STATE
      // (idle/walk/attack/hurt/die), not just facing.
      for (final en in gameWorld.enemies) {
        _ensureNpcArt(en.spritePath, en.pngPath);
        final art = _npcArt[en.spritePath];
        if (art == null) continue;
        final ap = _enemyAnim.putIfAbsent(en.handle, () => AnimPlayer(art.$1));
        final want = en.animIndexForState.clamp(0, art.$1.anims.length - 1);
        if (ap.animIndex != want) ap.setAnim(want);
        ap.step(frame * 1000);
        // Feed the hit test + state machine the exact drawn frame and whether
        // this state's anim just completed (aj.i/g sequence on ac.c()/ac.b()).
        en
          ..bodySheet = art.$1
          ..bodyImage = art.$2
          ..bodyFrame = ap.spriteFrame
          ..bodyAnimDone = ap.isLastFrame;
      }
      // Scan the player's swing AFTER the enemy body frames are current, so the
      // hit test uses this frame's positions, not last frame's.
      _stepAttack(frame);
    }
  }

  /// One frame of an in-flight swing: step the effect anim, scan for hits
  /// against every enemy, and end the swing when the anim completes.
  void _stepAttack(double frame) {
    if (!_attacking) return;
    final effect = _effectSheet, anim = _effectAnim;
    final combat = gameWorld.playerCombat;
    if (effect == null || anim == null || combat == null) {
      // ignore: avoid_print
      print('FIRE: no-op effect=$effect anim=$anim combat=$combat');
      _attacking = false;
      return;
    }
    anim.step(frame * 1000);
    if (gameWorld.enemies.isNotEmpty) {
      // Each connecting hit spawns its /skill12 spark (f.a(0, 5, victim, 1)).
      for (final s in scanPlayerHits(effect, anim.spriteFrame,
          gameWorld.player.px, gameWorld.player.py, combat, gameWorld.enemies,
          gameWorld.combatRng, playerDir: gameWorld.player.dir)) {
        gameWorld.spawnEffectAt(0, s.animIndex, s.x.round(), s.y.round(), 1);
      }
    }
    if (anim.isLastFrame) _attacking = false;
  }

  /// `b.a(Graphics)` types one character per engine frame (80 ms, af.a). Clamp
  /// dt and drop the backlog so a load spike can't type a whole page (P6).
  void _typeDialogue(double dt) {
    final d = gameWorld.dialogue;
    if (d == null || _dlg == null) {
      _typeAcc = 0;
      return;
    }
    _dlg!.sync(d);
    if (d.cue) return;
    _typeAcc += dt.clamp(0.0, 0.1);
    const frame = kFrameSeconds;
    if (_typeAcc > frame * 4) _typeAcc = frame; // drop a backlog spike
    while (_typeAcc >= frame) {
      _typeAcc -= frame;
      _dlg!.step();
    }
  }

  // ---- New Game / prologue flow ----
  Future<void> _startGame() async {
    final m = menu!;
    if (m.loadSlot != null) {
      started = m.saves!.load(m.loadSlot!);
    } else {
      started = GameState.newGame();
      if (m.newGameSlot != null) m.saves!.save(m.newGameSlot!, started!);
    }
    // Run start.s: main_setStart (lore) → map_loadMap(wcww) → setPlayerTo(4,27).
    final start = await _loadScript('/gamess/start.s', 'start.s');
    engine.addModule(start);
    engine.spawn(start, 'main');
    engine.runToIdle();
    if (gameWorld.lore.isNotEmpty && _startSheet != null) {
      // Book → preloader → fade, reproducing the original prologue. The lore comes
      // from start.s in Chinese; show the Russian remaster text.
      final ruLore = [for (final p in gameWorld.lore) prologueRu[p] ?? p];
      book = BookScene.fromLore(_startSheet!, _startPng, ruLore, jindu: _jindu)
        ..onStoryDone = _enterMap // story ends → begin loading the map
        ..onFinished = () {
          // Fade complete → hand off to the live map.
          inGame = true;
          book = null;
        };
    } else {
      await _enterMap();
    }
  }

  /// Load the map, then start its cutscene (M4a). When invoked from the book
  /// (spinner showing), notify it so it can fade in; otherwise go straight in.
  Future<void> _enterMap({bool skipCutscene = false}) async {
    status = 'загрузка карты…';
    final path = gameWorld.pendingMapPath ?? '/map/wcww/wcww.ini';
    final parts = path.split('/');
    final mapId = parts[parts.length - 2]; // /map/<id>/<base>.ini → <id>
    gameWorld.onMapLoaded(await TileMap.load(mapId));
    if (skipCutscene) {
      gameWorld.control = true; // free-play map, no opening cinematic
    } else {
      await _startCutscene(gameWorld.mapScriptPath); // temp_loadMapScript target
    }
    if (book != null) {
      book!.notifyMapReady(); // spinner → transition (book flips inGame on finish)
    } else {
      inGame = true;
    }
  }

  /// Load and start the map's `.s` cutscene; it runs via the engine tick and
  /// sets `control` itself (0 during the cinematic, 1 at the end). Falls back to
  /// a controllable map if there's no script.
  Future<void> _startCutscene(String? scriptPath) async {
    if (scriptPath == null) {
      gameWorld.control = true;
      return;
    }
    try {
      final data = await rootBundle.load('assets/scripts$scriptPath');
      final mod = SModule.parse(scriptPath,
          data.buffer.asUint8List(data.offsetInBytes, data.lengthInBytes));
      engine.addModule(mod);
      engine.spawn(mod, 'main');
      _csClockMs = 0;
      engine.tick(0); // advance to the first blocking dialogue
    } catch (e) {
      // ignore: avoid_print
      print('cutscene load failed: $e');
      gameWorld.control = true;
    }
  }

  // ---- input ----
  double get _scale => min(size.x / _dw, size.y / _dh);
  double get _offX => (size.x - _dw * _scale) / 2;
  double get _offY => (size.y - _dh * _scale) / 2;

  void onScreenTap(Offset pos) {
    final dx = (pos.dx - _offX) / _scale;
    final dy = (pos.dy - _offY) / _scale;

    if (inGame) {
      // A cutscene line is up: b.f() — fill the page, then page, then close.
      final d = gameWorld.dialogue;
      if (d != null) {
        if (!(_dlg?.atEnd ?? true)) {
          _dlg!.advance(); // still typing/paging: the tap goes to the text
        } else if (d.options != null) {
          final i = _dlg?.optionAt(dy, d.options!.length) ?? -1;
          if (i >= 0) gameWorld.chooseSelect(i);
        } else {
          gameWorld.advanceDialogue();
        }
        return;
      }
      final psx = gameWorld.player.px - gameWorld.camera.x;
      final psy = gameWorld.player.py - gameWorld.camera.y;
      final ddx = dx - psx, ddy = dy - psy;
      // Synthesize the keypad bit too, so the tutorial gate is passable by
      // touch. The original's teach is keypad-only (see PORTING_NOTES P23).
      // The tap only synthesizes the key mask — stepPlayerWalk picks it up on
      // the next fixed frame and takes one real pixel step (walk + collide).
      if (ddx.abs() > ddy.abs()) {
        gameWorld.keys.tap(ddx > 0 ? Keys.right : Keys.left);
      } else {
        gameWorld.keys.tap(ddy > 0 ? Keys.down : Keys.up);
      }
      return;
    }
    if (book != null) {
      book!.skip();
      return;
    }

    final m = menu;
    if (m == null) return;
    switch (m.state) {
      case 1:
        m.input(MenuKey.ok);
        break;
      case 2:
        for (var i = 0; i < _items.length; i++) {
          final y = 120.0 + i * 30;
          if (dy >= y - 4 && dy <= y + 22) {
            m.selection = i;
            m.input(MenuKey.ok);
            break;
          }
        }
        break;
      case 3:
        for (var i = 0; i < m.slotCount; i++) {
          final y = 90.0 + i * 56;
          if (dy >= y && dy <= y + 44) {
            m.slotSelection = i;
            m.input(MenuKey.ok);
            break;
          }
        }
        break;
      case 4:
        m.input(MenuKey.ok);
        break;
      case 5:
        m.input(dx < _dw / 2 ? MenuKey.softLeft : MenuKey.softRight);
        break;
    }
    if (m.startGame) _startGame();
  }

  /// Flutter key → `/config.ini` table index (F0-S5). A direction is reachable
  /// both by its arrow and by its number key, exactly as the engine's combined
  /// masks expect (UP = bit13|bit3 = arrow-up | '2').
  static int? _keyIndex(LogicalKeyboardKey k) {
    if (k == LogicalKeyboardKey.arrowUp) return Keys.up;
    if (k == LogicalKeyboardKey.arrowDown) return Keys.down;
    if (k == LogicalKeyboardKey.arrowLeft) return Keys.left;
    if (k == LogicalKeyboardKey.arrowRight) return Keys.right;
    if (k == LogicalKeyboardKey.enter || k == LogicalKeyboardKey.space) {
      return Keys.fire;
    }
    if (k == LogicalKeyboardKey.escape || k == LogicalKeyboardKey.keyX) {
      return Keys.soft1;
    }
    if (k == LogicalKeyboardKey.keyC) return Keys.soft2;
    final label = k.keyLabel;
    if (label.length == 1) {
      final c = label.codeUnitAt(0);
      if (c >= 0x30 && c <= 0x39) return Keys.digit(c - 0x30); // '0'..'9'
      if (label == '*') return Keys.star;
      if (label == '#') return Keys.hash;
    }
    return null;
  }

  @override
  KeyEventResult onKeyEvent(KeyEvent event, Set<LogicalKeyboardKey> keysPressed) {
    // Keep the MIDP mask in sync on BOTH edges — the engine's mask is
    // level-triggered (ap.a), and ap.b()'s consume is what makes menus
    // edge-triggered on top of it.
    final idx = _keyIndex(event.logicalKey);
    if (idx != null) {
      if (event is KeyDownEvent) {
        gameWorld.keys.press(idx);
      } else if (event is KeyUpEvent) {
        gameWorld.keys.release(idx);
      }
    }
    if (event is! KeyDownEvent) return KeyEventResult.ignored;
    final k = event.logicalKey;
    if (inGame) {
      final d = gameWorld.dialogue;
      if (d != null) {
        final ok =
            k == LogicalKeyboardKey.enter || k == LogicalKeyboardKey.space;
        if (!(_dlg?.atEnd ?? true)) {
          if (ok) _dlg!.advance(); // b.f(): fill the page, then page on
        } else if (d.options != null) {
          if (k == LogicalKeyboardKey.arrowUp) {
            _dlgSelection = (_dlgSelection - 1) % d.options!.length;
          } else if (k == LogicalKeyboardKey.arrowDown) {
            _dlgSelection = (_dlgSelection + 1) % d.options!.length;
          } else if (ok) {
            gameWorld.chooseSelect(_dlgSelection.abs() % d.options!.length);
            _dlgSelection = 0;
          }
        } else if (ok) {
          gameWorld.advanceDialogue();
        }
        return KeyEventResult.handled;
      }
      // Held arrows are already in the MIDP mask (press/release above) —
      // stepPlayerWalk consumes it every 80 ms frame; nothing to do per event.
      if (k == LogicalKeyboardKey.enter || k == LogicalKeyboardKey.space) {
        _fire(); // FIRE — swing
      }
      return KeyEventResult.handled;
    }
    if (book != null) {
      book!.skip();
      return KeyEventResult.handled;
    }
    final m = menu;
    if (m == null) return KeyEventResult.ignored;
    MenuKey? key;
    if (k == LogicalKeyboardKey.arrowUp) {
      key = MenuKey.up;
    } else if (k == LogicalKeyboardKey.arrowDown) {
      key = MenuKey.down;
    } else if (k == LogicalKeyboardKey.enter || k == LogicalKeyboardKey.space) {
      key = MenuKey.ok;
    } else if (k == LogicalKeyboardKey.keyC) {
      key = MenuKey.softRight;
    } else if (k == LogicalKeyboardKey.escape || k == LogicalKeyboardKey.keyX) {
      key = MenuKey.softLeft;
    }
    if (key == null) return KeyEventResult.ignored;
    m.input(key);
    if (m.startGame) _startGame();
    return KeyEventResult.handled;
  }

  // ---- rendering ----
  final _title = _tp(20, const Color(0xFFEBB24A), FontWeight.w800);
  final _sub = _tp(11, const Color(0xFF9BA0AB), FontWeight.w500);
  final _item = _tp(15, const Color(0xFFB9BEC9), FontWeight.w600);
  final _itemSel = _tp(15, const Color(0xFF0B0B0F), FontWeight.w800);
  final _body = _tp(11, const Color(0xFFC3C8D2), FontWeight.w400);
  final _hint = _tp(9, const Color(0xFF6E747F), FontWeight.w500);

  static TextPaint _tp(double size, Color c, FontWeight w) => TextPaint(
      style: TextStyle(
          fontSize: size,
          color: c,
          fontWeight: w,
          height: 1.25,
          fontFamily: kFont));

  @override
  void render(Canvas canvas) {
    super.render(canvas);
    canvas.drawRect(Offset.zero & Size(size.x, size.y),
        Paint()..color = const Color(0xFF0B0B0F));
    canvas.save();
    canvas.translate(_offX, _offY);
    canvas.scale(_scale);
    canvas.clipRect(const Rect.fromLTWH(0, 0, _dw, _dh));
    canvas.drawRect(const Rect.fromLTWH(0, 0, _dw, _dh),
        Paint()..color = const Color(0xFF14161C));

    // Once the mosaic transition has covered the loader, draw the loaded map
    // underneath so the dissolve reveals it. Story/loading paint over everything.
    final b = book;
    final showMapUnderBook = b != null && b.mapVisibleInTransition;
    if ((inGame || showMapUnderBook) && gameWorld.map != null) {
      // f.c(Graphics) (f.java:5747): while the become is armed (Q — from
      // map_setBecome until the ramp lands) the world is NOT drawn at all;
      // the whole frame is f.j()'s black screen + the waved hero silhouette.
      // Dialogue/flash/letterbox still paint after, so the dark monologue
      // plays over black, exactly like the original. The gate is Q ALONE —
      // no inGame conjunct: the original replaces the frame whenever armed.
      if (gameWorld.becomeArmed) {
        _drawBecome(canvas);
      } else {
        _drawGame(canvas);
      }
    }
    // Screen effects sit above the world and below the UI (f.c: the flash
    // strobe then the letterbox bars, both z=2000 in screen space). The tremor
    // is NOT here — it offsets the camera, so only the world shakes.
    if (inGame) {
      final fx = gameWorld.fx;
      if (fx.flashVisible) {
        canvas.drawRect(const Rect.fromLTWH(0, 0, _dw, _dh),
            Paint()..color = Color(0xFF000000 | fx.flashColor));
      }
      if (fx.bsEnabled && fx.bsJ > 0) {
        final bars = Paint()..color = const Color(0xFF000000);
        final h = fx.bsJ.toDouble();
        canvas.drawRect(Rect.fromLTWH(0, 0, _dw, h), bars);
        canvas.drawRect(Rect.fromLTWH(0, _dh - h, _dw, h), bars);
      }
    }
    if (inGame && gameWorld.dialogue != null) {
      _dlg?.render(canvas, gameWorld.dialogue!, selection: _dlgSelection);
    }
    if (b != null) {
      b.render(canvas);
    } else if (!inGame && menu != null) {
      _drawMenu(canvas, menu!);
    } else if (!inGame) {
      _sub.render(canvas, status, Vector2(12, 150));
    }
    canvas.restore();
  }

  final _gamePaint = Paint()..filterQuality = FilterQuality.none;

  void _drawGame(Canvas canvas) {
    final map = gameWorld.map!;
    // The engine's camera is integer (short) — world→screen is a plain integer
    // translate, never sub-pixel.
    final cx = gameWorld.camera.x.toDouble(), cy = gameWorld.camera.y.toDouble();
    canvas.drawImageRect(
      map.image,
      Rect.fromLTWH(cx, cy, _dw, _dh),
      const Rect.fromLTWH(0, 0, _dw, _dh),
      _gamePaint,
    );

    // Objects (trees, decorations) + player, sorted by base-Y so nearer entities
    // overlap farther ones — the hero can pass behind a tree.
    final ents = <(double, void Function())>[];
    for (final o in map.objects) {
      ents.add((
        o.y,
        () => renderSpriteFrame(
            canvas, o.sheet, o.image, 0, o.x - cx, o.y - cy, _gamePaint)
      ));
    }
    for (final n in gameWorld.npcs) {
      final art = _npcArt[n.spritePath];
      final ap = _npcAnim[n.id];
      if (!n.alive || art == null || ap == null) continue;
      if (!n.tickBlink()) continue; // al.d(): map_setNpcFlash skips odd draws
      final oart = n.overlaySprite == null ? null : _npcArt[n.overlaySprite!];
      final ov = _npcOverlay[n.id];
      ents.add((
        n.y,
        () {
          renderSpriteFrame(
              canvas, art.$1, art.$2, ap.spriteFrame, n.x - cx, n.y - cy, _gamePaint);
          // al.k drawn over the body at the same anchor, in lockstep.
          if (oart != null && ov != null) {
            renderSpriteFrame(canvas, oart.$1, oart.$2, ov.spriteFrame,
                n.x - cx, n.y - cy, _gamePaint);
          }
        }
      ));
    }
    if (gameWorld.enemiesVisible) {
      for (final en in gameWorld.enemies) {
        final art = _npcArt[en.spritePath];
        final ap = _enemyAnim[en.handle];
        if (art == null || ap == null) continue;
        ents.add((
          en.y,
          () => renderSpriteFrame(canvas, art.$1, art.$2, ap.spriteFrame,
              en.x - cx, en.y - cy, _gamePaint)
        ));
      }
    }
    ents.add((
      gameWorld.player.py,
      () => _drawPlayer(
          canvas, gameWorld.player.px - cx, gameWorld.player.py - cy)
    ));
    // Skill copies (ao): EVERY copy y-sorts with the actors — j's depth queue
    // keys them all by screen y whether they ride the world array (t=1) or
    // ao.a(Graphics) (t=0); the t param only changes bookkeeping. Delayed
    // copies are invisible (ac.a:Z), not frozen.
    for (final sp in gameWorld.skills) {
      final art = _npcArt[sp.spriteKey];
      if (art != null) {
        for (final c in sp.copies) {
          if (c == null || !c.visible) continue;
          ents.add((
            c.y.toDouble(),
            () => renderSpriteFrame(canvas, art.$1, art.$2, c.ap.spriteFrame,
                c.x - cx.toDouble(), c.y - cy.toDouble(), _gamePaint)
          ));
        }
      }
      // The end-burst is glued to the SCREEN (ao.b(int) stores post-camera
      // coords); key it back into world space so it still sorts by depth.
      final b = sp.burst;
      final bart = sp.burstKey == null ? null : _npcArt[sp.burstKey!];
      if (b != null && sp.burstVisible && bart != null) {
        ents.add((
          (sp.burstY + cy).toDouble(),
          () => renderSpriteFrame(canvas, bart.$1, bart.$2, b.spriteFrame,
              sp.burstX.toDouble(), sp.burstY.toDouble(), _gamePaint)
        ));
      }
    }
    ents.sort((a, b) => a.$1.compareTo(b.$1));
    for (final e in ents) {
      e.$2();
    }

    // The /skill12 effect layers — a FLAT overlay above every actor (queue key
    // 2000), layer 0 then 1; newest draws first so older effects paint on top
    // (f.i(Graphics), f.java:6100-6112).
    final fxArt = _npcArt['/skill12.sprite'];
    if (fxArt != null) {
      for (final layer in gameWorld.fxEffects) {
        for (var fi = layer.length - 1; fi >= 0; fi--) {
          final fe = layer[fi];
          renderSpriteFrame(canvas, fxArt.$1, fxArt.$2, fe.ap.spriteFrame,
              fe.x - cx, fe.y - cy, _gamePaint);
        }
      }
    }

    // The swing's /effect.sprite overlay, drawn over the player at its anchor.
    if (_attacking && _effectSheet != null && _effectPng != null) {
      renderSpriteFrame(canvas, _effectSheet!, _effectPng!,
          _effectAnim!.spriteFrame, gameWorld.player.px - cx,
          gameWorld.player.py - cy, _gamePaint);
    }

    _drawTeachHint(canvas, gameWorld.player.px - cx, gameWorld.player.py - cy);

    final hud = gameWorld.enemies.isEmpty
        ? 'wcww (${gameWorld.player.tileX},${gameWorld.player.tileY}) · Ур. ${started?.level ?? 1}'
        : 'враг HP ${gameWorld.enemies.first.hp}/${gameWorld.enemies.first.maxHp}';
    _hint.render(canvas, hud, Vector2(6, 6));
    _hint.render(canvas, 'пробел — удар · стрелки — идти', Vector2(6, _dh - 14));
  }

  /// `f.j(Graphics)` (f.java:6115-6136) — the become screen that REPLACES the
  /// world while Q is armed: full-screen black, then the hero's spritesheet
  /// region (0,0,46,22) at (feetX−23, feetY−22) as 22 cosine-waved rows. The
  /// sheet is the OLD skin before the ramp midpoint, the Erix skin after; at
  /// the midpoint the wave peaks at ±100 px — the shred-and-reassemble morph.
  /// No HUD, no actors, no map — dialogue paints over it later, as in paint.
  void _drawBecome(ui.Canvas canvas) {
    canvas.drawRect(const Rect.fromLTWH(0, 0, _dw, _dh),
        Paint()..color = const Color(0xFF000000));
    final sheet = becomeShowsNewSkin(gameWorld.becomeTimer)
        ? (_heroBecomePng ?? _heroPng)
        : _heroPng;
    if (sheet == null) return;
    final cx = gameWorld.camera.x.toDouble(), cy = gameWorld.camera.y.toDouble();
    drawBecomeWave(
        canvas,
        sheet,
        gameWorld.player.px - cx - 23,
        gameWorld.player.py - cy - 22,
        gameWorld.becomeTimer,
        _gamePaint);
  }

  /// The tutorial key hint — a 1:1 port of `f.e(int,int)` (f.java:6007), which
  /// is called with the player's SCREEN position (`f.a.o - a.d()`, `f.a.p - a.e()`).
  ///
  /// One icon per key still PENDING, so the arrows wink out one by one as the
  /// player presses them. `/key.png` is 88×22 = four 22×22 tiles laid out
  /// up(0) · left(22) · down(44) · right(66); fire and '0' use the animated
  /// `/ann.sprite` instead. MIDP anchors: 33 = BOTTOM|HCENTER, 17 = TOP|HCENTER.
  void _drawTeachHint(Canvas canvas, double px, double py) {
    final pending = gameWorld.teachKeys;
    final key = _keyPng;
    if (pending == null || key == null) return;

    void tile(double srcX, double dx, double dy, {required bool bottom}) {
      // anchor: HCENTER on x; BOTTOM (33) or TOP (17) on y.
      canvas.drawImageRect(
          key,
          Rect.fromLTWH(srcX, 0, 22, 22),
          Rect.fromLTWH(dx - 11, bottom ? dy - 22 : dy, 22, 22),
          _gamePaint);
    }

    for (var i = pending.length - 1; i >= 0; i--) {
      switch (pending[i]) {
        case Keys.mUp:
          tile(0, px, py - 40, bottom: true);
          break;
        case Keys.mLeft:
          tile(22, px - 35, py - 22, bottom: false);
          break;
        case Keys.mDown:
          tile(44, px, py + 10, bottom: false);
          break;
        case Keys.mRight:
          tile(66, px + 35, py - 22, bottom: false);
          break;
        case Keys.mFire:
        case 2: // the '0' key
          final sheet = _annSheet, img = _annPng, anim = _annAnim;
          if (sheet == null || img == null || anim == null) break;
          final want = pending[i] == Keys.mFire ? 0 : 1;
          if (anim.animIndex != want) anim.setAnim(want);
          renderSpriteFrame(
              canvas, sheet, img, anim.spriteFrame, px, py + 20, _gamePaint);
          break;
      }
    }
  }

  /// The hero, drawn from its own sprite (f.java `p()`: "/actor1.sprite").
  /// Falls back to a marker only if the sheet failed to load.
  void _drawPlayer(Canvas canvas, double x, double y) {
    final sheet = _heroSheet, anim = _heroAnim;
    // Swap to the Erix skin once the become ramp passes its midpoint (f.j:
    // n2 < s2/2 ? f.a.c.a : f.a.N) and while transformed (f.a.c.a = N).
    final png = (gameWorld.becomeShowForm && _heroBecomePng != null)
        ? _heroBecomePng
        : _heroPng;
    if (sheet != null && png != null && anim != null) {
      renderSpriteFrame(
          canvas, sheet, png, anim.spriteFrame, x, y, _gamePaint);
      // The sword, in lockstep with the body pose (same frame index, since
      // sword.sprite pairs 1:1 with actor1's frames); sword0_1 while transformed.
      final sword = _swordSheet, sa = _heroSwordAnim;
      // The sword tier follows its OWN flag: sword0_1 is attached only by the
      // become ramp's end block; playerChange(1) changes the body skin alone.
      final spng = (gameWorld.heroSwordBecome && _swordBecomePng != null)
          ? _swordBecomePng
          : _swordPng;
      if (sword != null && sa != null && spng != null) {
        if (sa.animIndex != anim.animIndex) sa.setAnim(anim.animIndex);
        sa.setFrame(anim.frame);
        renderSpriteFrame(canvas, sword, spng, sa.spriteFrame, x, y, _gamePaint);
      }
      // The THIRD lockstep sheet: aj.e(int) (aj.java:242-258) mirrors every
      // pose onto the sword AND the /effect.sprite overlay (37 anims each,
      // 1:1 with actor1) — this is the cast glow that plays OVER the sword
      // during the skill anims. Idle/walk anims reference empty frames and
      // draw nothing. A live swing drives _effectAnim itself (_stepAttack).
      final ef = _effectSheet, ea = _effectAnim, epng = _effectPng;
      if (!_attacking && ef != null && ea != null && epng != null) {
        if (anim.animIndex < ef.anims.length) {
          if (ea.animIndex != anim.animIndex) ea.setAnim(anim.animIndex);
          if (ef.anims[ea.animIndex].refs.isNotEmpty) {
            ea.setFrame(anim.frame);
            renderSpriteFrame(
                canvas, ef, epng, ea.spriteFrame, x, y, _gamePaint);
          }
        }
      }
      return;
    }
    final fill = Paint()..color = const Color(0xFFEBB24A);
    canvas.drawCircle(Offset(x, y - 8), 5, fill);
  }

  void _drawMenu(Canvas canvas, MenuModel m) {
    switch (m.state) {
      case 1:
        _title.render(canvas, 'Warcraft', Vector2(_dw / 2, 96),
            anchor: Anchor.center);
        _title.render(canvas, 'DOTA · Герои', Vector2(_dw / 2, 122),
            anchor: Anchor.center);
        _sub.render(canvas, 'нажмите любую клавишу', Vector2(_dw / 2, 210),
            anchor: Anchor.center);
        break;
      case 2:
        for (var i = 0; i < _items.length; i++) {
          final y = 120.0 + i * 30;
          final sel = i == m.selection;
          if (sel) {
            canvas.drawRRect(
                RRect.fromRectAndRadius(
                    Rect.fromLTWH(28, y - 4, 184, 26), const Radius.circular(5)),
                Paint()..color = const Color(0xFFEBB24A));
          }
          (sel ? _itemSel : _item).render(
              canvas, _items[i], Vector2(_dw / 2, y + 9),
              anchor: Anchor.center);
        }
        if (m.pendingUrl != null) {
          _hint.render(canvas, 'ссылка: ${m.pendingUrl}', Vector2(_dw / 2, 300),
              anchor: Anchor.center);
        }
        break;
      case 3:
        _sub.render(canvas, 'Выбор слота', Vector2(_dw / 2, 40),
            anchor: Anchor.center);
        for (var i = 0; i < m.slotCount; i++) {
          final y = 90.0 + i * 56;
          final sel = i == m.slotSelection;
          canvas.drawRRect(
              RRect.fromRectAndRadius(
                  Rect.fromLTWH(24, y, 192, 44), const Radius.circular(6)),
              Paint()
                ..color = sel ? const Color(0xFF2A2E38) : const Color(0xFF1C1F27));
          canvas.drawRRect(
              RRect.fromRectAndRadius(
                  Rect.fromLTWH(24, y, 192, 44), const Radius.circular(6)),
              Paint()
                ..color = sel ? const Color(0xFFEBB24A) : const Color(0xFF2C313B)
                ..style = PaintingStyle.stroke
                ..strokeWidth = 1.5);
          _item.render(canvas, m.slotText(i), Vector2(_dw / 2, y + 22),
              anchor: Anchor.center);
        }
        _hint.render(canvas, 'C — назад', Vector2(_dw / 2, 300),
            anchor: Anchor.center);
        break;
      case 4:
        _sub.render(canvas, _headings[m.selection] ?? 'Текст', Vector2(12, 24));
        _body.render(canvas, _wrap(m.text ?? '', 40), Vector2(12, 48));
        _hint.render(canvas, 'любая клавиша — назад', Vector2(_dw / 2, 300),
            anchor: Anchor.center);
        break;
      case 5:
        _item.render(canvas, 'Выйти из игры?', Vector2(_dw / 2, 130),
            anchor: Anchor.center);
        _sub.render(canvas, 'X — нет            C — да', Vector2(_dw / 2, 180),
            anchor: Anchor.center);
        break;
    }
  }

  static String _wrap(String raw, int width) {
    final s = raw.replaceAll('/n', '\n'); // scripts use "/n" as the newline marker
    final out = StringBuffer();
    var col = 0;
    for (final ch in s.split('')) {
      if (ch == '\n') {
        out.write('\n');
        col = 0;
        continue;
      }
      out.write(ch);
      if (++col >= width) {
        out.write('\n');
        col = 0;
      }
    }
    return out.toString();
  }
}

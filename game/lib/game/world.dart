import '../engine/camera.dart';
import '../engine/input.dart';
import '../engine/rng.dart';
import '../formats/db.dart';
import '../formats/sprite.dart';
import '../script/vm.dart';
import '../state/flags.dart';
import 'actor.dart';
import 'camera_fx.dart';
import 'combat.dart';
import 'effects.dart';
import 'enemy.dart';
import 'enemy_ai.dart';
import 'skill_effect.dart';
import 'sprite_renderer.dart';
import 'tile_map.dart';

/// The player actor. Pixel-positioned like every other actor (`f.java` drives
/// it through the same `al`/`x` route code as NPCs — see `setPlayerRoute`), so
/// tile coords are a view onto the pixel anchor, not the other way round.
class Player extends Actor {
  // Speed is the x.java:27-28 default n=o=6 — the SAME as NPCs. Do NOT set 4
  // here: aj.a(int)'s n=4/o=4 (aj.java:111-112) is the ENEMY loader (m=5,
  // reads enemy.db); the player is built by f.p() (f.java:6533-6542), which
  // sets only the 20×10 box + sprites and keeps the base-class 6. A slower
  // player desynced the wcww ambush: goblin 19's D4 parked before the U4
  // arrived and the hero climbed one tile up into him.
  Player() : super(-1, 0, 0, dir: Dir.up);

  // Inverse of spriteAnchorX/Y (`tileX*16+8`, `(tileY+1)*16`).
  int get tileX => ((x - kTile / 2) / kTile).round();
  set tileX(int v) => x = spriteAnchorX(v).toDouble();
  int get tileY => (y / kTile).round() - 1;
  set tileY(int v) => y = spriteAnchorY(v).toDouble();

  double get px => x;
  double get py => y;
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

  /// Cue only — `main_toCue`'s 3rd arg: the minimum elapsed ms before the
  /// FIRE key may skip it (af.java:576; 269 of 332 shipped calls pass 500).
  /// A cue with [durationMs] == 0 never auto-advances — key-skip only.
  final int minSkipMs;
  final List<String>? options;
  const Dialogue(this.text,
      {this.speakerId = 0,
      this.faceDir = 0,
      this.cue = false,
      this.durationMs = 0,
      this.minSkipMs = 0,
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
  final ScreenEffects fx = ScreenEffects();
  final Keys keys = Keys(); // ap — the MIDP key bitmask
  final JavaRandom combatRng = JavaRandom(0x5DEECE66D); // t.a — the gameplay stream
  final Flags flags = Flags();

  /// Script-spawned NPCs (`map_addNpc`), keyed by the script's own id.
  final List<Actor> npcs = [];
  Actor? npcById(int id) {
    for (final n in npcs) {
      if (n.id == id) return n;
    }
    return null;
  }

  // ---- enemies (M5) ----
  /// `f.b` — the enemy vector. Both the type- and handle-keyed lookups scan it
  /// BACKWARDS and take the first hit, so a duplicate type resolves to the most
  /// recently spawned one. Port that direction literally.
  final List<Enemy> enemies = [];

  /// `/gamedb/enemy.db`, injected by the controller once loaded (`aj.a(int)`
  /// caches it in a static). Null → `map_addEnemy` is a no-op.
  EnemyDb? enemyDb;

  bool enemiesVisible = true; // f.j — map_showEnemy/hideEnemy (GLOBAL)
  bool enemiesRun = true; // f.r — map_isEnemyRun (GLOBAL AI gate)
  bool isBackTown = false; // f.n — gates map_addEnemy entirely

  /// The player's combat stats (`f.p()` builds the player as an `aj`). Base
  /// from actor.db (attack 5, defence 0); **O1** — unequipped this deals 1/hit
  /// into an 80 HP goblin. The Sergeant Major's `map_wearEquip` before the
  /// fight is what fixes it (deferred to M5 step 13). Set by the controller.
  Combatant? playerCombat;

  // ---- map_getEnemyNum (the "wait until ≤ N enemies remain" gate) ----
  // f.java: getEnemyNum arms a SINGLE process-wide slot (h = ctx, t = target)
  // and suspends; `f.x()` resumes it when `enemies.length <= t`. The sentinel
  // t = -1 guards it (the handler clamps negatives to 0, so a script can never
  // arm -1). It ALWAYS resumes RC = 1 (h.b(true), a hardcoded 1) — there is no
  // h.b(false) anywhere, so the `if (RA == 0) goto` after every call site is
  // dead code. **Leaving RC stale here silently skips the sword's reward line.**
  ScriptContext? _enemyNumCtx;
  int _enemyNumTarget = -1;

  bool get waitingOnEnemyNum => _enemyNumTarget != -1;

  /// `map_getEnemyNum(n)` — arm the wait and suspend. Resumes for real from
  /// [pollEnemyNumWait]; the ≥1-frame minimum is inherent (the check only runs
  /// in the per-frame tick, never at dispatch).
  void armEnemyNumWait(int target, ScriptContext c) {
    _enemyNumTarget = target < 0 ? 0 : target;
    _enemyNumCtx = c;
    c.suspend();
  }

  /// `f.x()` — resume the armed wait once few enough enemies remain, with RC=1.
  void pollEnemyNumWait() {
    if (_enemyNumTarget != -1 && enemies.length <= _enemyNumTarget) {
      final c = _enemyNumCtx;
      _enemyNumCtx = null;
      _enemyNumTarget = -1;
      c?.reg(2).setInt(1); // h.b(true) — RC = 1, always
      c?.resume(); // h.a(true)
    }
  }

  int lastEnemyIndexByType(int typeId) {
    for (var i = enemies.length - 1; i >= 0; i--) {
      if (enemies[i].type.id == typeId) return i;
    }
    return -1;
  }

  Enemy? enemyByType(int typeId) {
    final i = lastEnemyIndexByType(typeId);
    return i < 0 ? null : enemies[i];
  }

  Enemy? enemyByHandle(int handle) {
    for (var i = enemies.length - 1; i >= 0; i--) {
      if (enemies[i].handle == handle) return enemies[i];
    }
    return null;
  }

  /// All actors that walk on the 80 ms frame — NPCs plus the player, since
  /// `setPlayerRoute` drives the player through the very same route code.
  Iterable<Actor> get _walkers => [player, ...npcs];

  /// True while any actor still has route legs to walk — i.e. the cutscene can
  /// still make progress even if the VM itself is suspended on that walk.
  bool get anyWalking => _walkers.any((a) => a.walking);

  /// One 80 ms frame of every actor's route (`al.f()`). A route that was
  /// blocking its script resumes it here.
  void stepRoutes() {
    for (final a in _walkers) {
      // NPCs collide with the player (they stop a tile short); the player is
      // script-driven and walks freely, so it gets no blocker (al vs aj).
      final resumed = a.step(identical(a, player) ? null : player);
      if (resumed != null) {
        resumed.resume();
        if (identical(a, player)) control = _controlAfterRoute;
      }
    }
  }

  // setPlayerRoute takes control away (f.java: `a = false`); the script turns
  // it back on with map_setControl, so restore to whatever it had asked for.
  bool _controlAfterRoute = false;

  // ---- map_setTeachKey (the tutorial gate, f.java:1856 + :657) ----
  /// `f.d` — the taught key masks still waiting to be pressed. Null = no teach.
  List<int>? teachKeys;
  ScriptContext? _teachCtx; // f.this.d — the blocked script
  bool teachAll = false; // f.this.h — require EVERY key, not just one
  bool _controlBeforeTeach = false; // f.this.g

  bool get teaching => teachKeys != null;

  /// `f.java:1860-1861` — stash control, then ENABLE it: the tutorial needs the
  /// player able to move. (setPlayerRoute does the opposite.)
  void beginTeach(ScriptContext c) {
    _controlBeforeTeach = control;
    control = true;
    _teachCtx = c;
  }

  /// `f.java:657-683`. Reads the mask with **peek**, never consume — the teach
  /// check is `(ap.a & n4) == 0`, not `ap.b(n4)`.
  void tickTeach(Keys keys) {
    final list = teachKeys;
    if (list == null) return;
    for (var i = list.length - 1; i >= 0; i--) {
      if (!keys.peek(list[i])) continue;
      if (teachAll) {
        list.removeAt(i); // tick this key off and keep waiting for the rest
        break;
      }
      // Any-one-key mode: resume AND restore control + free the hint art.
      _endTeach(restoreControl: true);
      return;
    }
    // All taught keys pressed. NOTE the asymmetry — the engine resumes here but
    // does NOT restore control or free the hint (only the any-key branch does).
    // Faithful; do not "fix" (see PORTING_NOTES P23).
    if (teachAll && list.isEmpty) _endTeach(restoreControl: false);
  }

  void _endTeach({required bool restoreControl}) {
    teachKeys = null;
    if (restoreControl) control = _controlBeforeTeach;
    final c = _teachCtx;
    _teachCtx = null;
    c?.resume();
  }

  bool control = false;
  List<String> lore = const [];
  String? mapName; // map_showMapName

  // ---- skills + effect entities (ao / f.a(IILx;I)V — M6-C) ----
  /// `/gamedb/skill.db`, injected by the controller (null → skills no-op).
  DbTable? skillDb;

  /// Resolves a sprite base path ("/skill7") to its loaded sheet; injected by
  /// the controller (assets) / tests (files). Null → skill visuals no-op.
  SpriteSheet? Function(String base)? skillSheets;

  /// `f.m` — the active-skill tick list (`f.C()` runs each per frame).
  final List<SkillPlayer> skills = [];

  /// `f.a:[Vector` — the two effect layers. Layer 1 is only used by the
  /// skill-hit path (ea2); every scripted effect is layer 0.
  final List<List<FxEffect>> fxEffects = [[], []];

  // The player-cast slot (static f.a:Lao) + aj.g — the cast-phase counter.
  SkillPlayer? _playerCast;
  int _castG = 0;

  /// True while any skill is live (incl. an armed, not-yet-released player
  /// cast) — the diag/tests' "the intro is actually playing" probe.
  bool get anySkillActive => skills.isNotEmpty || _playerCast != null;

  /// `map_playSkill(skillId)` (f.java:1924-1929): pose the player (l(3) +
  /// the facing's cast anim) and ARM the skill — it starts ticking only when
  /// the cast anim completes a cycle (aj.k()). The whole placement runs NOW,
  /// so the copies snapshot the cast-time position.
  void playSkill(int skillId) {
    final def = SkillDef.load(skillDb, skillId, facing: player.dir);
    if (def == null) return;
    _playerCast = _makeSkill(def, player);
    _castG = def.time == 0 ? 0 : 4; // player.g = (ao.c==0) ? 0 : 4
    _playerCastPose();
    player.casting = true;
    player.onCastCycle = _onPlayerCastCycle;
  }

  /// `map_npcPlaySkill(npcId, skillId)` (f.java:1949-1959): NO pose is set on
  /// the NPC (scripts cartoon the caster themselves) and the skill enqueues
  /// IMMEDIATELY — Dracula's storm starts the same frame.
  void npcPlaySkill(int npcId, int skillId) {
    final n = npcById(npcId);
    if (n == null) return; // "normalNpcVector id null:" — a logged no-op
    final def = SkillDef.load(skillDb, skillId, facing: n.dir);
    if (def == null) return;
    skills.add(_makeSkill(def, n));
  }

  SkillPlayer _makeSkill(SkillDef def, Actor caster) => SkillPlayer(def, caster,
      camera: camera,
      fx: fx,
      rng: combatRng,
      sheets: skillSheets,
      enemies: enemies,
      enemiesVisible: enemiesVisible)
    ..init();

  /// aj.k()'s cast anims by facing `j`: dir 1(D)→28+g, 0(U)→30+g, 2(L)→29+g,
  /// 3(R)→31+g — anims 28-31 for g=0, 32-35 for the channelled g=4.
  void _playerCastPose() {
    const base = [30, 28, 29, 31]; // index = Dir.up/down/left/right
    player.setAction(base[player.dir] + _castG);
  }

  /// The g-phase machine of `aj.k()` (fires once per completed cast-anim
  /// cycle): g==0 → release + switch to the hold pose; g==1 → back to stand;
  /// g==4 → release, stay posed until the skill's finish restores us (f.C()).
  void _onPlayerCastCycle() {
    final sp = _playerCast;
    if (sp == null) {
      player.casting = false;
      return;
    }
    if (_castG == 0) {
      skills.add(sp);
      const hold = [14, 8, 11, 17]; // aj.k() g==0 hold anims, Dir-indexed
      player.setAction(hold[player.dir]);
    } else if (_castG == 1) {
      player.casting = false;
      player.clearAction(); // a(true) — back to the facing's stand
    } else if (_castG != 4) {
      return; // g >= 5 — the channel holds; nothing more to do
    } else {
      skills.add(sp); // g==4: release, keep the cast anim looping
    }
    _castG++;
  }

  /// `f.C()` — tick every live skill; a finished player cast releases the
  /// caster from the pose (caster.k==3 → a(true)) and frees the slot.
  void tickSkills() {
    // Reap an orphaned pending cast: if a script (or a held key) re-posed the
    // player away from the cast's action pose before its first anim cycle,
    // onCastCycle can never fire and the armed SkillPlayer never enters
    // [skills]. The original has no such leak because its cast state IS the
    // single `k` variable the re-pose overwrites — our parallel `casting`
    // flag has to be swept, or it sticks true (disabling free-roam walking)
    // and `anySkillActive` never clears.
    final pending = _playerCast;
    if (pending != null &&
        !skills.contains(pending) &&
        (!player.casting || player.animMode != AnimMode.action)) {
      player.casting = false;
      _playerCast = null;
    }
    for (final s in skills) {
      s.tick();
    }
    skills.removeWhere((s) {
      if (s.active) return false;
      if (identical(s, _playerCast)) {
        if (player.casting) {
          player.casting = false;
          player.clearAction();
        }
        _playerCast = null;
      }
      return true;
    });
  }

  /// `f.a(int layer, int anim, x target, int loops)` (f.java:3619-3637) — the
  /// effect spawner behind map_addNpcEffect / the skill-hit ea1/ea2 path.
  /// Layer 0 anchors at (o, p − curFrameH/2); layer 1 at (+5, +10) from that.
  /// The anim is a `/skill12` anim index; -1 spawns nothing.
  void spawnActorEffect(int layer, int anim, Actor target, int loops) =>
      spawnEffectAt(
          layer,
          anim,
          target.x.round() + (layer == 0 ? 0 : 5),
          target.y.round() - target.curFrameH ~/ 2 + (layer == 0 ? 0 : 10),
          loops);

  /// The coordinate form (combat hit sparks pass the victim's mid-body).
  void spawnEffectAt(int layer, int anim, int x, int y, int loops) {
    if (anim == -1) return;
    final sheet = skillSheets?.call('/skill12');
    if (sheet == null || anim < 0 || anim >= sheet.anims.length) return;
    fxEffects[layer].add(FxEffect(x, y, AnimPlayer(sheet, anim: anim), loops));
  }

  /// The effect half of the frame tick (f.java:3071-3081): advance each `ac`
  /// clone; `ac.c()` trips once per completed cycle — the loop count hits 0 →
  /// removed BEFORE that frame draws. Iterated backwards, like the vector scan.
  void tickEffects() {
    for (final layer in fxEffects) {
      for (var i = layer.length - 1; i >= 0; i--) {
        final e = layer[i];
        e.ap.step(80);
        if (e.ap.loopComplete() && --e.loops <= 0) layer.removeAt(i);
      }
    }
  }

  // ---- become / transformation (f.P/Q/S driver, f.j(Graphics)) ----
  // Alex → the dark "Erix" form. setBecome arms it (Q), beginBecome starts a
  // ~4.9 s BLOCKING ramp (P, S += 75/frame to > 4500) then flips the hero to
  // the become skin (actor1_p0) + sword0_1; playerChange(0) reverts to Alex.
  bool becomeArmed = false; // f.Q
  bool becoming = false; // f.P
  int becomeTimer = 0; // f.S
  ScriptContext? _becomeCtx; // f.e — the script blocked on beginBecome
  bool heroBecome = false; // the hero currently wears the Erix skin

  /// The in-world Erix skin, post-ramp. During the ramp itself the renderer
  /// is on the become SCREEN (become_fx.dart picks its sheet from the timer
  /// via becomeShowsNewSkin), so _drawPlayer can never see [becomeArmed] —
  /// the old `(becomeArmed && becomeTimer >= 2000)` disjunct was dead code
  /// left over from the deleted dim-veil renderer.
  bool get becomeShowForm => heroBecome;

  /// `map_setBecome`: prime the transform (the prologue passes empty sprite
  /// names, so there is no custom become sprite — the skin swap does the work).
  void armBecome() => becomeArmed = true;

  /// `map_beginBecome`: start the ramp and suspend the script until it lands.
  void beginBecome(ScriptContext c) {
    becoming = true;
    _becomeCtx = c;
    c.suspend();
  }

  /// `sword0_1` attached — set ONLY by the ramp's end block; `playerChange(1)`
  /// commits the body skin alone (the original's true-branch never touches the
  /// sword; only playerChange(0) re-attaches sword2_0).
  bool heroSwordBecome = false;

  /// One 80 ms frame of `f.j`: advance the ramp; at the end resume the script
  /// and commit the skin swap (f.a.c.a = N) + attach sword0_1. (The bytecode's
  /// save/e(8)/restore around the attach is the PLAYER'S ANIM INDEX — aj.d()
  /// = ac.e:S — being re-synced onto the fresh sword ac, NOT a camera speed;
  /// our lockstep _drawPlayer makes that resync implicit.)
  void tickBecome() {
    if (!becomeArmed) return;
    if (becoming) becomeTimer += 75; // f.P: S += 75
    if (becomeTimer > 4500) {
      // f.j: S >= 4000 && S > 4500
      final c = _becomeCtx;
      _becomeCtx = null;
      becomeArmed = false;
      becoming = false;
      becomeTimer = 0;
      heroBecome = true; // f.a.c.a = f.a.N
      heroSwordBecome = true; // a.a(j.a("/sword.sprite","sword0_1"))
      c?.resume(); // this.e.a(true)
    }
  }

  /// `map_playerChange(bl)`: bl=1 → the become BODY skin only (the sword is
  /// untouched); bl=0 → revert to Alex AND re-attach sword2_0.
  void playerChange(bool become) {
    heroBecome = become;
    if (!become) heroSwordBecome = false; // only the false branch swaps swords
  }

  // Active cutscene dialogue + the suspended VM context waiting on it.
  Dialogue? dialogue;
  ScriptContext? _dlgCtx;
  int lastSelect = 0; // result of the last main_toSelectSay
  double _cueElapsed = 0; // seconds since the cue appeared
  bool get dialogueActive => dialogue != null;

  // Intents the VM sets that the async controller acts on.
  String? pendingMapPath; // map_loadMap
  String? mapScriptPath; // temp_loadMapScript — the map cutscene to run
  String? pendingScript; // temp_toScript

  /// Called by the controller once a [TileMap] has loaded for [pendingMapPath].
  /// Installs the loader defaults: whole-map bounds + `f.o()`'s instant
  /// recenter on the player in actor mode.
  void onMapLoaded(TileMap m) {
    map = m;
    mapCols = m.descriptor.cols;
    mapRows = m.descriptor.rows;
    fx.resetPerMap(); // f.E()/F(): sun/letterbox/flash are per-map state
    camera
      ..mapPxW = mapCols * kTile
      ..mapPxH = mapRows * kTile
      ..setBoundsPx(0, 0, mapCols * kTile, mapRows * kTile)
      ..snapToPlayer(player);
  }

  // ---- free-roam walking (M3's tile-teleport movePlayer replaced) ----
  // The original walks PIXELS: f.e()'s held-key branches (f.java:736-763) set
  // facing + state l(1) each frame; al.e() state 1 (al.java:~205-240) then
  // steps speed px along the facing via f.a(x,dx,dy,false) — substepped moves
  // with tile probes (f.b/f.c), NPC-box probes, snap-to-edge, and a corner
  // SLIDE: a blocked axis with one clear corner sidesteps perpendicular,
  // playing the slide direction's walk anim.

  /// `f.f[4]` — the last blocker's edges: [0] top-1 / maxY-1, [1] bottom /
  /// minY, [2] left / maxX, [3] right / minX (tile, actor and bounds records
  /// all use this layout; the mover snaps against `f[axis^1]`).
  final List<int> _wallEdges = [0, 0, 0, 0];

  /// One 80 ms frame of held-key walking. Key priority is the original's
  /// else-if order: LEFT, RIGHT, UP, DOWN (f.java:736-754; FIRE is handled by
  /// the controller). Returns true while a direction key drives the player.
  bool stepPlayerWalk() {
    final p = player;
    // NB: no `teaching` gate — map_setTeachKey ENABLES control precisely so
    // the player can practise the movement keys. Only a BLOCKING dialogue
    // freezes input — a non-blocking cue (main_toCue with blockFlag != 0)
    // leaves the VM running and the original keeps walking under it.
    if (!control ||
        _dlgCtx != null ||
        p.walking) {
      // a scripted route owns the actor (state 30)
      p.manualWalk = false;
      return false;
    }
    if (keys.peek(Keys.mLeft)) {
      p.dir = Dir.left;
    } else if (keys.peek(Keys.mRight)) {
      p.dir = Dir.right;
    } else if (keys.peek(Keys.mUp)) {
      p.dir = Dir.up;
    } else if (keys.peek(Keys.mDown)) {
      p.dir = Dir.down;
    } else {
      p.manualWalk = false; // f.f(): a.a(false) — back to stand
      return false;
    }
    // f.g()'s input gate (bytecode): return when HP<=0, k==3 (cast wind-up),
    // k==4 (hurt) or k==7 (level-up) — so a held key must NOT cancel a cast.
    // States 0/1/2/10 are NOT gated: a frozen cartoon pose IS overridden by
    // l(1). (Orphaned pending casts are still reaped by [tickSkills].)
    if (p.casting) {
      p.manualWalk = false;
      return false;
    }
    if (p.animMode != AnimMode.follow) p.clearAction();
    p.manualWalk = true;
    _walkStep(p);
    return true;
  }

  /// `al.e()` state 1: the axis step, then the corner slide when blocked with
  /// a usable hint. Walk anims: D4 L5 U6 R7 (stand + 4).
  void _walkStep(Actor a) {
    switch (a.dir) {
      case Dir.up: // case 0: move -y; slide left(2)/right(3)
      case Dir.down: // case 1: move +y; e(l==2 ? 5 : 7)
        _movePixel(a, 0, a.dir == Dir.up ? -a.speedY : a.speedY);
        if (!a.movedClear && a.slideHint != -1) {
          a.slideAnim = a.slideHint == 2 ? 5 : 7;
          _movePixel(a, a.slideHint == 2 ? -a.speedX : a.speedX, 0);
        }
        break;
      case Dir.left: // case 2: move -x; slide up(0)/down(1): e(!l ? 6 : 4)
      case Dir.right: // case 3: move +x
        _movePixel(a, a.dir == Dir.left ? -a.speedX : a.speedX, 0);
        if (!a.movedClear && a.slideHint != -1) {
          a.slideAnim = a.slideHint == 0 ? 6 : 4;
          _movePixel(a, 0, a.slideHint == 0 ? -a.speedY : a.speedY);
        }
        break;
    }
  }

  /// `f.a(x x2, int dx, int dy, boolean)` (f.java:884-1005) — the pixel move.
  /// Substeps of `max(remaining, 4)` px; each substep probes NPC boxes (the
  /// original blocks the player on vector `a` = the NPC vector — NOT on
  /// enemies, f.java:533 tests those only for enemy movers) and the map
  /// (X: 2 probes at the leading edge's top + feet corners; Y: 3 probes at
  /// left/center/right of the leading edge). A block snaps flush against the
  /// recorded edge and leaves the slide hint in [Actor.slideHint].
  void _movePixel(Actor e, int dx, int dy) {
    var sx = e.x.round(), sy = e.y.round();
    final w = e.collW, h = e.collH;
    final halfW = w ~/ 2;
    final top = sy - h; // s8 — fixed at entry, exactly like the original
    e.movedClear = true;
    if (dx != 0) {
      var done = 0;
      while (done < dx.abs()) {
        final step = (dx.abs() - done) < 4 ? 4 : (dx.abs() - done);
        final neg = dx <= 0;
        if (!_npcsClear(e, sx - halfW + (neg ? -step : step), top, w, h)) {
          sx = _wallEdges[neg ? 3 : 2] + (neg ? halfW : -halfW);
          e.movedClear = false;
          e.slideHint = -1;
          break;
        }
        final leadX = sx + (neg ? -(step + halfW) : step + halfW);
        final topOk = _tileWalkable(leadX, top);
        final feetOk = _tileWalkable(leadX, sy);
        if (!topOk || !feetOk) {
          sx = _wallEdges[neg ? 3 : 2] + (neg ? halfW : -halfW);
          e.movedClear = false;
          // l = topClear ? 0 (slide up) : feetClear ? 1 (slide down) : -1
          e.slideHint = topOk ? 0 : (feetOk ? 1 : -1);
          break;
        }
        sx += neg ? -step : step;
        done += step;
      }
    }
    if (dy != 0) {
      var done = 0;
      while (done < dy.abs()) {
        final step = (dy.abs() - done) < 4 ? 4 : (dy.abs() - done);
        final neg = dy <= 0;
        if (!_npcsClear(e, sx - halfW, top + (neg ? -step : step), w, h)) {
          sy = _wallEdges[neg ? 1 : 0] + (neg ? h : 0);
          e.movedClear = false;
          e.slideHint = -1;
          break;
        }
        final leadY = neg ? top - step : sy + step;
        final leftOk = _tileWalkable(sx - halfW, leadY);
        final centerOk = _tileWalkable(sx, leadY);
        final rightOk = _tileWalkable(sx + halfW - 1, leadY);
        if (!leftOk || !centerOk || !rightOk) {
          sy = _wallEdges[neg ? 1 : 0] + (neg ? h : 0);
          e.movedClear = false;
          // l = left&center clear ? 2 (slide left) : right&center ? 3 : -1
          e.slideHint = leftOk && centerOk ? 2 : (rightOk && centerOk ? 3 : -1);
          break;
        }
        sy += neg ? -step : step;
        done += step;
      }
    }
    e.x = sx.toDouble();
    e.y = sy.toDouble();
  }

  /// `f.b(x,y)` + `f.c(col,row)`: map bounds, then every layer's tile attr
  /// (`ai.a()` — first BSET byte != 0 = walkable). Records the blocker's
  /// edges. Without a map (headless tests) everything inside is walkable.
  bool _tileWalkable(int px, int py) {
    final wPx = mapCols * kTile, hPx = mapRows * kTile;
    if (wPx > 0 && (px < 0 || px >= wPx || py < 0 || py >= hPx)) {
      _wallEdges[0] = hPx - 1;
      _wallEdges[1] = 0;
      _wallEdges[2] = wPx;
      _wallEdges[3] = 0;
      return false;
    }
    final m = map;
    if (m == null || m.layers.isEmpty) return true;
    final col = px ~/ kTile, row = py ~/ kTile;
    if (m.cellWalkable(col, row)) return true;
    _wallEdges[0] = row * kTile - 1; // f.c: the blocked TILE's edges
    _wallEdges[1] = (row + 1) * kTile;
    _wallEdges[2] = col * kTile;
    _wallEdges[3] = (col + 1) * kTile;
    return false;
  }

  /// The NPC-vector half of `f.a(int,int,int,int,int)` (f.java:570-593):
  /// AABB vs each live NPC's box; a hit records PADDED edges (top-3,
  /// bottom+2, left-1, right+2 — f.java:586-589) and blocks.
  bool _npcsClear(Actor mover, int x, int y, int w, int h) {
    // f.a(IIIII): the vectors scan BACKWARD (`for (i = size-1; i >= 0; --i)`)
    // — with two overlapping blockers the LAST-added one's edges win.
    for (var i = npcs.length - 1; i >= 0; i--) {
      final n = npcs[i];
      if (identical(n, mover) || !n.alive) continue;
      if (n.hasTransform && n.transform == 0) continue; // x2.h && y==0 skip
      if (!_blockEdges(n.x.round(), n.y.round(), n.collW, n.collH, x, y, w, h)) {
        return false;
      }
    }
    // A kind-3 mover (the player, f.p(): aj.a() puts m=3) is ALSO blocked by
    // the enemy vector whenever f.j (enemiesVisible) — skipping dying (k==5),
    // emerging (k==6) and dead (b!=0) enemies (f_bytecode a(IIIII)).
    if (enemiesVisible) {
      for (var i = enemies.length - 1; i >= 0; i--) {
        final en = enemies[i];
        if (en.hp <= 0 ||
            en.state == EnemyState.die ||
            en.state == EnemyState.emerge) {
          continue;
        }
        if (!_blockEdges(
            en.x.round(), en.y.round(), en.boxW, en.boxH, x, y, w, h)) {
          return false;
        }
      }
    }
    return true;
  }

  /// One blocker test: false + padded edge record on overlap (f.java:586-589).
  bool _blockEdges(
      int bx, int by, int bw, int bh, int x, int y, int w, int h) {
    if (!aabbOverlap(x, y, w, h, bx - bw ~/ 2, by - bh, bw, bh)) return true;
    _wallEdges[0] = by - bh - 3;
    _wallEdges[1] = by + 2;
    _wallEdges[2] = bx - bw ~/ 2 - 1;
    _wallEdges[3] = bx + bw ~/ 2 + 2;
    return false;
  }

  /// One 80 ms frame of the camera + screen effects, in the original's order
  /// (`af.e()`: the VM steps first, then `f.d()` → `f.e()` → `f.y()`), so a
  /// context resumed by an arrival runs on the NEXT frame — as in the engine.
  /// Do NOT re-install bounds here: scripts own them via `map_setCamera`.
  void stepFrame() {
    tickTeach(keys); // the engine checks taught keys in its input phase
    tickBecome(); // f.j: the transformation ramp (resumes the blocked script)
    stepCombat(); // enemies think, act, and die
    tickSkills(); // f.C(): the ao skill players
    tickEffects(); // then the /skill12 effect layers (f.java:3071-3081)
    final camResumed = camera.step();
    fx.tickTremor(camera); // writes camera.y raw, after the clamps, on purpose
    final bsResumed = fx.tickBlackScreen();
    fx.tickFlash();
    npcs.removeWhere((n) => n.reapable); // f.z()
    camResumed?.resume();
    bsResumed?.resume();
    keys.endFrame(); // release synthesized (touch) taps
  }

  /// One frame of the enemy side of `f.d()`/`f.B()` (M5): i-frames, the melee
  /// brain (gated by the global `enemiesRun`), the per-state anim progression,
  /// and corpse reaping. The player→enemy hit scan is driven by the render
  /// layer (it needs the live effect/body frames); this handles everything else.
  void stepCombat() {
    pollEnemyNumWait(); // f.x(): resume a script waiting on the enemy count
    if (enemies.isEmpty) return;
    final target = AiTarget(player.x, player.y);
    for (final e in enemies) {
      e.tickIframes(); // aj.e(): decrement i-frames, refresh canBeHit
      if (enemiesRun) {
        // Surround slots (f.d): one per living enemy, capped at the 4 around the
        // player. For M5's 2 goblins this is slot 0 (above) and 1 (below).
        final slot = _surroundSlot(enemies.indexOf(e).clamp(0, 3));
        runMeleeAi(e, e.type.aiSub, slot.$1, slot.$2, target, combatRng);
      }
      tickEnemyState(e); // attack/hurt/die anim progression
    }
    enemies.removeWhere((e) => e.reapableCorpse);
  }

  /// `f.d()` surround slots around the player: above / below / left / right.
  (double, double) _surroundSlot(int i) {
    switch (i) {
      case 0:
        return (player.x, player.y - 24);
      case 1:
        return (player.x, player.y + 24);
      case 2:
        return (player.x - 30, player.y);
      default:
        return (player.x + 30, player.y);
    }
  }

  // ---- cutscene dialogue (M4a) ----

  /// Show [d] and suspend the VM context [c] (null for a non-blocking cue) until
  /// the player advances or the cue times out.
  void beginDialogue(Dialogue d, ScriptContext? c) {
    dialogue = d;
    _dlgCtx = c;
    _cueElapsed = 0;
    c?.suspend();
  }

  /// Advance a tap-to-continue line (ignored while a choice is pending).
  /// A CUE only skips once its minimum time has elapsed (af.java:576:
  /// `now - a >= j && ap.b(FIRE)`).
  void advanceDialogue() {
    final d = dialogue;
    if (d == null || d.options != null) return;
    if (d.cue && _cueElapsed * 1000 < d.minSkipMs) return;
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
  /// A cue with durationMs == 0 never auto-advances (key-skip only).
  void tickCutscene(double dt) {
    final d = dialogue;
    if (d != null && d.cue) {
      _cueElapsed += dt;
      if (_dlgCtx != null &&
          d.durationMs > 0 &&
          _cueElapsed * 1000 >= d.durationMs) {
        _resumeDialogue();
      }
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
  // setPlayerTo(tileX, tileY, noRecenter) — the 3rd arg is a BOOLEAN "skip
  // the instant camera recenter (f.o())", NOT a facing (facing is never
  // touched; ~40 shipped calls pass 0 = recenter, one passes 1).
  e.on('map_setPlayerTo', (c, a) {
    w.player.tileX = a[0].i;
    w.player.tileY = a[1].i;
    if (a[2].i == 0) w.camera.snapToPlayer(w.player); // f.o()
  });
  // setPlayerDir(dir) — f.java:2561-2563: sets the facing AND calls a(true),
  // the force-stand. A dir change ENDS whatever pose the player holds (this
  // is how Erix rises from the death pose at wcww op 565).
  e.on('map_setPlayerDir', (c, a) {
    w.player.dir = a[0].i;
    w.player.forceStand();
  });
  // setControl is ALSO a camera command: f.java's setControl(1) re-attaches the
  // camera to the player (`this.a((x)a, i2, false)`) — that is how the camera is
  // handed back after a cutscene pan, 103× across the game. setControl(0) only
  // clears the flag and leaves the camera where the script pointed it.
  e.on('map_setControl', (c, a) {
    w.control = a[0].i == 1;
    if (w.control) aimCamera(w, w.player, c, false);
  });
  e.on('temp_loadMapScript', (c, a) => w.mapScriptPath = a[0].s); // Tier-0: stubbed
  e.on('temp_toScript', (c, a) => w.pendingScript = a[0].s);

  // Progression flags.
  e.on('event_setLabel', (c, a) => w.flags.setLabel(a[0].i, a[1].i));
  e.on('event_getLabel', (c, a) => c.reg(2).setInt(w.flags.getLabel(a[0].i)));

  // ---- NPCs + routes (M4b) ----
  // Arg orders are read off f.java's pops (which run in REVERSE push order) and
  // confirmed against the real bytecode in reverse/scripts/map/*.txt.

  // addNpc(id, sprite, png, label, tileX, tileY, dir) — f.java "addNpc":
  // R = tileX*16+8, S = (tileY+1)*16, s = id, j = dir, c = j.a(sprite, png).
  e.on('map_addNpc', (c, a) {
    w.npcs.removeWhere((n) => n.id == a[0].i); // re-adding an id replaces it
    w.npcs.add(Actor.atTile(a[0].i, a[4].i, a[5].i,
        dir: a[6].i, spritePath: a[1].s, pngPath: a[2].s, label: a[3].s));
  });
  e.on('map_removeNpc', (c, a) => w.npcs.removeWhere((n) => n.id == a[0].i));
  e.on('map_setNpcAlive', (c, a) => w.npcById(a[0].i)?.alive = a[1].i == 1);
  // setNpcDir(id, dir) — f.java:2551-2560: j = dir + a(true). The stand-up
  // matters: the ambush goblins STOP their attack cartoons the moment the
  // script turns them to face Alex's body (wcww ops 538-547).
  e.on('map_setNpcDir', (c, a) {
    final n = w.npcById(a[0].i);
    if (n == null) return;
    n.dir = a[1].i;
    n.forceStand();
  });
  e.on('map_setNpcSite', (c, a) {
    final n = w.npcById(a[0].i);
    if (n == null) return;
    n.x = spriteAnchorX(a[1].i).toDouble();
    n.y = spriteAnchorY(a[2].i).toDouble();
  });
  // setNpcSpeed(speedX, speedY, id) — id pops first, then al's "setSpeed"
  // pops o (y) then n (x).
  e.on('map_setNpcSpeed', (c, a) {
    final n = w.npcById(a[2].i);
    if (n == null) return;
    n.speedX = a[0].i;
    n.speedY = a[1].i;
  });
  // setNpcRoute(route, block, walkFlag, id) — id is LAST here (f.java pops it
  // first, then hands the rest to al.a(i,"setRoute")). block=1 suspends the
  // script until the walk lands; walkFlag=0 = the back-step mode (al.a:Z).
  e.on('map_setNpcRoute', (c, a) => w.npcById(a[3].i)?.setRoute(a[0].s,
      block: a[1].i == 1, walkAnim: a[2].i == 1, ctx: c));
  // setPlayerRoute(route, block, walkFlag) — same, no id; f.java also drops
  // control (`a = false`) and stashes the old value to restore on arrival.
  e.on('map_setPlayerRoute', (c, a) {
    w._controlAfterRoute = w.control;
    w.control = false;
    w.player
        .setRoute(a[0].s, block: a[1].i == 1, walkAnim: a[2].i == 1, ctx: c);
  });

  // Commands other start.s branches touch — harmless no-ops for Tier-0.
  e.on('map_addMission', (c, a) {});
  e.on('map_setMissionLabel', (c, a) {});
  e.on('map_setTouchName', (c, a) {});
  e.on('main_gainProp', (c, a) {});
}

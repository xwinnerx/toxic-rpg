import '../engine/camera.dart';
import '../script/vm.dart';
import 'sprite_renderer.dart';

/// Facing codes — read off `al.f()`'s route logic, which assigns `this.j`
/// per direction letter: `'U' → 0`, `'D' → 1`, `'L' → 2`, `'R' → 3`
/// (CFR renders the first two as `(ac)false` / `(ac)true`).
class Dir {
  static const int up = 0, down = 1, left = 2, right = 3;
}

/// Which of `al.e()`'s per-frame anim behaviours an actor is in.
enum AnimMode {
  /// x.k==0 default: stand/walk anim follows facing + motion (animIndex).
  follow,

  /// setNpcAction/setPlayerAction: hold one anim (e(n); l(0), saunter off).
  action,

  /// setNpcCartoon/setPlayerCartoon: the state-10 repeating-gesture machine.
  cartoon,
}

/// A map actor — the port of `al` (NPC) plus the movement half of its base `x`.
///
/// Position is in **map pixels**, bottom-centre anchored: `addNpc` places an
/// actor at `R = tileX*16 + 8`, `S = (tileY+1)*16` (f.java "addNpc"), the same
/// anchor `spriteAnchorX/Y` already encode.
///
/// Routes are strings of `<dir><count>` pairs, e.g. `"U6R3U1"` = up 6 tiles,
/// right 3, up 1 (`al.f()` reads `charAt(0)`/`charAt(1)` per step, so a count
/// is a single digit 0–9). A count of **0 means "just turn to face"**, not a
/// move. `al.f()` is a two-state machine ticked once per 80 ms frame:
///   * state 1 — take the next step: set the pixel target, go to state 2
///     (or, at the end of the list, restore facing and RESUME the script that
///     was blocked on the walk);
///   * state 2 — advance x toward `t` by `n` and y toward `u` by `o`
///     (both default **6 px/frame**, `x.java`); on arrival step++ → state 1.
class Actor implements CameraTarget {
  final int id;
  @override
  double x;
  @override
  double y; // x.o / x.p — pixel pos
  int dir;

  /// `x.n` / `x.o` — per-axis speed in px/frame; the engine defaults both to 6.
  int speedX = 6, speedY = 6;

  // ---- free-roam walking (f.e() held keys + al.e() state 1 + f.a(x,dx,dy)) --
  /// True while a direction key drives the actor this frame — picks the walk
  /// anims in follow mode exactly like a route step does.
  bool manualWalk = false;

  /// The corner-slide's own walk anim for THIS frame (al.e state 1 plays the
  /// slide direction's anim, not the facing's); -1 = none. Consumed once.
  int slideAnim = -1;

  /// `x.f` — the last pixel move completed unblocked.
  bool movedClear = true;

  /// `x.l` — the wall-slide hint from the last blocked move: -1 hard block,
  /// 0/1 slide up/down (from an X move), 2/3 slide left/right (from a Y move).
  /// The ctor inits it to **-1** (x_bytecode: `iconst_m1; putfield l:B`).
  int slideHint = -1;

  /// `x.q` / `x.r` — the collision box: width `q`, height `r`, anchored
  /// x-centred and bottom-up as `(posX - q/2, posY - r, q, r)` (f.a(x,x)).
  /// map_addNpc stamps every NPC (and f.p() the player) with 20×10.
  int collW = 20, collH = 10;

  /// `al.m:Z` — the SAUNTER/patrol enable, **default FALSE** (bytecode: the
  /// ctor's `iconst_1; putfield m:B` writes the DIFFERENT inherited byte
  /// x.m — a CFR collision that once read as "collision on by default").
  /// The only write is `addNpcSaunter` (al.a(String,int,byte[])). The al.f()
  /// state-2 player-overlap revert is gated on it, so plain routed NPCs walk
  /// straight through/onto the player in the original.
  bool collision = false;

  /// `x.g` — setNpcAlive; a dead actor is not drawn or ticked.
  bool alive = true;

  // ---- map_setNpcFlash (al.o/K/L/p) — a VISIBILITY BLINK, not a tint. No
  // colour is involved: odd draws are skipped. With [vanish] the actor goes
  // permanently invisible when the blink ends and f.z() then removes it.
  bool blinking = false; // al.o
  int blinkK = 0; // al.K — counts DRAWS, not frames
  int blinkLen = 10; // al.L — the engine's default
  bool vanish = false; // al.p

  // ---- cartoon / action animation (al.e() state machine, x.k) ----
  // The engine unifies idle / route / cartoon under one per-frame `al.e()`
  // dispatch on `x.k`. The port keeps routes in step() (al.f/state 30) and
  // models the rest here: [AnimMode.follow] is x.k==0's stand/walk-by-facing,
  // [AnimMode.cartoon] is state 10 (setNpcCartoon), [AnimMode.action] is a
  // one-shot held pose (setNpcAction → e(n); l(0) with saunter off).
  AnimMode _mode = AnimMode.follow;
  AnimMode get animMode => _mode;

  // al.c(F,G,D) cartoon params: play action D for F full cycles, stand G frames
  // between bursts, repeating until replaced; F==0 = play once then freeze on
  // the last frame (or switch to the queued next action J).
  int _cF = 0, _cG = 0, _cD = 0, _cE = 0, _cH = 0, _cI = 0;
  int _nextAction = -1; // al.J — queued follow-up action (setNpcNextAction)
  bool _cN = false; // al.n — the cartoon is finishing (holding its last frame)
  int _heldAnim = 0; // the anim an AnimMode.action pose sits on

  /// `x.y` — a whole-actor MIDP draw transform set by setNpcLayout; -1/0 = none.
  /// (Applied by the renderer; the prologue only ever passes 0, i.e. no-op.)
  int transform = -1;
  bool hasTransform = false; // x.h

  /// `al.k` (the overlay animator) source, set by map_addNpcSprite: a second
  /// sprite (e.g. `/djgw` weapon) drawn over the body in lockstep — same anim
  /// index and frame as the body every tick (al.e(int) sets both).
  String? overlaySprite, overlayPng;

  /// `x.c.n()` — the CURRENT frame's bbox height (box[1]-box[0]), fed back by
  /// [stepAnim] each tick. The effect spawner anchors at `y - curFrameH/2`
  /// (f.a(IILx;I)V); 0 (never animated / empty box) degrades to the feet line.
  int curFrameH = 0;

  /// The cast gate of `aj.k()` state k==3 (map_playSkill): while [casting], an
  /// [AnimMode.action] pose that completes a cycle fires [onCastCycle] — the
  /// world's g-phase machine releases the armed [SkillPlayer] there.
  bool casting = false;
  void Function()? onCastCycle;

  /// The sprite the actor draws with; ids/paths are resolved by the caller.
  final String spritePath, pngPath, label;

  Actor(this.id, this.x, this.y,
      {this.dir = Dir.down,
      this.spritePath = '',
      this.pngPath = '',
      this.label = ''});

  factory Actor.atTile(int id, int tileX, int tileY,
          {int dir = Dir.down,
          String spritePath = '',
          String pngPath = '',
          String label = ''}) =>
      Actor(id, spriteAnchorX(tileX).toDouble(), spriteAnchorY(tileY).toDouble(),
          dir: dir, spritePath: spritePath, pngPath: pngPath, label: label);

  // ---- route state (al: this.a steps, this.b index, this.c state) ----
  List<String> _steps = const [];
  int _step = 0;
  int _state = 1;
  double _tx = 0, _ty = 0;
  int _restoreDir = Dir.down; // al.d — facing restored when the route ends
  ScriptContext? _blocked; // al.b — the script suspended on this walk

  /// `al.a:Z` — setRoute's walkFlag (3rd script arg). With it CLEAR, a moving
  /// leg plays the OPPOSITE direction's walk anim and never writes facing `j`
  /// — a back-step (wcww's ambush back-away, ops 379/384/416) — and a count-0
  /// leg does nothing at all.
  bool routeWalkAnim = true;

  /// The anim a route leg selected (al.f calls e(n) directly per leg); -1 =
  /// none. Consumed by [stepAnim]'s follow branch while [walking].
  int _routeAnim = -1;

  bool get walking => _steps.isNotEmpty;
  bool get moving => walking && _state == 2;

  /// The anim to play — `al` picks the action per facing:
  /// stand `D=0, L=1, U=2, R=3` and **walk = stand + 4** (both tables fall out
  /// of `al.f()`: the `count == 0` turn cases give the stand set, the collision
  /// branch re-derives the same mapping). Verified against the real sprites:
  /// `shibing.sprite` anims 0–3 are the 4 idle loops, 4–7 the 4 walk cycles.
  static const List<int> _standByDir = [2, 0, 1, 3]; // index = Dir.*

  /// The anim SLOT for the current facing — every anim group is laid out
  /// `D, L, U, R` and indexed by this (`al.a(boolean)` is the permutation
  /// `j==1→0, j==2→1, j==0→2, j==3→3`, i.e. exactly this table). Enemies reuse
  /// it for their attack/hurt/die groups: `group * 4 + dirSlot`.
  int get dirSlot => _standByDir[dir];

  int get animIndex => dirSlot + (moving || manualWalk ? 4 : 0);

  /// `al.d(int,int)` — call once per DRAW. false = skip drawing this actor.
  bool tickBlink() {
    if (!blinking) return true;
    if (blinkK > blinkLen) {
      if (vanish) return false;
      blinking = false;
    }
    blinkK++;
    return blinkK.isEven; // odd draws are hidden
  }

  /// `f.z()`'s removal test — a vanished actor is dropped from the NPC list.
  bool get reapable => vanish && blinkK > blinkLen;

  /// `al.a(i, "setRoute")` — walk [route]; if [block] the script [ctx] is
  /// suspended and resumed when the last step lands. [walkAnim] is `al.a:Z`.
  void setRoute(String route,
      {bool block = false, bool walkAnim = true, ScriptContext? ctx}) {
    _steps = parseRoute(route);
    _step = 0;
    _state = 1;
    _restoreDir = dir;
    routeWalkAnim = walkAnim;
    _routeAnim = -1;
    _mode = AnimMode.follow; // walking shows the leg-selected anims
    _cN = false;
    if (block && ctx != null) {
      _blocked = ctx;
      ctx.suspend();
    } else {
      _blocked = null;
    }
  }

  /// Split `"U6R3U1"` → `["U6","R3","U1"]`. Malformed tails are dropped.
  static List<String> parseRoute(String s) {
    final out = <String>[];
    for (var i = 0; i + 1 < s.length; i += 2) {
      final c = s[i].toUpperCase();
      final n = s.codeUnitAt(i + 1) - 48;
      if (!'UDLR'.contains(c) || n < 0 || n > 9) break;
      out.add('$c$n');
    }
    return out;
  }

  /// True if this actor's collision box overlaps [o]'s (`f.a(x,x)` = the AABB
  /// `t.a`, inclusive). Boxes are x-centred, bottom-anchored (posX-q/2, posY-r).
  bool collidesWith(Actor o) => aabbOverlap(
        x.round() - collW ~/ 2, y.round() - collH, collW, collH,
        o.x.round() - o.collW ~/ 2, o.y.round() - o.collH, o.collW, o.collH,
      );

  /// One 80 ms frame of `al.f()`. Returns the script to resume, if the route
  /// just finished a blocking walk (the caller owns the engine). [blocker] is
  /// the player: a step that would overlap its box is reverted (al.f state 2).
  ScriptContext? step([Actor? blocker]) {
    if (!alive || _steps.isEmpty) return null;

    if (_state == 1) {
      if (_step >= _steps.length) {
        dir = _restoreDir; // al.f: this.j = this.d
        _steps = const [];
        _routeAnim = -1;
        final b = _blocked;
        _blocked = null;
        return b; // al.f: this.b.a(true) — resume the blocked script
      }
      final s = _steps[_step];
      final n = s.codeUnitAt(1) - 48;
      final letter = s[0] == 'U'
          ? Dir.up
          : s[0] == 'D'
              ? Dir.down
              : s[0] == 'L'
                  ? Dir.left
                  : Dir.right;
      if (n == 0) {
        // al.f: a count-0 leg never writes facing j — with the walkFlag set
        // it shows the letter's STAND anim for a frame; without it, nothing.
        if (routeWalkAnim) _routeAnim = _standByDir[letter];
        _step++;
        return null;
      }
      if (routeWalkAnim) {
        dir = letter; // putfield j:B — only flagged moving legs write facing
        _routeAnim = 4 + _standByDir[letter];
      } else {
        // Back-step: the OPPOSITE direction's walk anim (al.f: leg D→e(6),
        // U→e(4), L→e(7), R→e(5)) and the facing stays as it was.
        const opp = [Dir.down, Dir.up, Dir.right, Dir.left]; // index = Dir
        _routeAnim = 4 + _standByDir[opp[letter]];
      }
      _tx = x +
          (letter == Dir.left ? -n * 16.0 : letter == Dir.right ? n * 16.0 : 0);
      _ty = y +
          (letter == Dir.up ? -n * 16.0 : letter == Dir.down ? n * 16.0 : 0);
      _state = 2;
      return null;
    }

    // state 2 — close on the target, per axis, at the per-axis speed.
    final preX = x, preY = y; // al.f: `bl`/`bl2`, restored on a collision
    if (x < _tx) {
      x = (x + speedX).clamp(x, _tx);
    } else if (x > _tx) {
      x = (x - speedX).clamp(_tx, x);
    }
    if (y < _ty) {
      y = (y + speedY).clamp(y, _ty);
    } else if (y > _ty) {
      y = (y - speedY).clamp(_ty, y);
    }
    // al.f state 2: if the step lands on the player, undo it — the actor
    // freezes one collision-box short and never reaches its target (fine for
    // the non-blocking approach routes the ambush uses).
    if (collision &&
        blocker != null &&
        !identical(this, blocker) &&
        collidesWith(blocker)) {
      x = preX;
      y = preY;
      return null;
    }
    if (x == _tx && y == _ty) {
      _step++;
      _state = 1;
    }
    return null;
  }

  // ---- cartoon / action commands (al.c / setAction / setNextAction) ----

  /// `al.c(F,G,D)` (setNpcCartoon/setPlayerCartoon): enter the state-10 machine.
  void cartoon(int f, int g, int d) {
    _cF = f;
    _cG = g;
    _cD = d;
    _cE = 0;
    _cH = g; // H starts AT G, so the first burst plays with no lead-in delay
    _cN = false;
    _cI = 0;
    _nextAction = -1;
    _mode = AnimMode.cartoon;
  }

  /// `al: e(n); l(0)` (setNpcAction/setPlayerAction): hold a single anim.
  void setAction(int n) {
    _heldAnim = n;
    _mode = AnimMode.action;
  }

  /// `al.J = n` (setNpcNextAction): the action a finishing cartoon switches to.
  void setNextAction(int n) => _nextAction = n;

  /// `al.a(true)` — leave a held pose: `l(0)` + the facing's stand anim, i.e.
  /// back to [AnimMode.follow] (the skill system restores the caster with it).
  void clearAction() {
    _mode = AnimMode.follow;
    _cN = false;
  }

  /// The FULL `al.a(true)` as the dir handlers use it (f.java:2559-2563):
  /// **every setNpcDir/setPlayerDir stands the actor up** — force state 0 +
  /// the facing's stand anim. This is how the death scene works: the goblins'
  /// attack cartoons END when they turn to face the body (ops 538-547), and
  /// Erix RISES from the death pose on `setPlayerDir(1)` (op 565). Also
  /// leaves a cast wind-up (k 3 → 0), like the original's single k variable.
  void forceStand() {
    clearAction();
    casting = false;
  }

  /// `al.k = j.a(sprite, png)` (map_addNpcSprite): attach a lockstep overlay.
  void setOverlaySprite(String sprite, String png) {
    overlaySprite = sprite;
    overlayPng = png;
  }

  /// One 80 ms frame of `al.e()`'s animation half (routes stay in [step]).
  /// [body] is the actor's own animator (`x.c`); [overlay] is `al.k`, kept in
  /// lockstep. The caller owns both (they carry the sprite sheets).
  void stepAnim(AnimPlayer body, AnimPlayer? overlay, double ms) {
    body.step(ms); // x.e(): advance the body animator every frame
    switch (_mode) {
      case AnimMode.cartoon:
        _cartoonStep(body);
        break;
      case AnimMode.action:
        _setAnim(body, _heldAnim);
        break;
      case AnimMode.follow:
        if (slideAnim >= 0) {
          _setAnim(body, slideAnim); // the corner slide's own walk anim
          slideAnim = -1;
        } else if (walking && _routeAnim >= 0) {
          // A route leg picks its own anim (al.f e(n) per leg — incl. the
          // walkFlag=0 back-step's opposite-direction walk).
          _setAnim(body, _routeAnim);
        } else {
          _setAnim(body, animIndex);
        }
        break;
    }
    if (overlay != null) {
      if (overlay.animIndex != body.animIndex) overlay.setAnim(body.animIndex);
      overlay.setFrame(body.frame); // al.e(int): k mirrors c's frame exactly
    }
    // ac.n() of the drawn frame.
    curFrameH = body.sheet.frames[body.spriteFrame].height;
    // aj.k(): the cast release rides the SAME once-per-tick ac.c() latch the
    // cartoon machine uses; casting only ever pairs with a held action pose.
    if (casting && _mode == AnimMode.action && body.loopComplete()) {
      onCastCycle?.call();
    }
  }

  /// `al/x.e(int)` — set the body anim, guarding out-of-range ids (the engine
  /// silently ignores `n >= animCount`).
  void _setAnim(AnimPlayer body, int n) {
    if (n < 0 || n >= body.animCount) return;
    body.setAnim(n);
  }

  /// `al.e()` state 10 — the cartoon gesture. Plays action D for F full cycles
  /// (counted via [AnimPlayer.loopComplete]), rests G frames, and repeats;
  /// F==0 plays once then freezes on the last frame (or switches to J).
  void _cartoonStep(AnimPlayer body) {
    if (_cN) {
      // Finishing: freeze on the last pose, or hand off to the queued action.
      if (_nextAction == -1) {
        body.holdLastFrame();
      } else {
        // e(J); l(0): with saunter off, state 0 HOLDS the anim — same as
        // setAction(J), not a revert to the facing's stand anim.
        setAction(_nextAction);
        _nextAction = -1;
      }
      _cE++;
      return;
    }
    if (_cH >= _cG) {
      _setAnim(body, _cD); // e(D) — no-op once already on D, so it keeps looping
      if (_cF != 0 || _cI == 1) {
        if (!body.loopComplete()) return; // wait for a full cycle (!c.c())
        if (_cI != 0) {
          _cI--;
          return;
        }
        _cE++;
        if (_cE < _cF) return; // more cycles to go
        _setAnim(body, _standByDir[dir]); // burst done → stand facing j
        _cE = 0;
        _cH = 0; // then rest G frames and burst again
      } else {
        if (!body.isLastFrame) return; // F==0: play once (!c.b())…
        _cN = true; // …then freeze / hand off
      }
    } else {
      _cH++; // resting between bursts
    }
  }
}

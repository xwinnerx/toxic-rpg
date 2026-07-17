# PORT SPEC — M4c: cutscene camera + screen effects

Scope: `map_setCamera`, `setCameraSpeed`, `setViewToPlayer`, `setViewToNpc`, `setViewToGrid`, `setMapView`, `setToView`, `setNowCamera`, `setOldCamera`, `setControl`(camera side-effect), `tremorScreen`, `cycleTremor`, `playFlash`, `setBlackScreen`, `setNpcFlash`, `drawSun`.

Confidence marks: **[S]** = solid (source + real call verified). **[U]** = uncertain, see §6.

---

## 1. The camera state machine

### 1.1 State (all in `f`; CFR name collisions resolved by bytecode)

| Java | Meaning | Units | Port |
|---|---|---|---|
| `s.c` / `s.d` (int) | camera scroll ORIGIN (`s.d()`/`s.e()`) | world px | `Camera.x/y` |
| `f.C` (byte) | MODE: **1** = grid target, **2** = follow actor | — | `Camera.mode` |
| `f.P` / `f.Q` (short) | grid target | **tiles** | `gridX/gridY` |
| `f.b` (`x`) | follow target actor | — | `target` |
| `f.a`/`b`/`c`/`d` (short) | bounds minX/minY/maxX/maxY | **px** | `minX…maxY` |
| `f.a` (byte) | camera speed | px/frame | `speed` |
| `f.a` (`i`) | the suspended VM context | — | `blocked` |
| `f.z` (byte) | rain slant, derived from the X step | — | `rainSlant` |
| `af.b`/`af.c` | 240 / 320, hardcoded | px | `kViewW/kViewH` |

**[S]** `speed` **defaults to 10**, set once in f's static init (`a = (byte)10`), never per-map, never reset by any command. `engine/camera.dart:27` currently has `int speed = 4;` — that matches nothing. Fix to 10.

**[S]** `mode` is only ever written 1 or 2. `f.o()` (instant recenter on player) sets 2 at map load, so mode 2 is the state every script command starts from. Never reset per map.

**[S]** Bounds defaults installed by the map loader: `a=0, b=0, c=mapPxW, d=mapPxH`. Bounds **are serialized** in saves; `speed`, `P/Q`, `C` are not.

### 1.2 The per-frame integrator (`f.e()`, f.java:470-506) — port verbatim

```
tx = ty = -1
if mode == actor:
    if target == null: RETURN        // early-out; SKIPS the resume check below
    tx = target.o - 240/2            // = -120
    ty = target.p - 320/2            // = -160
else if mode == grid:
    tx = 16*P + 8 - 120
    ty = 16*Q + 8 - 160

// CLAMP #1 — the TARGET, to the setCamera rect
tx = max(tx, minX); ty = max(ty, minY)
tx = min(tx, maxX - 240); ty = min(ty, maxY - 320)

// STEP MAGNITUDE (integer division; speed is a signed byte)
n4 = min(speed, abs(tx - cam.x) / 2)
n5 = min(speed, abs(ty - cam.y) / 2)

dy = 0; dx = 0
if cam.y < ty: dy = (n5 <= 2) ? ty - cam.y : n5
elif cam.y > ty: dy = (n5 <= 2) ? ty - cam.y : -n5
if cam.x < tx: dx = (n4 <= 2) ? tx - cam.x : n4
elif cam.x > tx: dx = (n4 <= 2) ? tx - cam.x : -n4

rainSlant = dx > 3 ? -1 : (dx < -3 ? 1 : 0)

s.c(dx, dy)   // → s.a(cam.x+dx, cam.y+dy) — CLAMP #2, below

// RESUME
if cam.x == tx && cam.y == ty && blocked != null:
    blocked.resume(); blocked = null
```

**Motion law [S] — three phases, not "ease-out":**
- `|rem| >= 2*speed` → step = **speed exactly** (constant velocity — most of the travel)
- `|rem| < 2*speed` → step = `|rem|/2` (integer halving, ease-out; the last `2*speed` px)
- `n4 <= 2` (⟺ `|rem| <= 5` for speed ≥ 3) → step = **the full remaining delta** (exact snap)

The snap phase is what makes the `==` arrival test fire. **A float lerp or different rounding deadlocks every blocking `setMapView` forever** — nothing times it out. Use `int`, not `double`.

**CLAMP #2 (`s.a(int,int)`, s.java:343-364)** — the resulting ORIGIN, clamped to the **map**, not to the bounds rect:
```
if (nx < 0) x = 0;
else if (nx + 240 > mapPxW) { x = mapPxW - 240; if (x < 0) x = 0; }
else x = nx;
// same for y with 320 / mapPxH
```
**[S]** Both clamps are load-bearing and must stay separate. If a script's `setCamera` rect exceeds the map, clamp #1's target is reachable but clamp #2 saturates the origin → `x == tx` never holds → **permanent VM hang**. Shipped scripts keep the rect inside the map, so it never fires, but merging the clamps would hide a real behaviour.

### 1.3 Draw-time rule **[S]**

World→screen is a plain **integer translate by `(-cam.x, -cam.y)`**. No sub-pixel, no fractional camera. The tilemap and every actor already subtract the camera by hand in the original.

### 1.4 Tick order **[S]** — the camera runs AFTER the VM

`af.run` → `af.e()` → (1) `h.a()` steps every script context; (2) `v.u()` → `f.d()` → `this.e()` moves the camera. Then `repaint()`, then sleep to 80 ms (`af.a`).

Consequence: **when the camera resumes a context, that context does not execute until the next frame.** There is a deterministic **one-frame (80 ms) latency** between arrival and resumption. Keep it.

Also **[S]**: the mosaic transition (`ae.a`) gates the screen tick but **not** the VM step, so during a transition scripts keep running and the camera does not move.

### 1.5 The half-tile anchoring bug **[S] — port it faithfully**

Grid targets use `16*P + 8` on **both** axes. The player's pixel anchor is `(gx*16 + 8, (gy+1)*16)`. So X agrees (tile centre), Y does not (tile bottom edge). `setMapView(gx,gy)` followed by `setViewToPlayer` over the same tile drifts **8 px vertically** — a visible small settle. Genuine original behaviour.

---

## 2. Commands — exact script arg order + verbatim real call

Args are listed **in script push order**. The disassembler in `reverse/scripts/**.txt` prints args in push order; Java pops them in reverse. Every call site in the game passes **literal constants** — no registers — so the value space is fully enumerable.

| Command | Script signature | Verbatim real call | Blocks |
|---|---|---|---|
| `map_setCamera` | `(minXTile, minYTile, maxXTile, maxYTile)` — **each ×16 → px** | `131: api map_setCamera(30, 18, 47, 37)` — `map_emd-emst_beach.s.txt:136` | no |
| `map_setCameraSpeed` | `(pxPerFrame)` → byte | `808: api map_setCameraSpeed(8)` — `map_wcww_wcww.s.txt:813` | no |
| `map_setViewToPlayer` | `(blockFlag: bool)` — **1 arg** | `134: api map_setViewToPlayer(0)` — `map_wcww_wcww.s.txt:139` | flag-gated; **all 21 calls pass 0** → never |
| `map_setViewToNpc` | `(npcId: int, blockFlag: bool)` | `691: api map_setViewToNpc(22, 0)` — `map_wcww_wcww.s.txt:696` | flag-gated; **all 5 calls pass 0** → never |
| `map_setMapView` | `(gridX, gridY)` tiles | `455: api map_setMapView(12, 30)` — `map_emd-emst_beach.s.txt:460` | **ALWAYS** |
| `map_setToView` | `(gridX, gridY)` tiles | `82: api map_setToView(12, 7)` — `map_emd-lyrd_emd-lyrd.s.txt:87` | no (instant snap) |
| `map_setNowCamera` | `()` | `43: api map_setNowCamera()` — `map_xxgys-ydzw_xxgys-ydzw.s.txt:48` | no |
| `map_setOldCamera` | `()` | `140: api map_setOldCamera()` — `map_xxgys-ydzw_xxgys-ydzw.s.txt:145` | no |
| `map_setControl` | `(enable: bool)` | `48: api map_setControl(1)` — `map_wc_setcamera.s.txt:53` | no |
| `map_tremorScreen` | `(durationFrames)` | `469: api map_tremorScreen(6)` — `map_wcww_wcww.s.txt:474` | no |
| `map_cycleTremor` | `(intervalFactor, cycleCount, burstFrames)` **[U]** | `151: api map_cycleTremor(3, 60, 3)` — `npc_touch.s.txt:1501` | no |
| `map_playFlash` | `(colourHex: String, durationFrames: int)` | `804: api map_playFlash("000000", 10)` — `map_wcww_wcww.s.txt:809` | no |
| `map_setBlackScreen` | `(enable: bool, close: bool, targetBarPx: int, stepPx: int)` | `196: api map_setBlackScreen(1, 1, 50, 5)` — `map_wcww_wcww.s.txt:201` | **ALWAYS** |
| `map_setNpcFlash` | `(enable: bool, blinkLen: int, vanish: bool, npcId: int)` | `649: api map_setNpcFlash(1, 5, 1, 18)` — `map_wcww_wcww.s.txt:654` | no |
| `map_drawSun` | `()` | `49: api map_drawSun()` — `map_wc_wc1.s.txt:54` | no |

**Type gotcha [S]:** class `i` overloads on return type — `int e()`, `boolean a()`, `String a()`. CFR renders all the `a()` forms identically. Every `blockFlag`/`enable`/`close`/`vanish` above is a **boolean pop**, not an int.

**Command semantics (beyond the table):**

- **`setCamera`** — pure state write. Does **not** move the camera; `e()` applies the new rect next frame. 45 calls. Observed invariant across all 45: `a0<=a2 && a1<=a3` → it is a rect `(x1,y1,x2,y2)`.
- **`setCameraSpeed`** — 3 calls in the entire game: 8, 12, 30. Never reset. wcww sets 8 then 12; 12 is **not** a restore (default is 10) — it leaves the camera permanently faster than baseline.
- **`setViewToPlayer` / `setViewToNpc`** → shared helper: `target = actor; mode = 2; block(ctx, flag)`. `setViewToNpc` on a bad id prints an error and **returns before the helper** — no suspend, no camera change, script continues. Cannot strand.
- **`setMapView`** — `P=gridX; Q=gridY; mode=1; block(ctx, true)`. The **only blocking camera command in the shipped game.** `setViewToGrid` is a byte-identical, **zero-call** twin — do not implement, or throw.
- **`setToView`** — **instant snap, no easing:** computes `16*P+8-120`, `16*Q+8-160`, `max(...,0)`, `min(..., mapTilesW*16-240)` / `min(..., mapTilesH*16-320)`, writes the origin directly, sets `mode=1`, `block(ctx,false)`. **Clamps to the MAP, not to the setCamera rect** — so next frame `e()` re-clamps to the rect and a setToView outside the bounds visibly eases back. Faithful.
- **`setNowCamera`** — pins the bounds onto the current viewport: `d = camY+320; c = camX+240; b = camY; a = camX`. Because clamp #1 is `min(target, c-240)`, that collapses to `camX` exactly → camera frozen. **Writes raw pixels**, unlike `setCamera` (tiles ×16). 4 real calls (a prior reader called it unused — refuted).
- **`setOldCamera`** — resets bounds to the whole map: `a=0; b=0; c=mapPxW; d=mapPxH`. **Not** a save/restore pair with `setNowCamera` — neither saves anything; both write the same four bound fields.
- **`setControl(1)`** — **also a camera command.** It calls the same helper with the player and `false` → `target = player; mode = 2`, non-blocking. This is how the camera is re-attached to the player 103× in the game — far more often than any explicit view command. `setControl(0)` only clears the control flag and never touches the camera. **`world.dart`'s current `map_setControl` handler only sets `w.control` — that is a bug for M4c.**

---

## 3. Blocking — exactly what suspends the VM, and what resumes it

**The shared gate [S]** (`f.a(i, boolean)`, f.java:274-281):
```java
private void a(i i2, boolean bl) {
    if (bl) { a = i2; a.a(false); }   // stash + SUSPEND
    else    { a = null; }             // clears the stash WITHOUT resuming
}
```
`i.a(boolean)` is literally `this.a = bl` on a private boolean that gates the interpreter's statement loop. This maps 1:1 onto `ScriptContext.suspend()/resume()`.

**Blocks, and is used:**
1. **`map_setMapView`** (17 calls) — resumed **only** by the camera integrator on exact arrival (`cam.x == tx && cam.y == ty`).
2. **`map_setBlackScreen`** (26 calls) — resumed by the letterbox state machine when the bars reach their target.

**Blocks in principle, never in practice:** `setViewToPlayer` / `setViewToNpc` (flag always 0), `setViewToGrid` (always blocks but has 0 calls), `setViewToEnemy` (0 calls).

**Never blocks:** `setCamera`, `setCameraSpeed`, `setToView`, `setNowCamera`, `setOldCamera`, `setControl`, `tremorScreen`, `cycleTremor`, `playFlash`, `setNpcFlash`, `drawSun`.

**The strand hazard [S/U]:** the `else` branch nulls a pending context *without resuming it*. A non-blocking camera command issued while a `setMapView` is still blocked abandons that script forever. Also `f.a()` (`b=1; if (a != null) a = null;`) clears it the same way. No shipped script triggers this **[U]** — reproduce the code path exactly, but do not build a rescue mechanism around it.

**The authored cutscene idiom** (8 of 17 `setMapView` sites — **not** universal):
```
map_setCameraSpeed(n) → map_setMapView(gx,gy) [VM suspends] → sleep(500 ms) → map_setViewToPlayer(0)
```
Scripts freely chain `setMapView` straight into dialogue, `setEnemyLook`, or another `setMapView` (`map_md-gdmc_volume.s.txt` chains 5). Do not assume the hand-back.

---

## 4. Shake, flash, blackscreen, npc-flash, sun

### 4.1 Frame clock

`af.a = 80` ms, one tick + one paint per frame. Every "frames" count below × 80 ms.

**`f.a` (instance int) is a free-running global frame counter** — `++this.a` at the top of `y()`, once per frame, **never reset**. Both the tremor parity and the flash strobe parity key off its absolute value, so **a script cannot control the starting phase**. Do not reset a local phase at effect start.

### 4.2 Screen shake — `map_tremorScreen(durationFrames)`

Dispatch is `f.a(1, 2, i2.e())` — the **1 (mode) and 2 (amplitude) are hardcoded literals, not script args**. Sets `E=1, e=2, b=n, o=n`.

Per frame, in `y()` (runs *after* the camera integrator):
```
++frame
if (E == 1) { if (frame % 2 == 0) cam.y += 2; else cam.y -= 2; }
if (b > 0 && --b == 0) E = 0;
```
- **VERTICAL ONLY** (mode 1 writes camera Y). Modes 2/3/4 exist in the switch but `E` is only ever assigned 0 or 1 → **dead code**, do not port.
- **No decay, no randomness, no easing.** Constant-amplitude square wave, flipping every 80 ms → **6.25 Hz** (not 12.5 — 12.5 is the frame rate).
- **Amplitude is 2 px peak-to-peak, not ±2** **[S/U]**: `s.a()` — the method called each frame right before `y()` — is an **empty body**, so nothing re-establishes a baseline and the offset accumulates. From baseline D: odd frame → D−2, even frame → D. The camera alternates between D and D∓2; which side it starts on depends on the arbitrary counter parity.
- **Bypasses both clamps** — raw field write, never through `s.a(int,int)`. The shake can push the camera outside the map. **[U]** at map edges this may drift asymmetrically (the shake overshoots 0, the next relative move re-clamps to 0, destroying that half of the oscillation) — unverified against the oracle.
- 11 calls, values only **6 / 10 / 20** (→ 480 / 800 / 1600 ms). All even, so the +2/−2 applications pair up and the net residual is 0.
- **Combat shares the global `e`**: `f.a(1,4,2)` on a crit and `f.a(1,4,1)` on a hit use amplitude **4**. A hit landing during a scripted tremor raises that tremor's amplitude to 4 for its remainder. The `f.a(1,4,1)` case applies the offset exactly once → leaves a net ±4 px residual. Neither is script-reachable; out of M4c scope but explains the shared field.
- Reset: `f.a(0,2,0)` on map teardown.
- **No device vibrator exists anywhere in the game** (zero hits for `vibrate`/`AlertType`/`flashBacklight` in any class). Do not add haptics.

### 4.3 `map_cycleTremor(intervalFactor, cycleCount, burstFrames)` **[U on arg order]**

`d(n2,n3,n4)`: `q=0; f.a(1,2,n2); p=r=n3; f=n4;` — same mode-1 ±2 px burst, just rescheduled. Driver (gated on `A==1`, **[U]** what that state means):
```
if (r > 0 && ++q > f * 12) { q = 0; r--; f.a(1, 2, o); }
```
**Strict `>`**, and `q` is incremented before the compare → the period is **`f*12 + 1` frames**, not `f*12`. For the one real call `(3,60,3)`: 37-frame interval (2960 ms), 60 cycles ≈ 2220 frames ≈ **177.6 s**. **Zero calls under `map/`** — not needed for wcww. Defer or stub.

### 4.4 Flash — `map_playFlash(colourHex, durationFrames)`

```java
G = true; f = this.a + i2.e(); g = Integer.parseInt(i2.a(), 16);
```
Draw (`I()`, runs in paint, after the world, before the letterbox):
```
if (G) {
    if (frame % 2 == 0) fillRect(0, 0, 240, 320, colour=g, anchor=20, z=2000);
    if (f != 0 && frame > f) { G = false; f = 0; }
}
```
- **It is a black STROBE, not a white flash and not a solid fill.** Full-screen fill on **even frames only** → 80 ms on / 80 ms off, **6.25 Hz**.
- **All 3 calls in the game pass `"000000"`** → `g = 0x000000`. The colour param is entirely unexercised. Durations: 10 (×2), 20 (×1).
- Draw happens *before* the expiry check → it runs `duration+1` or `+2` frames **[U]**, see §6.
- Reset: `G = false` in `f.k()`.
- In wcww it masks a character swap: `main_say → playFlash("000000",10) → map_playerChange(0) → setCameraSpeed(8) → sleep(500) → setViewToPlayer(0)`.

### 4.5 Blackscreen — `map_setBlackScreen(enable, close, targetBarPx, stepPx)` — **CINEMATIC LETTERBOX, NOT A FADE**

```java
w = (byte)i2.e();              // stepPx  — ALWAYS 5 in all 26 calls
K = (short)i2.e();             // targetBarPx
K = (short)(af.c * K / 320);   // IDENTITY (af.c == 320) — port can drop it
D = i2.a();                    // close
if (D) J = 0;
E = i2.a();                    // enable — ALWAYS 1 in all 26 calls
b = i2; i2.a(false);           // UNCONDITIONAL SUSPEND
```
State machine + draw (`g(Graphics)` — **the state advances inside the paint method**):
```
if (E) {
    if (D) { if (J < K) J += w; else if (b != null) { b.resume(); b = null; } }
    else if (K > 1) { K -= w; J -= w; }
    else if (b != null) { b.resume(); b = null; }
    fillRect(0,       0, 240, J, colour=0, z=2000);   // top bar
    fillRect(0, 320 - J, 240, J, colour=0, z=2000);   // bottom bar
}
```
- Colour is the **hardcoded literal 0** (black). Not a script arg. No alpha, no fade — two opaque `fillRect`s.
- `K = 160` (= 320/2) makes the bars **meet** → full blackout. `K = 50` → a 50 px letterbox.
- **CLOSE resets `J=0` then grows 0→K. OPEN does NOT reset `J`; it decrements BOTH `K` and `J`** → `K` is the amount to **retract**, and the resting height is `J_start − K_start`. The real 3-step sequence in `map_md-dmd_end.s.txt` proves it: `(1,1,160,5)` J:0→160 full black; `(1,0,110,5)` K:110→0, J:160→50 leaving a 50 px letterbox; `(1,0,50,5)` J:50→0 fully open.
- Exact tuples (26 calls): `(1,1,160,5)`×15, `(1,0,160,5)`×7, `(1,0,50,5)`×2, `(1,1,50,5)`×1, `(1,0,110,5)`×1.
- Timing at w=5 — **animation** vs **block** differ by one frame (resume fires on the *following* draw, when the test first fails): K=160 → 32 steps / 2560 ms animation, **33 draws / 2640 ms blocked**; K=110 → 22 / 1760 ms, 23 / 1840 ms; K=50 → 10 / 800 ms, 11 / 880 ms.
- Reset: `E = false` in `f.k()`; `D/J/K/w` are **not** reset — the bars persist after resume by design until the next `setBlackScreen`. Static-reset default `K = 50`.
- **[S]** No clamp on J or K. Non-multiple-of-w values would overshoot by up to w−1; every shipped value is a multiple of 5, so it never fires.

### 4.6 `map_setNpcFlash(enable, blinkLen, vanish, npcId)` — a per-ACTOR VISIBILITY BLINK

**Not a screen effect. Not a tint. No colour is involved at all.** It is a skip-the-draw blink used as a vanish/teleport-out.

```java
int id = i2.e(); al n = (al)f.a(id, npcVector);
if (n == null) { print("setNpcAction wrong:" + id); return; }
n.p = i2.a();          // vanish
n.L = (byte)i2.e();    // blink length, DEFAULT 10
n.K = 0;               // counter
n.o = i2.a();          // enable
n.k = null;            // ALSO NULLS the attached `ac` effect sprite
```
Render (`al.d(x,y)`):
```
if (o) {
    if (K > L) { if (p) return; o = false; }
    K++;
    if (K % 2 == 1) return;   // odd = hidden, even = drawn
}
super.d(x, y);
```
`K` increments once **per draw**. For the only real shape `(1, 5, 1, id)`: hidden at K=1,3,5; drawn at K=2,4,6; on the 7th draw K=6 > L=5 and `p` → return forever → **6 blink frames (480 ms), then permanently invisible**.

**Deletion** happens in `f.z()` (f.java:3350 — *not* `f.w()`): `if (!p || K <= L) continue; npcVector.removeElementAt(i);` → the NPC is removed from the vector once the blink finishes.

So `map_setNpcFlash(1,5,1,18)` == "blink NPC 18 for 6 frames then delete it". With `p=false` it would blink then go solid again — **no real call does this**. All 5 calls are in `map_wcww_wcww.s.txt`: ids 18/19/20/21 back-to-back at offsets 649/654/659/664 (fire-and-forget, so they blink in sync), then id 6 at offset 971 in a separate beat.

### 4.7 `map_drawSun()`

`A = true` — a **one-way latch**, never unset by any script. Per frame in paint: `j.a(152, 0, 0, 20)` → image id 152 = `"sun"` = `/sun.png` (140×135 RGBA, verified on disk), drawn at screen (0,0) TOP|LEFT, z=2000, full frame, **under everything else**. No animation, no fade, no timing. Cleared only on map teardown/reload (`f.E()` case 1, `f.F()` case 1). **1 call in the whole game, not in wcww** — defer.

### 4.8 Compositing **[S]**

All four screen effects enqueue into the `j` deferred draw queue at **z = 2000**; `j.b()` insertion-sorts **ascending** and is **stable**, so equal z keeps insertion order. Paint order inside `f.c(Graphics)`:

```
drawSun (5793)  →  … world …  →  I() playFlash (5836)  →  g() letterbox bars (5837)
```
Sun under everything; letterbox bars over the black strobe.

**Anchor 20 = MIDP TOP|LEFT** — the no-adjust path, so x/y are the literal top-left.

**Screen space, not world space [S/U]:** `j.a(Graphics)` subtracts `j.a.c/j.a.d`, but the static `j.a` captures `f.a` at j's class-init when it is still null and is never reassigned. Proof by contradiction: every gameplay caller already subtracts the camera by hand, so a non-null `j.a` would double-subtract and visibly break every sprite. → **port all four as fixed 240×320 screen-space overlays.** (The deduction, not the conclusion, is the uncertain part — see §6.)

**The shake is the exception:** it mutates the camera scroll itself, so the offset propagates through every world→screen conversion. **The HUD, dialogue box and any screen-space UI do NOT shake — only the world layer does.** Implement it as a camera offset, never as a global canvas translate.

---

## 5. Recommended Dart shape

### 5.1 `lib/engine/camera.dart` — rewrite: int, modes, integrator

Current `Camera` is float, has no mode/target/blocked state, merges the two clamps into one, and has `speed = 4`. Replace:

```dart
enum CamMode { grid, actor }   // f.C == 1 / == 2

class Camera {
  int x = 0, y = 0;                    // s.c / s.d — origin, world px
  int minX = 0, minY = 0, maxX = kViewW, maxY = kViewH;  // f.a/b/c/d, PIXELS
  int speed = 10;                      // f.a:B — static-init default
  CamMode mode = CamMode.actor;        // f.o() sets 2 at map load
  int gridX = 0, gridY = 0;            // f.P / f.Q, TILES
  Actor? target;                       // f.b:Lx
  ScriptContext? blocked;              // f.a:Li
  int mapPxW = 0, mapPxH = 0;          // s.a:S / s.b:S
  int rainSlant = 0;                   // f.z — consumed by weather later

  void setBoundsTiles(int x1, int y1, int x2, int y2) { minX = x1*kTile; ... }
  void setBoundsPx(int a, int b, int c, int d) { ... }   // setNowCamera/setOldCamera

  /// s.a(int,int) — CLAMP #2, the ORIGIN against the MAP.
  void _setOrigin(int nx, int ny) {
    if (nx < 0) x = 0;
    else if (nx + kViewW > mapPxW) x = math.max(0, mapPxW - kViewW);
    else x = nx;
    // …same for y with kViewH / mapPxH
  }

  /// f.o() — instant recenter on the player + mode=actor. Map init / setPlayerTo.
  void snapToPlayer(Actor p) { /* same 4 clamps as step(), then _setOrigin, mode=actor, target=p */ }

  /// f.e(). Returns the context to resume (caller resumes it), else null.
  ScriptContext? step() { /* §1.2, verbatim */ }
}
```
`Actor.x/y` are `double` in the port; the original uses shorts. Round once at read (`target!.x.round()`) and keep every camera intermediate `int` — do not let a double leak into the arrival test.

### 5.2 `lib/game/effects.dart` — NEW: `ScreenEffects`

```dart
class ScreenEffects {
  int frame = 0;                 // f.a — free-running, NEVER reset
  // tremor (f.E/e/b/o)
  int tremorMode = 0, tremorAmp = 2, tremorLeft = 0, tremorSaved = 0;
  // cycleTremor (f.q/r/p/f)
  int cycleQ = 0, cycleR = 0, cycleP = 0, cycleF = 0;
  // flash (f.G/f/g)
  bool flashOn = false; int flashEnd = 0, flashColor = 0;
  // blackscreen (f.E:Z / D / J / K / w / b:Li)
  bool bsEnabled = false, bsClosing = false;
  int bsJ = 0, bsK = 50, bsW = 5;
  ScriptContext? bsBlocked;
  bool sun = false;              // f.A

  void setTremor(int mode, int amp, int frames) {   // f.a(int,int,int)
    tremorMode = mode; tremorAmp = amp; tremorLeft = frames; tremorSaved = frames;
  }

  /// f.b()'s cycle driver — STRICT >, so the period is f*12+1.
  void tickCycle() {
    if (cycleR > 0 && ++cycleQ > cycleF * 12) {
      cycleQ = 0; cycleR--; setTremor(1, 2, tremorSaved);
    }
  }

  /// f.y() — runs AFTER Camera.step(). Writes cam.y RAW (no clamp).
  void tickTremor(Camera cam) {
    frame++;
    if (tremorMode == 1) cam.y += (frame % 2 == 0) ? tremorAmp : -tremorAmp;
    if (tremorLeft > 0 && --tremorLeft == 0) tremorMode = 0;
  }

  /// g(Graphics)'s state half. Returns the context to resume, else null.
  ScriptContext? tickBlackScreen() { /* §4.5 */ }
}
```

### 5.3 `lib/game/camera_fx.dart` — NEW: `registerCameraHandlers(ScriptEngine, GameWorld)`

Move the camera + effect names **out of `_stubbed`** in `lib/game/cutscene.dart:60-90` (currently 9 of them are silent no-ops) and register them here. Two helpers mirroring the Java exactly:

```dart
void _block(GameWorld w, ScriptContext c, bool block) {   // f.a(i, boolean)
  if (block) { w.camera.blocked = c; c.suspend(); }
  else { w.camera.blocked = null; }   // faithful: clears WITHOUT resuming
}
void _aim(GameWorld w, Actor a, ScriptContext c, bool block) {  // f.a(x, i, boolean)
  w.camera.target = a; w.camera.mode = CamMode.actor; _block(w, c, block);
}
```
Handlers (args indexed in push order, matching the existing style in `world.dart`):

```dart
e.on('map_setCamera',      (c, a) => w.camera.setBoundsTiles(a[0].i, a[1].i, a[2].i, a[3].i));
e.on('map_setCameraSpeed', (c, a) => w.camera.speed = a[0].i);        // signed byte
e.on('map_setViewToPlayer',(c, a) => _aim(w, w.player, c, a[0].i != 0));
e.on('map_setViewToNpc',   (c, a) {
  final n = w.npcById(a[0].i);
  if (n == null) return;                      // bad id: return BEFORE the helper
  _aim(w, n, c, a[1].i != 0);
});
e.on('map_setMapView', (c, a) {
  w.camera..gridX = a[0].i..gridY = a[1].i..mode = CamMode.grid;
  _block(w, c, true);                         // ALWAYS blocks
});
e.on('map_setToView', (c, a) { /* snap: §2, clamps to MAP; mode=grid; _block(c,false) */ });
e.on('map_setNowCamera', (c, a) => w.camera.setBoundsPx(
      w.camera.x, w.camera.y, w.camera.x + kViewW, w.camera.y + kViewH));
e.on('map_setOldCamera', (c, a) => w.camera.setBoundsPx(0, 0, w.camera.mapPxW, w.camera.mapPxH));
e.on('map_tremorScreen', (c, a) => w.fx.setTremor(1, 2, a[0].i));
e.on('map_playFlash',    (c, a) { w.fx..flashOn = true
      ..flashEnd = w.fx.frame + a[1].i
      ..flashColor = int.parse(a[0].s, radix: 16); });
e.on('map_setBlackScreen', (c, a) {
  w.fx..bsW = a[3].i..bsK = a[2].i..bsClosing = a[1].i != 0;
  if (w.fx.bsClosing) w.fx.bsJ = 0;
  w.fx.bsEnabled = a[0].i != 0;
  w.fx.bsBlocked = c; c.suspend();            // ALWAYS blocks
});
e.on('map_setNpcFlash', (c, a) {
  final n = w.npcById(a[3].i);
  if (n == null) return;
  n..vanish = a[2].i != 0..blinkLen = a[1].i..blinkK = 0
   ..blinking = a[0].i != 0..effectSprite = null;
});
e.on('map_drawSun', (c, a) => w.fx.sun = true);
// map_setViewToGrid / map_setViewToEnemy / map_cycleTremor: 0 map-script calls — leave unregistered.
```

**Fix `world.dart`'s `map_setControl`** — `setControl(1)` re-targets the camera:
```dart
e.on('map_setControl', (c, a) {
  w.control = a[0].i == 1;
  if (w.control) _aim(w, w.player, c, false);   // f.java: this.a((x)a, i2, false)
});
```

### 5.4 `lib/game/actor.dart` — add the blink

```dart
bool blinking = false;   // al.o
int blinkK = 0;          // al.K
int blinkLen = 10;       // al.L — DEFAULT 10
bool vanish = false;     // al.p
Object? effectSprite;    // al.k — nulled by setNpcFlash

/// al.d(int,int) — call once per DRAW; false = skip this actor's draw.
bool tickBlink() {
  if (!blinking) return true;
  if (blinkK > blinkLen) { if (vanish) return false; blinking = false; }
  blinkK++;
  return blinkK % 2 != 1;    // odd = hidden
}
bool get reapable => vanish && blinkK > blinkLen;   // f.z() removal test
```
Reap in `GameWorld.stepRoutes()`'s neighbourhood: `npcs.removeWhere((n) => n.reapable)`.

### 5.5 `GameWorld` wiring + fixed-step order

```dart
final ScreenEffects fx = ScreenEffects();

// onMapLoaded: install the loader defaults
camera..mapPxW = mapCols * kTile..mapPxH = mapRows * kTile
      ..setBoundsPx(0, 0, mapCols * kTile, mapRows * kTile);
camera.snapToPlayer(player);            // f.o(): mode = actor, instant, no ease
```
Replace `updateCamera()` (which currently re-installs full-map bounds every tick and hard-codes follow — both wrong once scripts set bounds/modes):

```dart
/// One 80 ms frame, in the original's order (af.e → f.d → repaint).
void stepFrame() {
  // 1. VM already stepped this frame (engine.tick) — resumes land NEXT frame.
  // 2. Camera integrator.
  final resumed = camera.step();
  // 3. Tremor — writes cam.y raw, after the clamp, on purpose.
  fx.tickTremor(camera);
  fx.tickCycle();
  // 4. Blackscreen state (original runs this in paint; one paint per 80 ms frame,
  //    so binding it to the fixed step is 1:1 — do NOT tie it to render dt).
  final bsResumed = fx.tickBlackScreen();
  resumed?.resume();
  bsResumed?.resume();
}
```
`resume()` after the fact preserves the one-frame latency, since `engine.tick` for this frame has already run.

### 5.6 `main.dart` draw order

```
if (fx.sun) drawImage(sunPng, 0, 0);                     // screen space, z under all
canvas.translate(-camera.x.toDouble(), -camera.y.toDouble());   // integer camera
  … tilemap, actors (skip actor when !tickBlink()) …
canvas.restore();
if (fx.flashOn && fx.frame.isEven)                        // BLACK strobe
  drawRect(0, 0, 240, 320, Color(0xFF000000 | fx.flashColor));
if (fx.bsEnabled) {                                       // letterbox, over the flash
  drawRect(0, 0, 240, fx.bsJ, black);
  drawRect(0, 320 - fx.bsJ, 240, fx.bsJ, black);
}
… HUD / dialogue box …                                    // must NOT shake
```

### 5.7 wcww (M4a) coverage — what M4c actually needs

Present in `map_wcww_wcww.s.txt`: `setCamera` ×6, `setNpcFlash` ×5, `setViewToPlayer` ×2, `setCameraSpeed` ×2, `setBlackScreen` ×2, `setViewToNpc` ×1, `tremorScreen` ×1, `playFlash` ×1. Plus `setMapView(27,13)` reachable via `map_addMoreScript("/map/wcww/message.s", …)` → `map_wcww_message.s.txt:20`.

Absent from wcww — defer: `drawSun`, `setToView`, `setNowCamera`, `setOldCamera`, `cycleTremor`, `setViewToGrid`, `setViewToEnemy`.

`setNpcFlash` is **5/5 wcww-only** and `setCameraSpeed` is **2/3 wcww** — there are no other call sites to cross-check them against.

---

## 6. Do NOT invent / open questions

**Do not invent:**
- `speed` default is **10**, not 4, not 12. Set it in the constructor, not per map.
- Shake amplitude is a **hardcoded 2**, mode a hardcoded 1 — neither is a script arg. Shake modes 2/3/4 are unreachable dead code.
- `playFlash` colour is **always black** and the bar colour is a **hardcoded 0**. No alpha, no fade, no gradient, no white.
- `setBlackScreen` is a **letterbox**, not a fade-to-black. `setNpcFlash` is a **visibility blink**, not a tint.
- Do not use float lerp / different rounding in the camera — the exact-equality arrival test deadlocks.
- Do not merge the two clamps (target→bounds-rect, origin→map).
- Do not reset a phase counter when a flash or tremor starts — both read the absolute free-running frame counter.
- Do not fix the 8 px grid-vs-actor anchoring drift.
- Do not add a timeout, watchdog or rescue to any blocking command.
- Do not add haptics — no vibrator exists in the original.
- Do not shake the HUD/dialogue.

**Open questions (verify against the jar in J2ME Loader / FreeJ2ME before locking):**
1. **`engine/timing.dart:14` says 40 ms; `af.a` is 80 ms.** The camera, tremor, flash and letterbox are all px-or-frames **per 80 ms frame**. At 40 ms every one of them runs 2× too fast. This conflict is pre-existing and unresolved — M4c must settle it or explicitly run the camera/effects on their own 80 ms clock.
2. **Flash duration: `+1` or `+2` frames?** The draw precedes the expiry check, and it depends on whether the script's tick precedes the paint that frame. Unsettled.
3. **Tremor amplitude: 2 px peak-to-peak (baseline ↔ baseline∓2) vs ±2 about centre.** The accumulating model (empty `s.a()`) says 2 p2p, and only that model makes the "net residual 0 for even durations" arithmetic hold — but this was reasoned, not observed. The starting side is arbitrary either way.
4. **`cycleTremor` arg 1 vs arg 3.** The only call is `(3, 60, 3)` — palindromic, so no data can disambiguate. Both readings give identical runtime behaviour for that call. Safe either way; unresolved in principle.
5. **`setMapView` frame counts.** The ease-out law is certain; the resulting durations were not measured.
6. **`al.d()` once per painted frame per NPC?** Not verified across the full NPC draw loop. If some NPCs draw twice or are skipped off-camera, the 6-frame/480 ms blink length shifts. Worth one oracle check on the wcww 18/19/20/21 vanish.
7. **Shake vs clamp at map edges.** The shake writes the origin unclamped; the next relative move re-clamps. May drift asymmetrically. Reasoned only.
8. **`j.a` (the static camera in the draw queue) is null.** The double-subtraction contradiction is strong, but if the letterbox bars or the flash rect ever slide with the camera in the oracle, this is the assumption that broke.
9. **`af.b`/`af.c` = 240/320** are assigned unconditionally in the code read; no device-adaptation path was audited.
10. **The `else`-branch strand** (a non-blocking camera command cancelling a pending blocked `setMapView`) is unreachable in shipped scripts. Reproduce the code path; do not design around it.
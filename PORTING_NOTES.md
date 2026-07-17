# PORTING_NOTES.md — problem → cause → solution log

Hard-won gotchas from porting the engine to Flutter/Flame, written so they are
**not rediscovered the slow way**. Each entry: the visible symptom, the real
cause found in the decompiled source, and the fix (with file paths).

Companion docs: **PLAN.md** (build order / milestones), **FORMATS.md** (binary
contract), **CLAUDE.md** (repo guidance). The meta-lesson threaded through all of
this: **port the actual loader/animator classes bit-by-bit — do not approximate.**
Every time a shortcut was taken (frame "banding", a guessed transition, a made-up
font), it produced a wrong result that cost more time than reading the source
would have.

---

## Prologue presentation (book → preloader → transition)

The prologue is `main_setStart` in `/gamess/start.s`. It is NOT flat text — it is
an animated page-turning book, a native loading screen, and a mosaic dissolve.
Port lives in `game/lib/game/book_scene.dart` (+ `sprite_renderer.dart`,
`mosaic_transition.dart`).

### P1 — Book animation looked "конченая" (broken/flickery)
- **Cause:** I banded the sprite's frames by hand instead of playing its
  animations. The engine's sprite (`ac.java`, created by `j.a(String,String)`) is
  a real animator: each anim has a **type** (`a[e][2]==1` → timed, per-frame
  durations via `h()`; type 0 → one frame per tick) and loops. `af.b(Graphics)`
  drives it as a book: sprite starts on anim 0 (opening); when a page's text
  scrolls off it advances to an **odd "turn" anim** (page-flip, text hidden); when
  the turn reaches its last frame (`ac.b()`) it flips to the **even "hold"**
  illustration and starts the next page. Done when `spr.anim == this.f`.
- **Fix:** ported `ac` → `AnimPlayer` (`sprite_renderer.dart`) and reproduced the
  `af.b` state machine in `BookScene._stepStory`. `this.f` = `2*(pages-1)`.

### P2 — Broken parchment background (black rectangle in the book) "битый фон"
- **Cause:** `renderSpriteFrame` only implemented flips (transforms 0–3).
  `start.sprite` tiles its pages with **module 15 under transform 5 = `TRANS_ROT90`
  240×/frame** (a 20×64 strip rotated to 64×20). Un-rotated strips left gaps.
- **Fix:** implemented all **8 MIDP `drawRegion` transforms** (0 none · 1 flipV ·
  2 flipH · 3 rot180 · 4 mirror_rot270 · 5 rot90 · 6 rot270 · 7 mirror_rot90) in
  `renderSpriteFrame`; rotations swap dest to h×w, so `spriteFrameBounds` swaps too
  (`_swapsWH`). Diagnose new sprites with the transform histogram in
  `game/tool/dump_sprite.dart`.

### P3 — Birds in the illustration were frozen
- **Cause:** I made anims "play once then hold". `ac` anims **loop**, so idle
  illustrations keep animating.
- **Fix:** `AnimPlayer.step` loops; `isLastFrame` still fires each cycle so the
  page-turn sequencing keeps working (timed anims dwell on the last frame for its
  duration, so the check is caught before the wrap).

### P4 — Book was cut off / "не вся помещается"
- **Cause:** I clipped the illustration to the 160×90 parchment panel. The art is
  a full open book ~240 wide that is meant to **overflow** the panel backing.
- **Fix:** draw the illustration UNCLIPPED; the panel (`j.a((byte)1,…)` = plain
  `fillRect`, colour 0xD5B69E) is just a backing behind it.

### P5 — Page-turn jittered
- **Cause:** re-centering the illustration on each frame's own bounds — every
  frame's bounds differ, so the book jumped around.
- **Fix:** a FIXED origin (union of frames 0–15 centred on the panel), reused for
  all frames, so the animation plays in place.

### P6 — Book fast-forwarded / skipped the whole story
- **Cause:** the first `update(dt)` after boot (inflated by asset/font load) had a
  huge `dt` that flooded the fixed-step accumulator; the per-frame step guard then
  drained it slowly, fast-forwarding ~8×.
- **Fix:** clamp `dt` and drop the backlog — `_acc += dt.clamp(0,0.1)` then
  `if (_acc > frameMs) _acc = 0` (PLAN.md F0-S3). `FixedStepper` already did this;
  the book must too. Pacing is the native 80 ms frame (`af.a`), text 2 px/frame.

### P7 — Preloader wasn't the native one
- **Cause:** I invented a spinner. The real loader is `f.b` case 1: a rotating
  hero quote + author, a horizontal progress bar, and an "N%", over sprite **id
  170**. Image ids map through `ah.c[]` (`j.a(int)` → `ah.c[n]`): `ah.c[170] =
  "ui/jindu"` (进度/progress, `ui/jindu.png`, 133×13).
- **Fix:** `BookScene._renderLoader` draws quote+author + `assets/ui/jindu.png`
  bar track + cyan fill + "N%".

### P8 — No / strange transition before the map
- **Cause:** (a) I used a plain black fade instead of the engine's transition;
  (b) once the mosaic started I stopped drawing the loader, so it dissolved over a
  blank screen. The real transition is `ae`: a pixelated mosaic dissolve (16 px
  cells, dot patterns grow 2 px → 16 px block, swept column by column), run
  cover→reveal.
- **Fix:** `mosaic_transition.dart` reproduces `ae`; the loader stays drawn
  BENEATH during cover, and the owner draws the map beneath during reveal
  (`mapVisibleInTransition`).

### P9 — Font: "исходный шрифт"
- **Cause:** the game ships **no font** — `af.java:1257` = `Font.getFont(0,0,8)`
  (device system font, plain, SMALL) → a small **bitmap/pixel** font on 2008
  phones.
- **Fix:** GNU Unifont (period-correct bitmap, Cyrillic+CJK). The full 5.3 MB OTF
  **stalls CanvasKit-web init**, so subset to Latin+Cyrillic+punct → 26 KB
  (`assets/fonts/unifont-ru.otf`, `py -m fontTools.subset`). Applied via
  `kFont`/`bookFontFamily`. See memory `remaster-font`.

---

## Map cutscene (M4a — `wcww.s`)

The map's `.s` script (loaded by `temp_loadMapScript`) is the opening cinematic
+ tutorial: ~1356 statements, ~60 commands. Port: `game/lib/game/cutscene.dart`
(handlers), `dialogue_box.dart` (UI), `i18n/cutscene_ru.dart` (text).

### P11 — Dialogue must block the script, not the frame
- The engine's `af.say`/`toCue`/`toSelectSay` **pause the VM** and resume on
  input. Built on the VM's `ScriptContext.suspend()`/`resume()`: the handler
  suspends the context and stashes it; a tap calls `resume()`; the next
  `engine.tick(nowMs)` runs it to the next block. Drive the engine each frame
  with a real ms clock (sleeps need it); clamp dt (P6) here too.
- `map_setControl(0/1)` is driven BY the script (0 in the cinematic, 1 at the
  end) — don't force `control = true` on map load.

### P12 — Translation keys vs runtime emphasis codes
- `main_say` strings embed emphasis codes: control bytes `\x02`/`\x00` at
  runtime, rendered as literal `\2`/`\0` in the disassembly. Neither matches the
  other. Fix: key `cutsceneRu` on `normCutscene(s)` which strips BOTH
  (`[\x00-\x1f]` and `\\[0-9]`), and normalise at lookup. Only ~3 of 50 lines
  have codes, but a byte-exact map would silently miss them.
- Dialogue is Russian: `i18n/cutscene_ru.dart` is GENERATED
  (`tool/gen_cutscene_ru.dart` from `tool/i18n_src/*.json`) — edit the JSON.

### P14 — UI panels are ASSETS (`am` + `/ui/kN.ini`), never hand-drawn
- **I invented the dialogue panel twice** (rounded corners, made-up colours) —
  wrong both times. The engine's boxes are the **`am` class** (ported to
  `game/lib/game/ui_frame.dart`) loading a **`/ui/kN.ini` 9-patch**:
  `Image=`, 4 corners `A<c><f>=(x,y,w,h)`, 4 borders `B<b><f>=(x,y,w,h,offset)`,
  `ISGROUND` + `C0..Cn` fill colours. The `.ini` is **plain ASCII with GBK
  comments** — NOT UTF-16 like the map `.ini`s (decode Latin-1/GBK, not UTF-16).
- `am.d()` draw order: **ground fill → TILED borders (repeat + partial
  remainder, not stretched) → corners on top**. Known frames: `ui/k1..k6`.
- The **dialogue box is `/ui/k6.ini`** (`b.a()`), interior `C0 = 0xA65B4E`.
  Geometry from `af.a(String,int,int,boolean)`: `x=4, w=af.b-8 (232),
  h=lineH*3+16, y=af.c-lineH*3-5-16` (or `y=5` for `sayUp`), padding `l=8`.
- Also from the source, not invented: the **speaker name** is split at the
  fullwidth colon `：` and gets **its own k6 plate above the box**; the advance
  marker is the animated **`/ui/next.sprite`** at `(x+w-10, y+h-8)`; text is
  **typed out** progressively in 3 paging lines (`b.a(Graphics)`); `\N` are
  **colour codes** into `b.java`'s palette
  `{0xFFFCCC, 0xFFFF00, 0x00FFFF, 0x00FF00, 0xFF00FF, 0xC0C0C0, 0x00FFFF,
  0xFFFFFF, 0}` — so `\2…\0` = a cyan highlight, default cream `0xFFFCCC`.

### P15 — Long dialogue was silently TRUNCATED (no typing, no paging)
- **Symptom:** a `main_say` line longer than 3 wrapped lines showed its first 3
  lines and the rest was never seen — a tap resumed the VM and the box closed.
  Text was being lost, not merely mis-styled.
- **Cause:** `DialogueRenderer.render` accepted `revealed`/`page` params but
  **nobody ever drove them** (`main.dart` always rendered `page: 0`), and
  `advanceDialogue()` resumed the script on the first tap. The `b` class is not
  a passive renderer — it **owns the text state machine**:
  - `b.a(String)` lays the text out and resets `i` (page top), `h` (lines
    started), `a[]` (per-line revealed chars), `k` (total lines);
  - `b.a(Graphics)` **types one char per 80 ms frame** (`a[n6]++` per call) and
    sets `d = true` when the last char is drawn;
  - `b.f()` is the tap: **not yet full → fill the page** (`h = g`, `a[i..] = j`);
    **full + more lines → page** (`i += g`, `h = 1`); **`d` → close** (`e = 4`).
  - `b.c(Graphics)` case 3: a select list only appears once `d` is set — the
    choices must NOT show while the question is still typing.
- **Fix:** the state moved INTO `dialogue_box.dart` (as in the original — `b` is
  layout+draw+input): `sync()` / `step()` / `advance()` / `atEnd` /
  `pageComplete`, driven from `main.dart` on the 80 ms frame
  (`DialogueRenderer.frameSec`, clamp dt + drop backlog per P6). Covered by
  `test/dialogue_box_test.dart` (the load-bearing one: **no line is lost across
  the pages**) and the `golden_dialogue_typing` / `golden_dialogue_page2` shots.
- **Deliberate deviation (the one place 1:1 is impossible):** the engine lays
  text on a **fixed CJK cell grid** — `j = (boxW - 2*pad) / charW` chars per
  line where `charW = af.b + 1` and `af.b = font.stringWidth("宽")`
  (`af.java:1259`). It works only because every Chinese glyph is one cell wide.
  Cyrillic is half-width, so that grid gives ~16 chars/line and absurd gaps.
  We word-wrap by measured width instead (CLAUDE.md's "text layout is
  metric-driven — re-tune after translation"). Timing, paging and tap semantics
  stay bit-for-bit.

### P16 — "Bugs" measured by eyeballing a downsampled screenshot are fiction
- **Symptom:** a "stray k6 panel on the long-text path" was chased for a while,
  complete with a derived geometry (`x=4, w=232, y≈57, h≈197`) and a theory
  ("a second frame draw with wrong y/h").
- **Cause:** the whole thing came from **looking at a 240×320 PNG scaled down in
  the transcript**. No such draw existed.
- **Fix / method:** measure, don't squint. Two cheap moves settle it in seconds:
  a **spy subclass** over `UiFrame.draw` printing every `(x,y,w,h)` (it showed
  exactly 2 identical calls for short AND long text), and a **pixel scan** of
  the golden for the frame's ground colour `0xA65B4E` (it appeared only at
  `y=252..310` — the plate and the box, nothing else). Both disproved the
  "artifact" outright, and the scan then surfaced the REAL bug (P15: the text
  was cut at 3 lines). Derive geometry from the source constants, then verify
  against pixels — never from an eyeballed thumbnail.

## NPCs + routes (M4b — `al` / `x`)

Port: `game/lib/game/actor.dart` (`Actor` = `al` + the movement half of `x`),
handlers in `world.dart`, art/rendering in `main.dart`.

### P17 — The facing convention was INVENTED and wrong (U/D swapped)
- **Cause:** `world.dart` carried `0 down · 1 up · 2 left · 3 right` labelled
  "(Tier-0 convention)" — i.e. made up, and `world_test` had frozen it in.
  `al.f()` assigns `this.j` per route letter: `'U' → 0`, `'D' → 1`, `'L' → 2`,
  `'R' → 3` (CFR prints the first two as `(ac)false`/`(ac)true`). So `map_
  setPlayerTo(4,27,0)` means **facing UP**, which the port drew as down.
- **Fix:** `Dir.up/down/left/right = 0/1/2/3` (`actor.dart`), `movePlayer` and
  the test updated. Matters now that facing selects the anim.
- **Anim tables (derived, then verified):** stand `D=0, L=1, U=2, R=3`,
  **walk = stand + 4**. Both fall out of `al.f()` twice over (the `count == 0`
  turn cases and the collision branch re-derive the same mapping), and the real
  sprites agree: `shibing.sprite` anims 0–3 are the 4 idle loops, 4–7 the 4 walk
  cycles. **But** some NPCs (`smir.sprite`) ship exactly ONE anim — clamp the
  index or they throw.

### P19 — The hero sprite is `/actor1.sprite`, and it is NOT guessable
- The obvious guess from `wcww.s` is wrong: `/djg.sprite` / `/djgw.sprite` are
  there, but they belong to **NPC 18** (`map_addNpcSprite(18, …)` attaches a
  *secondary* sprite to `al.k`, not a player). `/tanhao.sprite` is the "!" bubble.
- The player is built in `f.java p()`: an **`aj`** (not an `al`) from
  `j.a("/actor1.sprite", "/actor1.png")`, plus `/sword.sprite` frame `sword2_0`
  and `/effect.sprite` `effect` as overlays, `q = 20, r = 10`. It becomes the
  player via `f.b(aj)` → `a = aj2`. The same static is what
  `map_setPlayerTo` moves: `f.a(int,int)` → `a.c(x*16 + 16/2, (y+1)*16)`.
- Sword/effect overlays are combat-only — deferred to M4e; `actor1`'s own
  anims 0–7 cover walking. `golden_actors` renders hero + NPC in all 4 facings,
  standing and walking: column 0 shows the BACK and column 1 the FACE, which is
  the visual proof of P17's `U=0 / D=1`.

### P18 — A route BLOCKS the script (the same suspend/resume as dialogue)
- `map_setNpcRoute(route, block, walkFlag, id)` — note **id is LAST** here
  (f.java pops it first, then hands the rest to `al.a(i,"setRoute")`); every
  other npc command takes id first. `block=1` → `al` stashes the context and
  calls `i.a(false)` = suspend; when the last leg lands, `al.f()` does
  `this.b.a(true)` = resume. `map_setPlayerRoute(route, block, walkFlag)` is the
  same minus the id, and additionally drops control (`a = false`).
- **Consequence for tests:** ticking only the VM **deadlocks** the cutscene, and
  `engine.idle` is *true* while an actor walks — so "idle" alone is not a stop
  condition. `cutscene_test` now pumps `engine.tick` **and**
  `world.stepRoutes()` on the 80 ms frame, and `GameWorld.anyWalking` is the
  extra guard. A test asserts the gate directly: VM-only ticks make no progress.
- Route format: `<dir><count>` pairs, count a single digit 0–9 (`al.f()` reads
  `charAt(0)`/`charAt(1)`); **count 0 = turn in place, no move**. Movement is
  per-axis toward the pixel target at `x.n`/`x.o` px per frame, **default 6**
  (`x.java`), landing exactly via `Math.min(pos+speed, target)`.
- Arg orders come from f.java's pops, which run in **reverse push order** —
  always confirm against the real bytecode in `reverse/scripts/map/*.txt`
  (e.g. `map_addNpc(id, sprite, png, label, tileX, tileY, dir)`), and remember
  many `addNpc` calls sit behind event-flag branches, so a fresh run spawns only
  a subset (don't assert on a specific id).

### P13 — Workflow `args` must be a real JSON value, not a string
- Passing the 50 lines to a translation Workflow, `args` arrived **stringified**;
  `lines.slice()` chopped the JSON *string* into char-slices → 240+ garbage
  agents, ~10M tokens wasted, then a crash on `lines.map`. Either pass `args` as
  an actual array (verify it's not re-encoded) or guard with
  `typeof args === 'string' ? JSON.parse(args) : args`. For ~50 short lines,
  translating by hand was faster and safer than orchestrating.

## Cutscene camera + screen effects (M4c — `f.e()` / `f.y()` / `f.I()` / `f.g()`)

Port: `engine/camera.dart` (rewritten), `game/effects.dart`, `game/camera_fx.dart`.
Spec came from a 36-agent read of the source, every claim re-checked by a
skeptic against the bytecode (several first-pass claims were refuted).

### P20 — Camera names lie; read the code, not the name
- **`map_setCamera` does not move the camera.** It writes a **bounds RECT**:
  four shorts, each `arg * 16` (`f.java:1515-1519`) — tiles → px. 45 calls, all
  with `a0<=a2 && a1<=a3`.
- **`map_setCameraSpeed` default is 10**, from f's static init (`a = (byte)10`).
  The port had an invented `speed = 4`. Only 3 calls exist game-wide (8/12/30).
- **`map_setControl(1)` is also a camera command** — it re-attaches the camera to
  the player (`this.a((x)a, i2, false)`); that is how the camera is handed back
  after a pan, 103× across the game. `setControl(0)` only clears the flag.
- **`map_setBlackScreen` is a cinematic LETTERBOX, not a fade** — two opaque
  black `fillRect`s (colour is a hardcoded 0), growing by `stepPx`/frame.
  **Close** resets the bars to 0 and grows to `K`; **open** decrements BOTH `K`
  and `J`, so `targetBarPx` is the amount to RETRACT and the resting height is
  `J - K`. That is how `(1,1,160,5)` → `(1,0,110,5)` leaves a 50 px letterbox.
- **`map_playFlash` is a black STROBE, not a white flash** — fills the screen on
  EVEN frames only (6.25 Hz). All 3 calls pass `"000000"`.
- **`map_setNpcFlash` is a visibility BLINK, not a tint** — no colour at all: odd
  draws are skipped, and with `vanish` the NPC goes invisible and `f.z()` then
  deletes it. `map_setNpcFlash(1,5,1,18)` = "blink NPC 18 for 6 draws, then
  remove it".
- **`map_tremorScreen(duration)` takes only a duration** — the dispatch is
  `f.a(1, 2, e())`, so mode 1 and amplitude 2 are **hardcoded**. It is a
  constant-amplitude square wave on **camera Y only**, flipping every 80 ms
  frame: no randomness, no decay, no X axis. It bypasses both camera clamps
  (raw field write). Shake modes 2/3/4 exist in the switch but nothing ever
  assigns them — dead code, don't port. **There is no device vibrator anywhere
  in the game** — do not add haptics.

### P21 — The camera integrator must be INTEGER or blocking pans hang
- `f.e()` (f.java:470-507) is: target → **clamp #1** (the `setCamera` rect) →
  step → `s.a()` **clamp #2** (the MAP) → `if (cam == target && blocked != null)
  resume`. **The two clamps are different and must stay separate.**
- Motion has three phases, not an ease: `|rem| >= 2*speed` → step **= speed**;
  `|rem| < 2*speed` → step `= |rem|/2` (integer); `n <= 2` → **step the full
  remainder** (exact snap). The snap is what makes the `==` arrival test fire —
  **a float lerp or different rounding deadlocks every blocking `map_setMapView`
  forever**, since nothing times it out. Keep everything `int`.
- Blocking here is the same `suspend()/resume()` contract as dialogue (P11) and
  routes (P18): the shared gate is `f.a(i, boolean)` (f.java:274-281). Only
  **`map_setMapView`** and **`map_setBlackScreen`** actually block in the shipped
  game; `setViewToPlayer`/`setViewToNpc` take a flag but every real call passes 0.
- The VM steps BEFORE the camera each frame (`af.e()`), so a context resumed by
  an arrival runs on the NEXT frame. `GameWorld.stepFrame()` preserves that.
- Faithful oddity kept: the `else` branch of the gate drops a pending context
  **without resuming it**, and grid targets use `16*P+8` on both axes while the
  player anchor is `(x*16+8, (y+1)*16)` — an 8 px vertical settle. Don't "fix".

## Tutorial input (M4d — `ap` + `map_setTeachKey`)

Port: `engine/input.dart` (`Keys` = the `ap` mask, F0-S5), the handler in
`camera_fx.dart`, the gate in `world.dart`.

### P23 — The key table is DATA (`/config.ini`), and a "direction" is two bits
- `ap` holds ONE int mask: bit `i` = the key at index `i` of a table is down.
  The table is **not code** — `af.a()` reads it from **`/config.ini`**
  (`ap.a[i] = config.get("" + i)`, 20 entries):
  `1..10` = `'0'..'9'` (so index = digit+1), `11='*'`, `12='#'`,
  `13..17` = UP/DOWN/LEFT/RIGHT/FIRE (device codes −1..−5), `18/19` = the soft keys.
- So the engine's constants **decode**, they are not magic: `UP = 8200 =
  bit13|bit3` = the D-pad up **OR** the `'2'` key. Same shape for
  DOWN/LEFT/RIGHT/FIRE. All ten `setTeachKey` masks were checked against the
  table and every one matches.
- **`ap.b(int)` is DESTRUCTIVE** — it tests *and clears* the bit. That is how
  the engine gets edge-triggered menus out of a level-triggered mask. `ap.a(int)`
  is a pure peek. **The teach check uses the raw field (`(ap.a & n) == 0`), i.e.
  peek — porting it as a consume would break the "press all four" mode.**
- Bit 0 is a **"nothing is down" flag**: `keyPressed` clears it, `keyReleased`
  sets it (`ap.a()` = `(a & 1) == 0`). The idle mask is therefore `1`, not `0`.

### P24 — `map_setTeachKey` blocks the VM but ENABLES control
- `map_setTeachKey(key1..keyN, N, requireAll)` — variadic; the Java pops
  `requireAll`, then `N`, then N key strings. Real calls (all in `wcww.s`):
  `map_setTeachKey("2","4","6","8", 4, 1)`, `("5", 1, 1)`, `("0", 1, 1)`.
- It **always blocks** (`this.d = i2; i2.a(false)`), and — opposite to
  `setPlayerRoute` — it **turns control ON** (`this.g = a; a = true`), because
  the player has to be able to press what is being taught. It also aims the
  camera at the player and shows hint image **id 46 = `key`** (`/key.png`).
- **`requireAll` is 1 in all three real calls**, and it changes the whole
  meaning: each pressed key is **removed from the list** and the script resumes
  only when the list empties → *"press up, down, left and right"*, not *"press
  anything"*. With `0`, any single taught key releases it.
- **Faithful asymmetry — do not "fix":** only the any-key branch restores
  control (`a = this.g`) and frees the hint (`j.c(46)`); the all-keys branch
  resumes the script and does neither.
- **Deviation (remaster):** the original's teach is keypad-only. Touch taps
  synthesize the matching key bit for one frame (`Keys.tap` + `endFrame`) so the
  tutorial is passable without a keyboard.

### P25 — The sprite loader was DISCARDING every hitbox (758 frames)
- **Symptom:** none yet — combat had not been reached. It would have surfaced as
  "attacks never connect" and cost a day of debugging the wrong system.
- **Cause:** `formats/sprite.dart` read a frame's group-2 and group-3 shorts and
  threw both away under a `// aux` comment. That label was a **guess**. Group 2
  is the frame's **collision rects**: `ac.a()` (ac.java:302-312) takes the FIRST
  of them as the hit volume, and `ac.a(ac)` (ac.java:407-414) AABB-tests two
  sprites' current rects offset by their world positions.
- **Scale (measured, not estimated):** **52 of 106 sprites / 758 frames** carry
  hit volumes. Group 3: **0 of 106** — unused by every shipped sprite, so
  skipping it is correct (it must still be consumed to stay aligned).
- **Fix:** keep them (`SpriteFrame.rects` / `rect0`), plus `aabbOverlap` and
  `spritesCollide` in `sprite_renderer.dart`. `t.a(int ×8)` (t.java:383-388) is
  **inclusive** (`<=`, so touching boxes hit) and short-circuits on a zero w/h —
  port it literally.
- **A zero w/h means "cannot hit this frame"** — that is how the engine gates
  damage to a swing's active frames rather than by a timer. `effect.sprite` has
  both live and empty volumes, which is the shape that model predicts.
- **The data settles what the sword does:** `sword.sprite` has **ZERO** hit
  volumes across 138 frames, so the blade cannot be the hitbox — the player's hit
  volume is the `effect.sprite` overlay. `SPRITES.md` now carries a hitbox
  column, so this is checkable without re-deriving it.
- **Asset gotcha:** `sword.sprite` ships **no `sword.png`**. `f.p()` loads it as
  `j.a("/sword.sprite", "sword2_0")` — the 2nd arg is a base **NAME**, not a
  path (`sword2_0.png`; 9 `sword*_*.png` variants exist for the weapon tiers).
- **Method note:** this was found by *measuring the loader against the format*,
  not by reading the port. Any `// aux` or `// unused` on a field you did not
  identify is a bug waiting for the milestone that needs it.

### P26 — Skills/effects (`ao` + `f.a(IILx;I)V`): five traps the names set up

The M6-C port of `map_playSkill`/`map_npcPlaySkill`/`map_addNpcEffect`
(`game/lib/game/skill_effect.dart`). Every one of these was only visible in
bytecode — CFR renders ~10 different `ao` fields as `this.a`/`this.f`.

- **`grep "toEffect" f.java` finds nothing** because the dispatcher strips the
  `main_`/`map_` prefix before comparing (`f.a(i,String)` matches `"playSkill"`,
  not `"map_playSkill"`) — and `main_*` commands live in **af**, not f
  (af.java:822). Grep for the SUFFIX when hunting a handler.
- **`map_addNpcEffect(id, n)`'s `n` is a LOOP COUNT, not an effect id.** The
  anim is the constant **12** of `/skill12.sprite` for every call
  (f.java:1812-1819 → `a(0, 12, target, n)`); `n` lands in `ac.b:B`, the
  cycles-before-removal counter. The goblins' 3/4/5/6 are staggered *durations*.
- **`t.a(int)`'s sine has period 1000** (milli-turns; quadrant folds at
  250/500/750 + a 2-term Taylor, t.java:35-55) — but `ao`'s angle tables ARE in
  degrees: every call converts with `1000*deg/360`. Port both halves verbatim
  and diff against a JDK oracle (`skill_test.dart` bakes the vectors).
- **`t=0` skills are NOT an overlay.** Everything draws through `j`'s
  depth-sorted command queue; skill copies pass their screen y as the key on
  BOTH paths (world array for t=1, `ao.a(Graphics)` for t=0), so they y-sort
  with the actors either way. The **effect entities** are the overlay — they
  enqueue at constant key **2000** (f.java:6100-6112), above every actor.
  (First drafted as "t=0 → draw on top"; an adversarial bytecode re-check of
  `j.a`/`j.b`/`ac.a(III)` refuted it before it shipped.)
- **`playSkill` is fire-and-forget but its ao is NOT ticked at dispatch** — it
  sits in a static slot until the player's cast anim completes a cycle
  (`aj.k()` state k==3: anims 28-31, or 32-35 for `time≠0` channels, by
  facing; the finish restores the pose via `f.C()`). `npcPlaySkill` enqueues
  immediately and never poses the NPC — the script cartoons the caster itself.
  Placement always runs AT dispatch, so copies snapshot the cast-time position.

### P27 — Free-roam movement was still the M3 tile-teleport stub

- **Symptom (user-reported, live):** the hero "jumps by cells" instead of
  walking, and the sword freezes — because `movePlayer` did `tileX += dx` per
  key EVENT and the body never left its stand anim.
- **The original** (f.java:736-763 + al.java state 1 + f.a(x,dx,dy) at
  :884-1005): a held key, POLLED each 80 ms frame, sets facing + walk anim and
  moves **4 px/frame** (`aj.java:111-112` — the player overrides x.java's 6 px
  NPC default; scripted player routes use the same 4!). The move substeps
  `max(remaining, 4)` px; X probes the map at the leading edge's top+feet
  corners, Y at left/center/right (`f.b`→`f.c`: walkable = BSET attr byte
  `a != 0`, per-LAYER); a block snaps flush against the recorded edge
  (`f.f[4]`) and leaves a slide hint `x.l` — the next thing state 1 does is
  **sidestep around the corner**, playing the slide direction's walk anim.
- **Entity blocking:** the player collides with the NPC vector (padded edges
  top−3/bottom+2/left−1/right+2, f.java:586-589) but **NOT with enemies** —
  f.java:533 tests the enemy vector only for enemy movers. Do not "fix" that.
- **Port:** `world.stepPlayerWalk()`/`_walkStep`/`_movePixel`/`_tileWalkable`
  (world.dart), `TileMap.cellWalkable` + retained layers/tilesets,
  `Actor.manualWalk/slideAnim/movedClear/slideHint`. Keyboard/touch now only
  feed the MIDP mask; the fixed step consumes it. `walk_test.dart` runs the
  probes against the real wcww layers.

## Verification

### P10 — Browser preview screenshots hang; engine sometimes won't attach
- **Cause:** the Flame loop animates continuously so CanvasKit never idles
  (screenshot times out after the first interaction); and `flutter run web-server`
  + dwds intermittently fails to attach (`_JsonMap` client error), unrelated to
  app code. A newly-added large asset also 404s until a clean server restart.
- **Fix / workflow:** verify with **offline golden rendering** —
  `game/test/render_golden.dart` renders `BookScene`/map frames to PNGs headlessly
  (can `FontLoader` the real font); it caught a panel-over-illustration draw-order
  bug and the black-gap. Plus dev fast-paths `?scene=book` / `?scene=map` in
  `main.dart` for a single fresh-navigate live capture. See memory
  `visual-verification`.

---

### P22 — The frame is 80 ms; the port's 40 ms was an assumption, now RESOLVED
- **Was:** `timing.dart` shipped `kLogicalTickSeconds = 0.040` with the comment
  *"the exact target frame-ms sits behind obfuscated static init … could NOT be
  pinned by static analysis. 40 ms (25 fps) is the ASSUMED J2ME-era default"*.
  Every speed in the game is px/**frame**, so a wrong step runs the whole game
  at the wrong speed — the book already hard-coded 80 ms to compensate, leaving
  two clocks in one port.
- **Why it stayed unpinned:** the sleep in `af.run` reads `(long)a`, and the
  obvious `static long a` in `af` is only ever `System.currentTimeMillis()` (an
  input timer) — searching for the long finds nothing. The **cast** is the tell:
  the frame target is a **short**. Bytecode: `getstatic Field a:S; i2l; lcmp`.
- **Resolved [S]:** `af.java:43` — `public static short a = (short)80;`, and the
  class's static init is literally `bipush 80; putstatic Field a:S`. It is
  re-asserted as 80 at `af.java:384` and `af.java:686`. The loop is
  `e()` → `repaint()` → `sleep(a - elapsed - 2)`.
- **The only exception is not a baseline:** `af.a(Graphics,int,int)` (a radial
  burst effect) drops the frame to **200 ms** while its own counter is in
  `[150,170]` and restores 80 otherwise — a deliberate slow-motion beat, not
  device adaptation. Out of scope until that effect is ported; do not
  generalise it into the clock.
- **Fix:** one source of truth — `kFrameSeconds = 0.080` / `kFrameMs = 80` in
  `engine/timing.dart`. `BookScene.frameMs` (misnamed: it is SECONDS) and the
  dialogue typewriter now alias it, and `main.dart`'s dead `FixedStepper` field
  is gone. `m0_test` asserts the constant with its citation.

## Open follow-ups (noted, deferred)
- **Layer depth:** the map's `s.a(Graphics)` is a **multi-pass** renderer
  (`this.a % 3` selects tile vs sprite passes) — `layer_1` is a foreground layer
  drawn around sprites. The port bakes both layers flat under the player; proper
  foreground layering belongs with the sprite/actor system (M4/M5).

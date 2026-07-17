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

### P13 — Workflow `args` must be a real JSON value, not a string
- Passing the 50 lines to a translation Workflow, `args` arrived **stringified**;
  `lines.slice()` chopped the JSON *string* into char-slices → 240+ garbage
  agents, ~10M tokens wasted, then a crash on `lines.map`. Either pass `args` as
  an actual array (verify it's not re-encoded) or guard with
  `typeof args === 'string' ? JSON.parse(args) : args`. For ~50 short lines,
  translating by hand was faster and safer than orchestrating.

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

## Open follow-ups (noted, deferred)
- **Layer depth:** the map's `s.a(Graphics)` is a **multi-pass** renderer
  (`this.a % 3` selects tile vs sprite passes) — `layer_1` is a foreground layer
  drawn around sprites. The port bakes both layers flat under the player; proper
  foreground layering belongs with the sprite/actor system (M4/M5).
- **Frame time reconciliation:** the book uses 80 ms (`af.a`); `game/lib/engine/
  timing.dart` still assumes 40 ms for the game step — verify both against the
  J2ME oracle.

# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repository is

A **reverse-engineering workspace + an in-progress port** of an obfuscated J2ME (MIDP-1.0 / CLDC-1.0) mobile game, **"真魔兽无双DOTA英雄" / "Heroes Of Warcraft DOTA"** (action-RPG, vendor PFUmobile, J2ME Polish 2.0.1, 2008).

**Goal:** a Russian-language remaster on **Flutter + Flame**, living in `game/` (package `toxic_rpg`). There is no original source — everything derives from the compiled, obfuscated `.jar`, which is also the **parity oracle** (run it in J2ME Loader / FreeJ2ME and diff behaviour).

Git is on `main`. `game/` builds and has ~65 tests. No Android SDK is installed (fine for `flutter test`; needed for APK builds).

## The one rule that matters: port 1:1 from the source

**Do not invent styles, frames, animations, timings, or layouts. Read the decompiled class and port it.** Every time this was skipped it produced visibly wrong output and cost more time than reading would have:

- UI panels/borders are **assets**, never hand-drawn — the `am` class loads a `/ui/kN.ini` 9-patch (see `PORTING_NOTES.md` P14).
- Animations come from the sprite's own anim table via the `ac` player, not hand-rolled frame ranges (P1/P3).
- Fonts, colours, geometry and frame timing all have concrete values in the source (`b.java` palette, `af.a = 80` ms, `Font.getFont(0,0,8)`).

When something looks wrong, the answer is almost always in `reverse/decompiled/` — go read it.

**Planning / reference docs (read before porting):**
- **`PLAN.md`** — stepwise plan (F0–F9) + **"Build order"** milestones (M0–M6) and the locked VM/coord/save contracts. Live progress checkboxes.
- **`PORTING_NOTES.md`** — problem → cause → solution log of gotchas already hit (SPRX rotate transforms, the `ac`/`af.b` book animator, `ae` mosaic transition, dt-clamp fast-forward, UI-frames-are-assets, font/CanvasKit limits). **Read before touching UI/animation.**
- **`FORMATS.md`** — authoritative binary contract for the Dart loaders, transcribed from the real loader classes (**exact per-field endianness — do not assume a global one**).
- **`SPRITES.md`** — GENERATED inventory of all 106 sprites (modules/frames/anims, transform histogram). Tells you which MIDP transforms and anim types you must support. Regenerate: `dart run tool/gen_sprite_catalog.dart`.

**⚠ Load `.s` scripts from `reverse/converted/scripts/`** (the `.rc`-unpacked, authoritative copies), **not** the loose `heroes-of-warcraft-dota/gamess/*.s` — those can be stale (loose `mainmenu.s` is an older 1588-byte build missing content).

## Commands

**Flutter is NOT on PATH** — prepend it first (paths contain a space, so quote them):

```bash
export PATH="/c/Users/devpx/flutter/bin:$PATH"   # bash;  PowerShell: $env:PATH = "C:\Users\devpx\flutter\bin;" + $env:PATH
cd "C:/Users/devpx/workspace/toxic rpg/game"
```

```bash
flutter test                                  # all ~65 tests
flutter test test/vm_test.dart                # one file
flutter test --plain-name "camera eases"      # one test by name substring
flutter analyze lib/                          # lint — lib/ is CLEAN (exit 0); CI (--fatal-infos by default) enforces it

# Visual verification — renders scenes to PNGs headlessly (a generator, not pass/fail).
# Use this instead of the browser: the preview pane hangs on the animating CanvasKit app.
flutter test test/render_golden.dart          # → PNGs in the scratchpad dir (path is in the file)

# Generators / inspectors (all from game/)
dart run tool/gen_sprite_catalog.dart         # → ../SPRITES.md
dart run tool/dump_sprite.dart ../heroes-of-warcraft-dota/start.sprite   # frames/anims + transform histogram
dart run tool/gen_cutscene_ru.dart            # regenerate lib/i18n/cutscene_ru.dart from tool/i18n_src/*.json
```

**Running the app:** dev server config is in `.claude/launch.json` (`game-web`, port 8090). `main.dart` honours dev query params: **`?scene=map`** boots straight into the wcww map and **`?scene=book`** into the prologue book — one fresh-navigate screenshot then captures that scene (the pane usually only survives the first capture).

**RE toolchain** — JDK 25, single-file source execution, run from the workspace root:

```bash
javap -p -c "heroes-of-warcraft-dota/f.class"                      # inspect an obfuscated class
java -jar reverse/cfr.jar "heroes-of-warcraft-dota" --outputdir reverse/decompiled
java reverse/tools/RcDump.java "heroes-of-warcraft-dota" reverse/scripts   # unpack .rc + disassemble .s
java reverse/tools/EveDump.java "heroes-of-warcraft-dota/map" > reverse/scripts/evedump.txt
java reverse/tools/RngRef.java > reverse/converted/rng_ref.txt   # the JDK vector test/rng_test.dart diffs
grep -rhoE "api [a-zA-Z_]+" reverse/scripts --include="*.txt" | sed 's/^api //' | sort | uniq -c | sort -rn
```

**The JDK is a real oracle for anything numeric.** `java.util.Random`, integer
maths and `Math.abs` overflow are all reproducible offline — write a 5-line Java
reference and diff it, rather than reasoning about Java semantics from Dart
(`reverse/tools/RngRef.java` is the template). This is separate from the *game*
oracle (running the jar in J2ME Loader), which is still not stood up (F0-S6).

**Python: use `py`, never `python`.** Python is installed (3.14 default, 3.12
also registered — `py -0` lists them), but `python`/`python3` resolve to a
Microsoft Store execution alias that fails, because `…\Microsoft\WindowsApps`
precedes the real install in PATH. Also: never pass text containing backticks
through `py -c "…"` in a double-quoted Bash string — Bash eats them as command
substitution. Use a `<<'EOF'` heredoc, or Write/Edit for docs.

## Original game architecture (the crux)

A single-threaded MIDlet whose content is **entirely data/script-driven**, not hard-coded.

**Runtime spine:** `basic.BeginMidlet` → `af` (Canvas + Runnable game loop: tick → repaint → sleep to a fixed **80 ms** frame, `af.a`). Screens subclass `v`; `f` is the ~7,200-line battle god-class; `ad` the map/menu screen. Key UI classes: **`b`** (dialogue box), **`am`** (UI 9-patch frame), **`ac`** (animated sprite player), **`ae`** (mosaic transition).

**Two script subsystems drive ~all gameplay — reimplementing them IS the port:**

1. **Compiled `.s` VM.** A stack machine (`push`/`api`/`return`/jumps) dispatching **~229 named API commands** into the engine via `y.a(i, String)`, implemented across screen classes. Groups: `map_*` (146), `main_*` (52), `note_*`, `event_*`/`temp_*`/`bm_*`. Hottest: `main_say` (×565), `map_addEnemy` (×515), `main_toCue` (×332).
2. **Map event triggers.** `.eve` cells (coordinate-anchored) launch `.s` scripts; `.obj` records place sprites. Missions/cutscenes/dialogue/spawns are all authored here — almost no gameplay logic exists outside scripts.

**Binary formats** (uncompressed, unencrypted; per-field endianness — check `FORMATS.md`/the tools, not magic-string greps):

| Ext | Magic | Purpose |
|-----|-------|---------|
| `.sprite` | `SPRX` | modules → frames (signed offsets, MIDP transforms) → anims; pairs 1:1 with an indexed `.png`. A frame's **group-2 rects are its hit volumes** (`ac.a()`), not metadata — zero w/h = "cannot hit this frame" |
| `.rc` | `RC` | packed script archive (`map.rc`, `npc.rc`, `gamess.rc`) — holds **only** the 163 `.s` scripts |
| `.db` | `DB` | balance tables (`gamedb/`); loader `u.java`. Endianness is **per-file, from a flag byte**; data is **row-major**; values come out unsigned+stringified |
| `.lay` / `.set` | `BLAY` / `BSET` | tilemap layers (2 bytes/cell: attr/flip + index) / tileset + collision flags |
| `.obj` / `.eve` | `BOBJ` / `BEVE` | object placements / event triggers → script paths |
| `.plte` | — | runtime palette-swap tables; pre-baked in `reverse/converted/recolored/` |
| `/ui/kN.ini` | — | **9-patch UI frame defs — ASCII + GBK comments, NOT UTF-16** (map `.ini`s are UTF-16LE) |

## Port architecture (`game/`)

The port mirrors the original's structure: **the scripts are the control flow; Dart supplies handlers + renderers.** Do not hand-write a scene state machine — the boot chain drives it:

`begin.s` → `mainmenu.s` → `start.s` (prologue book + `map_loadMap`) → `/map/<id>/<id>.s` (map cutscene).

- **`script/`** — `s_module.dart` (loader), `vm.dart` (`ScriptEngine` + `ScriptContext`), `value.dart`. Trace-parity-tested against real bytecode.
  - `engine.tick(nowMs)` runs each context to its next yield. **`runToIdle()` only works for scripts that return** (boot/menu); a cutscene that blocks must be ticked with a real wall-clock each frame.
  - **`ScriptContext.suspend()` / `resume()` is the only way to block a script on UI** (dialogue, teach-keys, camera arrival). A handler suspends and stashes the context; input resumes it.
  - **An unregistered command makes `dispatch` throw** — handlers live in two places: `registerGameHandlers` (`game/world.dart`: map/player/flags/save) and `registerCutsceneHandlers` (`game/cutscene.dart`: dialogue + arg-consuming stubs for the not-yet-ported commands).
- **`game/`** — `tile_map.dart` (BLAY+BSET → one flattened image), `sprite_renderer.dart` (`renderSpriteFrame` + `AnimPlayer`, the `ac` port), `ui_frame.dart` (`am`/`kN.ini` 9-patch), `book_scene.dart` (prologue book/loader/`ae` transition), `dialogue_box.dart` (the `b` class port), `mosaic_transition.dart`, `world.dart` (`GameWorld` + dialogue state).
- **`formats/`** — Dart loaders, golden-tested against Java-exported vectors (`reverse/tools/Export.java`).
- **`state/`** — 3-tier save (per-slot / meta / in-RAM event) mirroring `f.java`; progression is **flag-based** (`event_setLabel`), the VM state is never serialized.
- **`i18n/`** — `prologue_ru.dart` (hand-written), `cutscene_ru.dart` (**GENERATED** — edit `tool/i18n_src/*.json`, then `gen_cutscene_ru.dart`). Keys are normalized to strip the engine's inline `\N` colour codes.
- **`main.dart`** — renders everything in the **240×320 design space** (letterboxed to integer-ish scale), owns the boot/scene flow and input.

**Timing:** all gameplay/animation runs on a **fixed step** (Flame has none built-in). The step is the engine frame: **`kFrameSeconds = 0.080`** in `engine/timing.dart` — the single source of truth (`af.java:43` `public static short a = (short)80`; bytecode `bipush 80; putstatic Field a:S`). Every speed in the game is px/**frame**, so don't introduce a second clock. **Always clamp `dt`** (`dt.clamp(0, 0.1)` + drop the backlog) — an un-clamped boot/font-load spike fast-forwards whole scenes (`PORTING_NOTES` P6/P22).

**Font:** GNU Unifont, **subset** to Latin+Cyrillic+punct (`assets/fonts/unifont-ru.otf`, ~26 KB) — the full 5.3 MB font stalls CanvasKit-web init. Applied via `kFont` / `bookFontFamily`.

## Asset notes

Extraction is **byte-complete** (610 files in the jar = 610 unpacked). Everything referenced resolves on disk **except `box.sprite`/`box.png`, which the original never shipped** — it sits at indices 0–1 of the drop table in `q.java`; real drops use indices 2–4. Treat those slots as dead; don't hunt for the file.

**Enemies/skills/effects load by numeric id, not path** (`map_addEnemy(30, 557, …)`), so ~32 sprites look "orphaned" to a path grep but are present. NPCs pass explicit paths. Image ids likewise index `ah.c[]` (e.g. `ah.c[170] = "ui/jindu"`).

## Critical gotchas

- **Decompiled `.java` is readable but NOT recompilable.** Obfuscation is name-collision only (e.g. `f` has 24 distinct fields named `a`). Use it to *understand* and port; never transpile. Control flow and strings are not obfuscated.
- **Palette-swap has no synchronous Flutter equivalent** (the game patches PLTE bytes and re-decodes). Ship the pre-baked `converted/recolored/` PNGs or use a shader.
- **MIDI won't play on Flutter/modern Android** — pre-render the 12 `.mid` to OGG offline.
- **SMS code is monetization for consumables, not a launch gate** (`XConnection`/`XMessage` + `gamess/sms.s`). Cut it; replace with in-game currency.
- **Text layout is metric-driven** (`Font.stringWidth`) — Russian/CJK widths differ, so menus/dialogs need re-tuning after translation.
- **The browser preview is unreliable** for this app (CanvasKit never idles; dwds intermittently fails to attach). Prefer the golden renderer; see `PORTING_NOTES` P10.

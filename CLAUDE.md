# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this repository is

This is **not** a normal application codebase and has **no build system, tests, or git**. It is a **reverse-engineering / port-prep workspace** for an obfuscated J2ME (MIDP-1.0 / CLDC-1.0) mobile game, **"真魔兽无双DOTA英雄" / "Heroes Of Warcraft DOTA"** (action-RPG, vendor PFUmobile, built with J2ME Polish 2.0.1, 2008).

**End goal:** a modern Russian-language remaster on **Flutter + Flame**. No target Flutter project exists yet — the work so far is decompilation, custom-format decoding, and asset extraction to de-risk that port.

**Planning docs (read these before porting):**
- **`PLAN.md`** — stepwise execution plan (F0–F9), guiding principles validated against comparable remakes (ScummVM, OpenRCT2, Flash→HTML5), tooling notes, and live progress checkboxes.
- **`FORMATS.md`** — authoritative binary-format contract for the Dart loaders, transcribed from the real loader classes (exact per-field endianness — do not assume global endianness). BLAY/BSET specs are validated across all files by `reverse/tools/Export.java`.
- **`SPRITES.md`** — GENERATED inventory of all 106 `.sprite` files (modules/frames/anims, MIDP transform histogram, paired PNG size). Regenerate with `dart run tool/gen_sprite_catalog.dart` from `game/`. Check it before porting anything that renders a sprite — it tells you which transforms/anim types you must support.
- **`PORTING_NOTES.md`** — problem → cause → solution log of non-obvious gotchas already hit (SPRX rotate transforms, the `ac`/`af.b` book animator, the `ae` mosaic transition, dt-clamp fast-forward, font/CanvasKit limits, verification workflow). Read before re-porting UI/animation so these aren't rediscovered the slow way.

**The Flutter port project lives in `game/`** (package `toxic_rpg`, `flame: ^1.37.0`). Dart format loaders are in `game/lib/formats/` (unit-tested against Java golden vectors in `game/test/formats_test.dart`); the tilemap renderer is `game/lib/game/tile_map.dart`; the **script VM** is `game/lib/script/` (`s_module.dart` loader, `vm.dart` interpreter+scheduler, `value.dart`), trace-parity-tested against `begin.s`/`mainmenu.s` in `game/test/vm_test.dart`. Build order and the VM/coord/save contracts are in `PLAN.md` (see "Build order").

**⚠ Load `.s` scripts from `reverse/converted/scripts/` (the `.rc`-unpacked, authoritative copies), NOT the loose `heroes-of-warcraft-dota/gamess/*.s` — those can be stale** (loose `mainmenu.s` is an older 1588-byte build missing content; see FORMATS.md). **Flutter 3.44.6 is installed at `C:\Users\devpx\flutter\bin` but NOT on PATH** — prepend it (PowerShell: `$env:PATH = "C:\Users\devpx\flutter\bin;" + $env:PATH`), then `flutter test`. **No Android SDK** is installed (fine for `flutter test`; needed for APK builds).

There is no original source code — everything derives from the compiled, obfuscated `.jar`.

## Toolchain & common commands

Everything runs on **JDK 25** (`java`, `javap`) using **single-file source execution** (`java Foo.java`). Paths contain a space (`toxic rpg`), so quote them. Run from the workspace root: `C:/Users/devpx/workspace/toxic rpg`.

```bash
# Inspect an obfuscated class (no decompiler needed) — signatures + bytecode
javap -p -c "heroes-of-warcraft-dota/f.class"

# Decompile all classes with the bundled CFR 0.152 (already done → reverse/decompiled/)
java -jar reverse/cfr.jar "heroes-of-warcraft-dota" --outputdir reverse/decompiled

# Re-unpack .rc containers AND disassemble .s scripts to readable pseudocode
#   → writes INDEX.txt + reverse/scripts/**/<name>.s.txt
java reverse/tools/RcDump.java "heroes-of-warcraft-dota" reverse/scripts

# Dump every map's .eve (event cells) and .obj (spawns)
java reverse/tools/EveDump.java "heroes-of-warcraft-dota/map" > reverse/scripts/evedump.txt

# Full inventory of script API commands (the backbone of the game — see Architecture)
grep -rhoE "api [a-zA-Z_]+" reverse/scripts --include="*.txt" | sed 's/^api //' | sort | uniq -c | sort -rn
```

**Parity reference:** the original `heroes-of-warcraft-dota.jar` run in a J2ME emulator (J2ME Loader on Android; FreeJ2ME / KEmulator on desktop) is the ground truth for any reimplementation. Keep it runnable and diff behavior against it — especially combat timing and script effects.

## Repository layout

- `heroes-of-warcraft-dota.jar` — the original game (shippable/runnable as-is in an emulator).
- `heroes-of-warcraft-dota/` — the unpacked jar: obfuscated `*.class`, custom binary assets, `META-INF/MANIFEST.MF` (entry `MIDlet-1: …,basic.BeginMidlet`).
- `reverse/` — all reverse-engineering output:
  - `cfr.jar` — the CFR decompiler.
  - `tools/` — `RcDump.java` (rc unpack + `.s` disassembler), `EveDump.java` (`.eve`/`.obj` dumper). **These are the source of truth for the reversed binary formats.**
  - `decompiled/` — CFR output, one `.java` per class (readable, see gotcha below).
  - `scripts/` — human-readable `.s.txt` disassemblies of all 163 scripts, plus `INDEX.txt` (rc directory) and `evedump.txt`.
  - `converted/` — asset conversions: `scripts/` (unpacked raw `.s`), `recolored/` (26 pre-baked palette-swapped PNGs), `preview/` (rendered full-map PNGs proving the tilemap pipeline), `zh_strings.json` + `i18n_batches/` + `i18n_parts/` (extracted Chinese strings for translation).
  - `jar/` — a second copy of the unpacked jar (working copy for the tools).

## Game architecture (the big picture)

The game is a single-threaded J2ME MIDlet whose entire content is **data/script-driven**, not hard-coded. Understanding it requires connecting the engine classes to the script and format layers below.

**Runtime spine:** `basic.BeginMidlet` (MIDlet entry) → `af` (the `Canvas` + `Runnable` game loop: `run()` ticks logic → `repaint()` → sleeps to a fixed frame time). Screens/states subclass an abstract base `v` (declares the paint/update methods) and are swapped by the loop. `f` is the ~7,200-line **battle god-class**; `ad` is the large map/menu screen.

**The two script subsystems drive ~all gameplay** (this is the crux of any port):

1. **Compiled `.s` script VM.** A tiny stack machine (`push` / `api` / `return` / jumps) whose bytecode lives in `.s` files (packed in the `.rc` containers, also present loose). It dispatches **~229 named API commands** into the engine via interface `y.a(i, String)`, implemented across many screen classes (`z`, `ab`, `al`, `ar`, `d`, `p`, …), each handling the commands relevant to it. Reversed in `i.java` (VM) / `m.java` (module loader) / `an.java` (rc), per `RcDump.java`. Command groups (from the inventory command above): `map_*` (146 — world: enemies, NPCs, missions, camera, player), `main_*` (52 — global: money, inventory, menus, music), `note_*` (16 — shop/hints), `event_*`/`temp_*`/`bm_*` + VM built-ins. Hottest: `main_say` (dialogue, ×565), `map_addEnemy` (×515), `main_toCue` (×332). **Reimplementing these commands is the bulk of the port.**
2. **Map event triggers.** Coordinate-anchored `.eve` cells launch `.s` scripts; `.obj` records place sprites/decorations. Every mission, cutscene, dialogue tree, and spawn is authored in scripts + these blobs — there is almost no gameplay logic outside them.

**Custom binary asset formats** (all big-endian `DataInputStream`, **uncompressed, unencrypted** — no zip/crypto anywhere). Decoders live in the `tools/`; confirm exact byte layout there or via `javap` rather than trusting magic-string greps (magics are read as byte comparisons, not string literals):

| Ext | Magic | Purpose |
|-----|-------|---------|
| `.sprite` | `SPRX` | Sprite sheets: modules → frames (signed offsets) → animations; pairs 1:1 with an indexed `.png` |
| `.rc` | `RC` | Packed script/asset archive (`map.rc`, `npc.rc`, `gamess.rc`); members also present loose on disk |
| `.db` | `DB` | Balance tables (`gamedb/`: actor, enemy, skill, weapon, mission, physic, recovery); UTF-16BE column names + int rows |
| `.lay` | `BLAY` | Tilemap layers (2 bytes/cell: attr/flip + tile index) |
| `.obj` | `BOBJ` | Map object/decoration placements |
| `.eve` | `BEVE` | Map event triggers → script paths |
| `.set` | `BSET` | Tileset definitions + per-tile collision flags |
| `.plte` | — | Runtime palette-swap tables (recolor indexed PNGs); pre-baked in `converted/recolored/` |

Art is **186 indexed (palette) PNGs** + **106 `.sprite` sheets**; music is **12 Standard MIDI files** in `music/`.

## Asset completeness (audited)

Extraction is **byte-complete: 610 files in the `.jar` = 610 in `heroes-of-warcraft-dota/`** — no asset was lost unpacking, and the `.rc` containers hold **only** the 163 `.s` scripts (no packed images). Every sprite/PNG referenced by scripts, `.obj` dumps, and `.db` tables (97 paths) plus every image literal in the decompiled engine (63 paths) resolves on disk — **with one exception**. So you have exactly the sprites the original game shipped.

- **Enemies/skills/effects load by numeric id, not by path** — e.g. `map_addEnemy(30, 557, …)`. This makes ~32 sprites (bosses `ss`/`ssboss`, `kls`, `wushi`, `skill2…13`, effects) look "orphaned" by a literal-path grep, but they are all present and correct. NPCs, by contrast, pass explicit paths (`map_addNpc(74, "/npcpic/shibing.sprite", …)`).
- **`box.sprite` / `box.png` is the one referenced-but-absent asset — and it is absent from the original `.jar` too** (never shipped). It appears only at indices 0–1 of the drop-sprite table in `q.java` (`static String[] a = {"/box.sprite", "/box.sprite", "/gc.sprite", …}`), used at `f.java:1163` / `f.java:1975`. Real drops use indices 2–4 (`gc`/`kdw`/`mtong`), and the boss reward box uses a **different, present** asset `npcpic/dbox.sprite` via `map_addBossBox`. Treat `box` indices 0–1 as dead/cut slots: when building the drop system (F5), confirm they are unreachable and leave them empty, or supply a placeholder — do not go looking for the missing file.

## Critical gotchas for future work

- **Decompiled `.java` is readable but NOT recompilable.** Obfuscation is name-collision only (single-letter names; e.g. `f` has 24 distinct fields all named `a` of different types — legal bytecode, illegal Java). 39 files carry CFR's "Duplicate member names" note. Use `decompiled/` to *understand* logic and port it to the target language; do not try to compile or mechanically transpile it. Control flow and strings are **not** obfuscated (only 2 of ~800 methods failed to decompile).
- **Palette-swap has no synchronous Flutter equivalent** — the game patches PNG PLTE bytes and re-decodes at runtime. Ship the pre-baked `converted/recolored/` PNGs (or a shader) instead.
- **MIDI won't play on Flutter/modern Android.** Pre-render the 12 `.mid` to OGG offline.
- **SMS code is monetization for consumables, not a launch gate.** `XConnection`/`XMessage` + `gamess/sms.s` send premium SMS (banned on Google Play, dead shortcodes). Cut it and replace with in-game currency.
- **Text layout is metric-driven** (`Font.stringWidth`). Russian/CJK glyph widths differ, so menus/dialogs need re-tuning after translation.

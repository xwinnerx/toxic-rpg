# PLAN.md — port execution plan (J2ME → Flutter/Flame, Russian remaster)

Stepwise, checkable plan. Companion to the high-level roadmap; **`FORMATS.md`** is the binary-format contract and **`CLAUDE.md`** the architecture map. Steps are ordered by dependency; check them off as done. `[ ]` todo · `[~]` in progress · `[x]` done.

Estimates assume one developer. **MVP (F0–F4 on one map): 4–8 weeks. Full parity: 3–6 months.** F1–F2 (custom loaders) and F3–F4 (VM + battle) are trailblazing — no public playbook exists — so pad them.

---

## Guiding principles (validated against comparable remakes)

Public prior art for *this exact* task (obfuscated J2ME → Flutter) is essentially **nonexistent** — the closest same-platform project, the [Sonic 1 J2ME decompilation](https://github.com/Iso-Kilo/Sonic-1-J2ME-Decompilation), stalled at the identical "readable but unbuildable/obfuscated" wall. So the method is borrowed from adjacent, successful engine reimplementations:

1. **Decompiled code is a *reference spec*, never a build target.** (Sonic J2ME; Flash→HTML5 guide.) Do not try to recompile `reverse/decompiled/`. Re-author logic in Dart; read the CFR output to understand behaviour.
2. **Reimplement the VM/engine; keep the original *data* as ground truth.** (ScummVM.) Build loaders for the original assets + a script VM that runs the original 163 scripts. Model the 229 api-commands as an **opcode/dispatch table**, do NOT transpile scripts to Dart.
3. **Incremental replacement against a live oracle.** (OpenRCT2.) Run the original `.jar` in J2ME-Loader/FreeJ2ME-Plus beside the Flutter build; port one subsystem at a time and diff behaviour every step.
4. **Parity is a measured artifact, not eyeballing.** (decomp.me.) Make the VM, RNG and battle deterministic; log opcode streams / RNG draws / damage numbers from both sides and assert they match for the same inputs+seed.
5. **Behaviour-spec first for the battle core.** (Flash→HTML5.) Before porting `f.java`, capture the running original's behaviour (video + emulator traces) screen-by-screen.

## Cross-cutting disciplines (set up before F1)

- **Oracle:** original `heroes-of-warcraft-dota.jar` running in [J2ME-Loader](https://github.com/nikita36078/J2ME-Loader) (Android) and FreeJ2ME-Plus (desktop, scriptable for frame capture). Stand this up in F0. **⚠ STILL NOT DONE** — it gates every "matches the oracle" done-criterion. A *second*, much cheaper oracle already works for anything numeric: a 5-line **JDK** reference (`reverse/tools/RngRef.java` is the template) — use it for `java.util.Random`, integer maths and `Math.abs` overflow instead of reasoning about Java semantics from Dart.
- **Determinism:** fixed-timestep simulation + seeded RNG from day one (see F0-S3). Everything gameplay-affecting runs on the fixed step; rendering runs at display rate.
- **Second decompiler pass (optional, cheap):** try **Sporeflower/Vineflower** (J2ME-tailored) on the god-classes — may give cleaner reference than CFR for `f.java`.
- **Trace harness:** a debug mode that logs `(tick, opcode/api, args, rngState)` to compare against emulator captures.

## Build order — bytecode-grounded vertical slices

The player-facing flow (menu → save → prologue → tutorial → first map) is **entirely script-VM-driven** (`begin.s → mainmenu.s → start.s → wcww.s`), so the VM is the true foundation and each milestone walks the game's own boot chain one stage further (ScummVM/OpenRCT2 pattern). We build in this order, not by technical layer.

**⚠ LOCK these five foundations before any feature code — they are the contracts everything sits on (traced from bytecode):**
1. **VM model** (`i.java`/`m.java`/`h.java`): stack bytecode + cooperative coroutines — ≤100 concurrent contexts, one central per-frame tick, yields = `sleep`(REAL wall-clock ms) / blocking-API suspend (`i2.a(false)`→resume `i2.a(true)`) / return. Opcodes: arith 0–15, goto 19, cond-jumps 20–25, push 26/pop 27, call 28/38, return 29, api 30, sleep 31. Dispatch: split command on FIRST `_` → screen by prefix (`map`→battle `f`, `event`→flags `p`, `main`→app `af`, `temp`/`note`). Value = tagged union {int | string}.
2. **Coordinate/camera**: tile = 16px; script/player coords are TILES, render in PIXELS; sprite anchor = bottom-center `(x*16+8, (y+1)*16)`; fixed viewport 240×320; camera = bounds-rect(px) + ease-follow `min(speed, dist/2)`, 2px snap, follow-sprite/follow-tile modes; **blocking pans suspend the script**.
3. **Fixed timestep**: entity/camera speeds are px/FRAME but `sleep` is real ms → run a fixed logical step at the original fps = **80 ms** (`af.java:43`, RESOLVED — see PORTING_NOTES P22).
4. **Progression = flag arrays only**: Label `p.a[200]` (per-run) + SaveLabel `p.b[50]` (persistent global); all script branching flows through these. **The VM is NOT serialized** — on load the map's entry script re-runs and branches on flags, so map-init scripts must be idempotent. (This *simplifies* the VM: no continuation snapshotting needed.)
5. **Save = fixed versioned struct, 3 tiers** (`aq.java`, big-endian field-ordered): per-slot `record0–3` (full game-state struct: mapId, player transform+stats, inventory/equipment, Label[200], event-region list, camera bounds, flags), global `rmsN` (slot labels + gold + SaveLabel[50]), in-RAM `event` (same-session map handoff). The game-state object shape *is* the save format → define it before code mutates it; add a leading version int (original has none).

**Milestones — each a shippable vertical slice, diffed against the J2ME oracle:**

- **M0 Foundations ✅ DONE** — the 5 locked models implemented + unit-tested (29 tests green total).
  - [x] **VM core** (`game/lib/script/`): `.s` loader + full opcode interpreter (arith/jumps/push/pop/call/return/api/sleep) + cooperative-coroutine scheduler + RA/RB/RC registers + `loc[]`/globals + prefix dispatch. **Trace-parity verified** against `begin.s` (boot sequence) and `mainmenu.s` (all 5 menu branches, `getSelect→RC`). Surfaced & documented the stale-loose-script trap (source from `reverse/converted/scripts/`).
  - [x] **coord/camera** (`game/lib/engine/camera.dart`): tile=16, bottom-center anchor, 240×320 viewport, bounds + eased follow + clamp — matches f.java formulas.
  - [x] **fixed-step** (`game/lib/engine/timing.dart`): accumulator + dt-clamp + spiral cap. tick-ms **RESOLVED to 80 ms** (`af.java:43` `public static short a = (short)80`); the earlier 40 ms was an assumption, not a reading. See PORTING_NOTES P22.
  - [x] **flag arrays** (`game/lib/state/flags.dart`): Label[200] transient + SaveLabel[50] persistent.
  - [x] **versioned save codec** (`game/lib/state/save_codec.dart`): BE u8/u16/i32/UTF primitives + version envelope + SaveLabel round-trip. Full game-state field order deferred to M2 (mechanical transcription of f.f/f.d/f.e/f.b/f.r/f.g).
- **M1 Boot → Main menu ✅ (logic done)** — VM boots `begin.s`→`main_toMenu`→`mainmenu.s init`; `MenuModel` (`game/lib/menu/`) drives the `z.java` state machine (1 title / 2 list-of-5 / 3 slots / 4 text / 5 exit) entirely from bytecode; builtins `setMenuNum/setState/getSelect→RC/setText/setMore/isChuMo/clearMenu` wired; logo stubbed. Flame `MenuGame` renders per-state + keyboard input; "new game" hands off to the F1 tilemap. **9 headless menu tests + 38 total green.** Placeholder graphics (Russian text labels instead of the sprite-baked Chinese; real `mainmenu.sprite` + logo are polish). ⚠ live browser screenshot blocked this session by a stuck capture pane (app serves & initializes cleanly — verified via asset 200s + canvaskit load).
- **M2 Save/Load ✅ (logic done)** — 3-tier persistence built (`game/lib/state/`): per-slot `record{n}` (`SaveManager` + versioned `GameState`), global meta `rmsN` (slot labels + gold + SaveLabel[50], loaded at boot so the menu lists slots), in-RAM `event` transition tier. Store names grounded in `f.java` (`"record"+n` / `"rmsN"` / `"event"`). Slot screen shows real labels; New Game (empty→`GameState.newGame`, saved to slot) vs Continue (filled→`load`) routing wired into `MenuModel`. **8 save tests + 48 total green.** Backend = in-memory (real file/localStorage backend is a `SaveStore` swap); full save-struct field order (player stats/inventory/world) appended in F5 — versioned so it's safe.
- **M3 Prologue Tier-0 ✅ DONE (visually verified)** — New Game runs `start.s` (`main_setStart` 3 lore pages → `map_loadMap(wcww)` → `map_setPlayerTo(4,27,0)`), loads the real wcww meadow (emd.set), places the player, stubs past the wcww.s cinematic to `control=1`. `GameWorld` (`game/lib/game/world.dart`) + game-command handlers; scrolled-map + player render + tap/arrow movement + eased camera. **Full chain confirmed in-browser: title→menu→slot→New Game→3 lore pages→walk wcww** (HUD `(4,27)`→`(4,23)` on tap). **53 tests green.** Player = placeholder marker (real actor SPRX = next, F2-S3 renderer); lore text is CJK-tofu until F8 bundles a font + Russian translation.
- **M4 Prologue full + tutorial** — the `wcww.s` label-0 cinematic + movement/attack teach (`map_setTeachKey`, blocking suspend/resume). Needs SPRX animation, the route DSL (`U4R3U3`…), camera cmds, `main_say`/`toCue`/`toSelectSay` dialogue, NPCs. **Defers combat resolution.** *Done:* intro + tutorial play through matching the oracle.
- **M5 First combat** — First Blood + sword trial (`map_addEnemy` real resolution): begins the `f.java` battle port with seeded-RNG trace-parity. **⚠ Premise corrected:** parity **cannot** mean value-matching the shipped jar — all three `java.util.Random`s use the no-arg (time-seeded) ctor, so retail values are irreproducible. It means *our* stream + *our* **draw order** matching a seeded Java reference of the same functions (`reverse/tools/RngRef.java`). The draw ORDER is the real contract: the dodge roll short-circuits, so an eager second roll desyncs every hit. Spec: `docs/M5_COMBAT_SPEC.md`. **M5 DONE (in logic, oracle-pending for behaviour/O2).** All 13 steps: RNG (bit-exact), DB loader, sprite hitboxes, assets, enemy entity + handlers, damage formula (trace-parity), hit scan, melee AI, death, blocking getEnemyNum, sword trial end-to-end, and the O1 fix (the prologue loadout from real DB stats — attack 10/defence 8, 6 dmg/hit). Live player attack wired. Deferred to their own oracle-gated milestones: the full r/wearEquip system + O2 weapon roll, enemy->player damage + player death/revive, and the pixel-exact chase movement (O4).
- **M6+ Breadth** — town/trade tutorial (wc map, `teach2/4/6.s`), inventory/shops, world map, remaining chapters. i18n runs parallel from M1; audio + polish/parity throughout.

Boot chain anchor: `begin.s`(logo+jingle) → `mainmenu.s`(5-item menu; item0→slots) → New Game → `main_initGame` → `temp_toScript(start.s)` → 3 lore pages → `map/wcww/wcww.ini` @ tile(4,27) → `wcww.s` (label 0 cinematic → tutorial → label 1 First Blood → label 2 sword → exits).

## Tooling prerequisites

Installed: **JDK 25** (`java`/`javap`), **git**, and **Flutter 3.44.6 / Dart 3.12.2** at `C:\Users\devpx\flutter\bin` — **not on PATH**, so prepend it: PowerShell `$env:PATH = "C:\Users\devpx\flutter\bin;" + $env:PATH`. **Missing: Android SDK / `adb`** — needed for on-device APK builds, but **not** for `flutter test` (Dart-VM), so loader/VM unit tests run here today. Install the Android SDK (or use the in-app browser with `flutter run -d web-server`) when a runnable build is needed.

- **Track A (JDK):** Java **exporter** decoding assets to portable JSON golden vectors for parity. → F1-S0.
- **Track B (Flutter, working now):** the Flutter/Flame app + Dart loaders/VM, unit-tested against Track-A golden vectors via `flutter test`. Project lives in **`game/`** (package `toxic_rpg`, `flame: ^1.37.0`).

---

## F0 — Foundation & harness · ~1 wk

- [x] **F0-S1** Flutter app created in `game/` (package `toxic_rpg`), `flame: ^1.37.0` added and resolved. Add `flame_audio`, `just_audio` later.
- [ ] **F0-S2** `CameraComponent.withFixedResolution(width, height, world:)` at the original MIDP screen size (confirm SKU: 240×320 vs 176×208). World coords = design space; HUD/input on the viewport.
- [x] **F0-S3** **Fixed-timestep accumulator** inside `update(dt)` — Flame has **no** built-in fixed step. `_acc += dt.clamp(0, 0.1); while (_acc >= STEP) { simulate(STEP); _acc -= STEP; }` capped at ~5 steps/frame (anti spiral-of-death). **RESOLVED:** `STEP` = **80 ms** — `af.java:43` `public static short a = (short)80` (bytecode `bipush 80; putstatic Field a:S`), i.e. 12.5 fps, NOT the guessed 1/25–1/30 s. Single source of truth: `kFrameSeconds` in `engine/timing.dart`. See PORTING_NOTES P22.
- [ ] **F0-S4** Pixel-art rendering: `FilterQuality.none`, `isAntiAlias=false`; letterbox to **integer** scale multiples only (avoids pixel shimmer).
- [x] **F0-S5** Abstract input layer that **synthesizes the original keypad constants** (UP/DOWN/LEFT/RIGHT/FIRE/SOFT1/SOFT2). Touch gamepad from `HudButtonComponent`s (multi-touch, margin-anchored HUD) + `KeyboardEvents` for desktop, both feeding the same abstract state so ported `f.java` key logic is unchanged. **DONE** (`engine/input.dart` = the `ap` mask): the key table is DATA (`/config.ini`, index→keyCode), so a direction is TWO bits (arrow OR number key). `ap.b(n)` is destructive (test-and-clear) while `ap.a(n)` peeks — that distinction is load-bearing. Touch HUD buttons still to do; taps currently synthesize a one-frame key press. See P23.
- [ ] **F0-S6** Stand up the **oracle** (original jar in J2ME-Loader + FreeJ2ME-Plus) and the trace-log harness.
- **Done when:** empty world renders, letterboxes and scales crisply on a real device; fixed step ticks at the right cadence; a HUD button flips abstract input state; oracle runs beside it.

## F1 — Asset pipeline & tilemap · ~2–3 wk

- [~] **F1-S0** *(Track A, started)* Java **exporter** (`reverse/tools/Export.java`, JDK single-file). **Done:** BLAY (80/80) + BSET (8/8) decoded & spec-validated with 0 errors; sample map exported to `converted/golden/*.lay.json`. BOBJ/BEVE already covered by `EveDump.java`. **Remaining:** DB → JSON (blocked on F1-S1), SPRX → JSON atlas (F2-S1).
- [x] **F1-S1** **DONE** — the real reader is **`u.java`** (`u.a(String)`); `ad/aj/ao/r.java` only call the `t.a()` wrapper, which is why greps missed it. Endianness is **per-file from a flag byte** (`(flags & 0x80) >> 7`; every shipped table is BIG), data is **row-major**, values come out **unsigned + stringified**. `FORMATS.md` upgraded medium → SOLID.
- [~] **F1-S2** Dart loaders: `ByteData` readers honouring **per-field endianness** (`FORMATS.md`). **Done:** `game/lib/formats/` BLAY + BSET + `BinaryReader`; `game/test/formats_test.dart` passes (BLAY matches golden vector byte-for-byte across all 5600 cells; BSET invariants). **Remaining:** BOBJ/BEVE Dart loaders.
- [x] **F1-S3** Custom tilemap renderer (`game/lib/game/tile_map.dart`): parses BLAY + BSET + descriptor `.ini`, decodes bit-packed cells, and **pre-flattens all layers into one `dart:ui` Image** via a `PictureRecorder` (nearest-neighbor). Did NOT use `flame_tiled`. *(SpriteBatch/drawAtlas per-tileset optimization deferred — flatten-to-image is sufficient and matches the research's "flatten static layers" advice.)*
- [x] **F1-S4** `emd-dyrd` renders end-to-end in Flutter/Flame on web (BLAY layers + rysd.set tileset + `.set.png`), verified visually — tiles composite coherently, no scrambling. BOBJ decorations parsed (114) but not yet drawn.
- [~] **Done when:** one real map renders — ✅ visually coherent on web. Pixel-diff vs the J2ME oracle still pending (needs oracle capture).

## F2 — Sprites, animation, palettes · ~2 wk

- [x] **F2-S1** SPRX decode done. Java validator+golden in `Export.java` (all 106 files, 0 errors); Dart loader `game/lib/formats/sprite.dart` (modules/frames/parts/anims, big-endian, signed offsets) golden-tested vs `logoSecond.sprite`. Renderer (compose frame parts + 8 transforms) is next.
- [ ] **F2-S2** Preload **all 610 assets** in `onLoad()` via `images.loadAll(...)` + `await images.ready()`, then use `images.fromCache(key)` **synchronously** everywhere the engine assumed `createImage`. Enumerate every key; fail loudly on the loading screen if one is missing (`fromCache` throws). *This is the clean fix for the sync→async impedance.*
- [x] **F2-S3** SPRX renderer done — `game/lib/game/sprite_renderer.dart` `renderSpriteFrame` composes frame parts (module sub-rects) under all **8 MIDP `drawRegion` transforms** (rot90/270 swap dest to h×w; `spriteFrameBounds` matches). Transform 5 (ROT90) was the culprit behind the book's "битый фон" — see PORTING_NOTES.md P2.
- [x] **F2-S4** Animation on the **fixed step** done — `AnimPlayer` (ported from `ac.java`: typed anims, per-frame durations, looping) advances on logical ticks. Drives the prologue book's page-turn animator (`af.b`). See PORTING_NOTES.md P1/P3.
- [ ] **F2-S5** Palettes: use the **pre-baked** `converted/recolored/` variants as separate preloaded images — no runtime PLTE patching, no shader (reserve a shader only for future dynamic tints like hit-flash).
- **Done when:** an animated hero walks a real map at the original speed/appearance.

## F3 — Script VM + 229 api-commands · ~3–4 wk · CORE

- [ ] **F3-S1** Stack VM in Dart: `switch`-dispatch on opcode (fastest under AOT), PC + operand stack + per-script call frame, cooperative-coroutine scheduler (≤100 contexts, one central per-frame tick). **VM state is NOT persisted** — the bytecode confirms saves are flag-based and the entry script re-runs on load, so no continuation snapshotting is needed (a real simplification). Ref: [GPP "Bytecode"](https://gameprogrammingpatterns.com/bytecode.html), [dart_eval](https://pub.dev/packages/dart_eval).
- [ ] **F3-S2** Cross-frame **yield/resume**: a script suspends on wait/animation/dialog commands by leaving PC+stack as-is; the fixed step resumes it next tick. One VM "thread" per active script/event trigger. Cap instructions/frame (infinite-loop guard).
- [ ] **F3-S3** Implement the **229 api-commands** as a dispatch table, prioritised by hot-path: `main_say` (×565), `map_addEnemy` (×515), `main_toCue`, `map_loadMap`, menu/`main_*` first → boot chain `begin.s → logo → mainmenu → dialog`.
- [ ] **F3-S4** Wire BEVE triggers → script launches; port the map-event interface (`g.a(...)`).
- [ ] **F3-S5** **Trace-parity:** log the VM opcode/api stream and compare against oracle captures for the boot + first map.
- **Done when:** logo → main menu → first map dialogue run script-for-script matching the oracle.

## F4 — Battle system (port `f.java`, 7166 lines) · ~4–6 wk · HIGHEST RISK

- [ ] **F4-S1** Behaviour-spec the battle from the running oracle (inputs → collisions, damage, skills, boss AI) before writing Dart.
- [ ] **F4-S2** Port collision/hitboxes, skills, damage formulas, projectiles — all on the **fixed step**, using `enemy/skill/weapon/physic.db`.
- [ ] **F4-S3** Enemy/boss AI + pathfinding (`map_setBossAiLevel`, `map_searchWay`). Bound actor/particle counts (Flame ~1500 entities/60fps on iOS — ample, but no unbounded spawns).
- [ ] **F4-S4** **Seeded-RNG trace-parity** vs oracle: same seed+inputs → same damage/AI sequence. This is the parity oracle for the god-class.
- **Done when:** a full fight on one map reproduces the oracle's outcomes for a scripted input replay.

## F5 — RPG systems · ~2–3 wk

- [ ] Stats/levels/exp (DB), inventory & consumables, equipment + upgrade, shop, mission/trigger system (`.eve`). Handle the `box`/`dbox` drop-table quirk (see `CLAUDE.md`).
- **Done when:** progression, purchases and a mission complete end-to-end.

## F6 — UI / menus / save · ~2 wk

- [ ] Main + in-game menus, HUD (HP/MP/skills), notes/shop (`note_*`). Save: RMS → local file via the serializable VM+game state (F3-S1). Cut SMS monetization → in-game currency.
- **Done when:** menu → play → save → reload full cycle works.

## F7 — Audio · ~days

- [ ] Offline: `fluidsynth -nli -T oga -F track.ogg FluidR3_GM.sf2 track.mid` for all 12 MIDIs (choose loop points manually; match GM voicing). In-game: **`just_audio`** for gapless BGM loops (`flame_audio`'s `loopLongAudio` has an audible gap); `flame_audio` `AudioPool` for SFX.
- **Done when:** music loops gaplessly and SFX fire on device.

## F8 — Russian i18n · ~2–3 wk · runs parallel from F3

- [ ] Move `converted/zh_strings.json` into keyed resources; add the Russian set. Bundle a **Cyrillic-covering** TTF (verify glyph coverage; set `fontFamilyFallback` to avoid tofu).
- [ ] **Re-layout is the hidden cost:** Russian runs 30–70% longer than the CJK originals and the UI is width-metric-driven. Measure with `TextPainter` using the render `TextStyle`; **cache widths per (string,style)** and re-flow at runtime instead of trusting original pixel boxes. Watch the `TextPainter` under-measure bug (pad width).
- **Done when:** menus and dialogue render fully in Russian without clipping/overflow.

## F9 — Polish / parity / QA · ongoing

- [ ] Trace-diff every map/mission vs oracle; tune timings/balance; optimise for low-end Android (batching, capped step).
- **Done when:** playable start-to-finish with no parity regressions.

---

## Open questions / parking lot

- **Screen SKU:** confirm original resolution (240×320 vs 176×208) from the manifest/canvas init before F0-S2. (`af.b`/`af.c` read as 240/320 unconditionally in the code, but no device-adaptation path was audited.)
- ~~**`STEP` value**~~ — **RESOLVED: 80 ms** (`af.java:43`). P22.
- ~~**DB typing**~~ — **RESOLVED: F1-S1 done**, the reader is `u.java`. `FORMATS.md` upgraded medium → SOLID.
- **Flutter environment:** decide install-here vs develop-on-your-machine before F0 (Track B).
- **The game oracle is still not stood up (F0-S6)** — it gates every "matches the oracle" done-criterion, M4's included. The *numeric* oracle (a JDK reference, `reverse/tools/RngRef.java`) does work and should be used for anything Java-semantics-shaped.
- ~~**M5-O1**~~ **RESOLVED** — hardcoded the prologue loadout (Sergeant Major's novice sword + leather armour) from the REAL weapon.db/recovery.db stats (attack 5→10, defence 0→8), so First Blood plays at 6 dmg/hit as intended. `map_wearEquip` is only 5 script calls game-wide (3 prologue, 2 one boss map); the full `r` system (proficiency, roll O2, skills, menu) is deferred as its own oracle-gated milestone.

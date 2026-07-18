# GAPS.md — what is still unported (generated analysis, 2026-07-18)

Four-scanner audit (script commands × actor states/anims × subsystems × art)
against the port state after M6-C + free-roam walk. Sources cited inline;
regenerate by re-running the audit when milestones land.

## Command coverage (229 total)

**62 LIVE · 27 STUB · ~140 UNREGISTERED (dispatch THROWS).**
Unported usage ≈ 2 370 of ~5 900 call sites. The heavy hitters:

| Command | Uses | Why it matters |
|---|---|---|
| `main_return` | 155 | **every non-prologue script ends with it → VM throw.** wcww survives only because it ends with the raw `return` opcode |
| `main_toEffect` | 134 | the `ae` mosaic wipe on every map exit — ALREADY PORTED for the book (`mosaic_transition.dart`), just unwired + must BLOCK the script (af.java:822) |
| `map_getMissionLabel` | 201 | stub returns 0 → scripts take wrong branches silently |
| `map_addTouchScript`/`delectTouchScript` | 115/82 | interact-tile scripts (shops, doors) |
| `map_setMissionNpc`/`setMissionLabel` | 119/108 | the quest tracker (class `k`, f.java:1334-1481) |
| `main_gainProp`/money/equip family | ~230 | items/economy (`r.java`, af.java:887-1018) |
| buildings `setMachinery`/`removeBldg`/… | 198 | `map_addBldg` is stubbed but **wcww.s:1352 already calls it** (the `tanhao` marker never shows) |
| `note_*` (16 cmds) | 72 | the `ad` shop/notes screen — unregistered = throw (38 of these are `sms.s`, being cut) |

**Wiring defects found:** (1) `temp_toScript` is double-registered — the menu
stub (`menu_model.dart:71`) clobbers the world handler (`world.dart`), and
`pendingScript` has **no consumer** anyway; (2) `.eve` triggers are parsed
(`formats/beve.dart`) but never loaded/fired at runtime — **both wcww exits do
nothing**; (3) `map_searchWay` (escort state k=40, needed by wcww's
`message.s`) is neither live nor stubbed → throw when eve triggers land.

## Actor states (x.k) & hero anims

| k | Meaning | Status |
|---|---|---|
| 0/1/30/10 | idle / walk / route / cartoon | ported |
| 2 | attack | **tier-1 only** — the 3-tier combo (anims 9/10, 12/13, 15/18/19 + re-press latch f.java:709, lunge ±{3,2,1}px + shake aj.java:817-851) unported |
| 3 | cast | player ported; enemy cast (anims 20-23) unported (0 script uses — low prio) |
| 4 | hurt/knockback/knockdown | **player: entirely unported** (no enemy→player damage exists); enemy: flinch never plays on non-fatal hits (G1), knockdown is stats-only — no lying anims 20-23, no `/gdg` dust, no arc (G2/G3) |
| 5 | death | enemy ported; **player death + revive prompt (anims 24-27, resurrection cross) unported** |
| 6 | respawn-emerge | state exists, **no `/cxdh` visual, no 200-frame timer** (G6) |
| 7 | level-up | unported (anim **36**, `/shengji.sprite`, first-time → npc_spot.s) |
| 40 | searchWay escort | **unported, throws** (G4) |

actor1 anims never played yet: 9,10,12,13,15,18,19 (combo 2/3) · 21-23 (hurt
L/U/R) · 25-27 (death L/U/R) · 36 (level-up). Auto-face-nearest-enemy on fire
(f.java:711-731) unported. sword.sprite anims 0-36 are byte-identical to
actor1's (verified) + one extra display anim 37; 9 sword-tier PNGs exist, port
ships 2 (sword2_0, sword0_1).

## Subsystems (owner → first needed by)

1. **.eve/.obj runtime** (`aa.java`, `g` interface, f.java:539-556 probe-fires;
   OBJ type-2 = 326 enemy spawns, type-3 = 59 drop boxes, both dropped by
   `tile_map.dart:114`) → **leaving wcww**.
2. **Mid-game map swap** (`map_loadMap` consumed once at boot only) → same.
3. **Missions** (`k.java` + 12 commands) → `start.s`/`wc1.s`.
4. **Items/economy** (`q.java` drops `gc/kdw/mtong`, `r.java` bag 18 + 2 worn,
   O2 weapon roll oracle-gated) → wc-town shops.
5. **Shops/notes screen** (`ad.java`, 2 880 lines, prefix "note") → wc town.
6. **HUD** (f.java:6173-6184: image ids 36/37/85, HP/MP strips, exp line;
   `skill_icon.sprite`) → any fight where the player can be hurt.
7. **Saves**: 3-tier logic ported, backend is **in-memory**; `map_setIsSave`
   stubbed → persistence needed the moment play spans a session.
8. **Audio**: zero code; 12 `.mid` (pre-render to OGG per plan F7).
9. **Boss AI** (`f.h`/`f.i` waypoint tables + `ao` casts; projectiles
   `sheAttack/ssattack/longAttack/longbullet/arrow`) → ys-boss (ch. 1 climax).
10. **Skill/enemy damage** (`f.C()` hit loop + `aj.i()` reactions) → any real
    fight past First Blood (player currently unkillable, skills cosmetic).
11. **Palettes**: 26 pre-baked PNGs exist, 1 bundled (actor1_p0). enemy.db
    demands djg_p0, sis_p0, ssg_p0, djlz_p0, she_p1 (⚠ id 80 references
    non-existent `sis0` — db typo for sis_p0). Effect tints p0-p6 = weapon
    tiers.
12. **World map** (`ar.java`, prefix "bm") → the wcww-ddt exit.
13. **`map_setPlayerAlive`** — stubbed; wcww ip 112/132 hides/shows the hero
    around the ambush (visible-hero fidelity gap TODAY).
14. **Foreground layer pass** (`s.a(Graphics)` `%3` multi-pass; layer_1 draws
    AROUND sprites — port bakes it flat under) — PORTING_NOTES open item.

## Story topology (what unlocks what)

wcww → **wc** (royal city: shops, trade tutorial teach2/4/6) via north eve →
world map (`bigMap.s`, chapter gates on Label[0]: ys=always, md≥7, yhs≥13,
emd≥19, xxgys≥25) → **ys** Goblin Fortress (ch.1, 6 maps) → **md** Graveyard
(8) → **yhs** Sakura Temple (7) → **emd** Demon Island (7) → **xxgys** Haunted
Castle (7) + fb-* instanced challenges. Some maps have ZERO eve cells (bosses,
fb-*) — they rely on `addMoreScript` area triggers, so the script-tile
mechanism is required beyond BEVE.

## Art inventory

- Skill sheets: 3 of 13 loaded (skill7/8/12); the rest arrive with real
  combat skills.
- npcpic: 6 of 30 pairs used; heavy later-chapter ones: `yj` (×327 refs!),
  `csm` (×34).
- UI: 1 of 7 `.ini` 9-patches ported (k6); `ui/menu, menu2, sxjf, zbk, jnk,
  wqjf` all pending the ad-screen port; the main menu is text-drawn.
- Timed (type-1) anims: exercised already (start.sprite); next users:
  `tanhao`, `shengji`, `skill_icon`.
- MIDP transforms: shipped art uses ONLY 0/2/5 — flipV(1), rot180(3) and
  mirror-rotations (4/6/7) in `renderSpriteFrame` are dead-by-data.
- Truly dead: `klfs/klgx/klzs` (zero refs anywhere), `box.sprite` slots 0-1.

## Bytecode-audit residue (2026-07-18, 8 verifiers × 402 claims → 43 hits)

Fixed the same day (commit "bytecode audit fixes"): saunter-gated NPC
collision (al.m:Z — plain routed NPCs pass through the player), the setRoute
walkFlag back-step mode, per-enemy speed (enemy.db col30) + aggro (col31×16)
+ spawn counters 20/20, hurt-on-every-hit + face-attacker + iframes order +
the facing broad-phase in the hit scan, leash walk-home (no teleport),
setEnemyDir arg swap, setPlayerTo's camera flag, setNpcFlash/goblin-19
overlay drops, toCue min-skip semantics, mosaic pacing (1/1, double lattice,
block >13), book panel 0xD5BC5E, fx per-map reset, walk gates per f.g()
(cast/hurt/level-up block input; cartoons do not).

Still open (latent — no reachable caller, or deliberate scope):
- **Skill type 25 EXISTS in skill.db** (ids 2/27: '17,19|18,19', spx=9) —
  needs the e:[B secondary list + per-copy random anim pick (t.d(2)) and its
  own tail; types 9/16/20/23/30/21/2 have their OWN tail quirks (jitter
  respawns, drift, extra shakes) that replace the shared ac.c() logic.
- Types 17/18/19 multiply the copy count by a screen-row factor
  ((caster.p−26+60)/80+1) in the shared parse — no shipped rows.
- `npcPlaySkill` also clobbers the static player-cast slot in the original.
- Walk-time probes: the original's held-key h()/a(false) fire touch-cell
  scripts, NPC interaction and drop pickup per frame; the mover also blocks
  on objects (kind-6), drops (q) and the aa[] eve cells — arrives with the
  .eve/трigger port (M7).
- A `setNowCamera` lock also confines WALKING to the locked window (the
  bounds statics are shared with the camera); the port walks the whole map.
- The cue band draws on a /ui/k5.ini am frame (x=(240−w)/2, y=136, wrap
  170px) and toSelectSay is a separate centred k6 box (row h 20, colours
  0xF1F1B3 / 0x400000, image-202 arrows) — the port's cue/select layouts are
  documented deviations pending the k5 asset + select rework.
- Trace-parity: f.B() interleaves hit-resolution + AI in ONE backwards loop
  (slot 0 = the LAST vector element; RNG draws interleave per enemy); the
  port's split forward loops reorder both — blocks the future oracle diff.
- aiClass col20 is comma-split with a RANDOM pick per spawn (both M5 rows
  single-valued).

## Proposed build order

- **M7 «выйти из wcww»**: eve-trigger runtime + script-tiles (addMoreScript /
  addTouchScript) · mid-game map swap · `main_return` · temp_toScript fix ·
  `main_toEffect` wiring (blocking) · real mission labels ·
  `map_setPlayerAlive` · `map_searchWay` (k=40) · `map_addBldg`/tanhao.
- **M8 «город wc»**: mission tracker · items/economy + drops · notes/shop
  screen (`ad`) + `note_*` · in-game menu/HUD · save backend + setIsSave ·
  audio (OGG) · saunter (`addNpcSaunter`).
- **M9 «глава 1»**: enemy→player damage + player hurt/death/revive · combo
  attack (h-cycle) · skill damage `f.C()` · level-up (k=7) + XP · boss AI
  `f.h`/`f.i` + projectiles · enemy palettes · OBJ type-2/3 spawns · world
  map (`ar`/`bm_*`) · foreground layer pass.

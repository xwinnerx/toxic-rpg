# FORMATS.md — authoritative binary asset spec

Ground truth for the Dart/Flutter loaders (roadmap phase F1/F2). Every layout below is transcribed from the **actual loader** in `reverse/decompiled/` or the reversing tool in `reverse/tools/` — not inferred from magic bytes. When porting, treat this file as the contract and validate the Dart reader against the original bytes.

## Byte-reader semantics (critical — endianness is per-field, not per-file)

The engine reads through helper class `t` (`reverse/decompiled/t.java`). It takes an **endian flag** per call, so the *same file* mixes big- and little-endian:

| Call | Bytes | Flag `0` | Flag `1` |
|------|-------|----------|----------|
| `t.a(is)` | 1 | unsigned byte | — |
| `t.b(is, f)` | 2 | **big-endian** u16 `(b0<<8)\|b1` | **little-endian** u16 `b0\|(b1<<8)` |
| `t.a(is, f)` | 4 | **big-endian** i32 | **little-endian** i32 |

The 4-byte magic of every container is read with flag `0` (big-endian), so it equals the ASCII bytes in file order (`'B','L','A','Y'` → `0x424C4159`). **All numeric payload fields in BLAY/BSET are read with flag `1` = little-endian.** The `.eve`/`.obj` tool (`EveDump.java`) likewise reads magic big-endian (`DataInputStream.readInt`) but all payload u16/i32 little-endian. **Do not assume a global endianness.**

Length-prefixed strings (in `.eve`/`.obj`, and script string pools) are: 1 byte `len` (char count) followed by `len` × 2-byte **little-endian** code units → a UTF-16LE string.

---

## BLAY — tilemap layer  · loader `w.java` · 80 files (2 per map)

```
i32  magic   = 0x424C4159 'BLAY'      (big-endian)
u8   version = 3                       (reject otherwise)
u16  tileW                             (LE)   ← w.c()
u16  tileH                             (LE)   ← w.d()
u16  cols                              (LE)   ← w.a(), width in cells
u16  rows                              (LE)   ← w.b(), height in cells
u16[cols*rows]  cells                  (LE)   row-major: cell(x,y) = cells[y*cols + x]
```

Each 16-bit cell is bit-packed:

| Bits | Field | Decode |
|------|-------|--------|
| 0–8 (9) | tile index **+1** | `(cell & 0x1FF) - 1` → index into the tileset; `-1` = empty |
| 9–11 (3) | flags | `(cell >> 9) & 7` → flip / collision bits |
| 12–15 (4) | tileset index **+1** | `((cell >> 12) & 0xF) - 1` → which BSET; `-1` = empty |

**Validated by `reverse/tools/Export.java` across all 80 files (0 errors; `size == 13 + cols*rows*2` for every file). All tiles 16×16 px.**

## BSET — tileset definition  · loader `ag.java` · 8 files (`*.set` + `*.set.png`)

```
i32  magic   = 0x42534554 'BSET'      (big-endian)
u8   version = 1
u16  tileW                             (LE)   ← ag.b   (16 in all 8 files)
u16  tileH                             (LE)   ← ag.c   (16 in all 8 files)
u16  cols                              (LE)   ← ag.d   (tiles per row in the .set.png sheet)
u16  rows                              (LE)   ← ag.e
i32  tileCount                         (LE)   (== cols*rows, verified for all 8 files)
tileCount × tile-record:
    u8 a, u8 b, u8 c, u8 d, u8 e       (5 per-tile attribute bytes; `b` used as a y/height term)
    u8 subCount
    i32[subCount]  subs                (LE)   (present only if subCount != 0)
```

Sheet placement of tile `n`: `srcX = (n % cols) * tileW`, `srcY = (n / cols) * tileH`. The `.set.png` is a separate indexed PNG loaded by image id. **Validated by `reverse/tools/Export.java` across all 8 files (0 errors, full consumption, cols×rows==tileCount, tiles 16×16).**

## BOBJ — map object/decoration placements  · tool `EveDump.java` · 40 files

```
i32  magic = 0x424F424A 'BOBJ'        (big-endian)
u8   (version/unused)
u16  count                             (LE)
count × object:
    u8   type
    u8   sub
    u16  x                             (LE)
    u16  y                             (LE)
    str  param                         (len byte + UTF-16LE; e.g. "/map/shu.sprite,/map/shu.png")
    i32  id                            (LE)
```

## BEVE — map event triggers  · tool `EveDump.java` · 40 files

```
i32  magic = 0x42455645 'BEVE'        (big-endian)
u8   (version/unused)
u16  count                             (LE)
count × event:
    u16  id                            (LE)
    u16  tileX                         (LE)
    u16  tileY                         (LE)
    str  scriptPath                    (len byte + UTF-16LE; e.g. "/dyrd-xszd.s")
```

Event behaviour lives in the referenced `.s` script → gated on the script VM (F3).

## RC — packed archive + `.s` compiled scripts  · tool `reverse/tools/RcDump.java`

`RcDump.java` is the authoritative unpacker/disassembler (formats reversed from `an.java` rc / `m.java` module / `i.java` VM). It emits `reverse/scripts/INDEX.txt` (directory: `hash off len name`), per-script `.s.txt` disassembly (163/163), and the raw unpacked `.s` under `reverse/converted/scripts/`. RC header: `'RC'` magic + version + 4-byte uncompressed length + 16-byte digest + directory of cumulative `off/len/name` entries + concatenated payload. Uncompressed, unencrypted.

**⚠ SOURCE SCRIPTS FROM THE `.rc` (i.e. `reverse/converted/scripts/`), NOT the loose `heroes-of-warcraft-dota/gamess/*.s` etc.** The loose on-disk `.s` files can be a **stale build**: e.g. loose `gamess/mainmenu.s` is 1588 bytes and is missing content the packed 1614-byte version (in `gamess.rc`) has — verified by VM trace-parity (the loose copy drops the "More games" URL and misaligns the string pool). `begin.s` is identical in both, which masks the problem. The `.rc`-unpacked copies match `INDEX.txt` lengths and are authoritative.

Compiled `.s` layout (see `RcDump.java` + `gamess_*.s.txt`): string/constant pool (2-byte-len UTF-8 entries = api-command names + literal dialog text) → function table (name + instruction count) → opcode+operand bytecode. Stack ops: `push` / `api <name>` / `return` / jumps. Disassembly is human-readable; the VM semantics (opcode meanings + the 229 api-commands) are what F3 reimplements.

## DB — balance tables  · `gamedb/*.db` (7 files) · loader `u.java` · **confidence: SOLID** (F1-S1 closed)

The reader is **`u.java`** — `u.a(String path)`. `t.a(path)`/`t.a(u, key)` are thin
wrappers, which is why greps for `.db` only ever hit `ad`/`aj`/`ao`/`r.java`.

```
u16 magic      == 0x4442 'DB'      ← read BIG-endian ALWAYS (u.java hardcodes le=0 here)
u8  version    == 1                (else the loader returns null)
u8  flags      → le  = (flags & 0x80) >> 7    0 = BIG-endian for EVERYTHING after
                → enc = flags & 0xF            must be 1 (UTF-16); else null
i32 totalLen                       (== file size)
u8  keyColIndex                    (must be < colCount)
u8  colCount
u16 rowCount
colCount × { u8 type, <string> name }                    ← the schema
rowCount × colCount × <value>                            ← ROW-major on disk
```
`<string>` = `u16 byteLen` then `byteLen/2` chars, **each char read as an
endian-aware u16** (not a byte blob). `<value>` by column `type`:
**1** = u8 · **2** = u16 · **3** = i32 · **4** = `<string>`.

Traps:
- **The endianness is per-file, from the flag byte** — do not assume. Every
  shipped table has `flags = 0x01` → `le = 0` → **big-endian**, but the reader
  supports both and the magic is big-endian *regardless*.
- **On disk it is row-major** (row outer, column inner) even though `u` stores
  each column as its own array. Reading column-major silently yields garbage.
- **Values come out UNSIGNED and STRINGIFIED.** `u.a(int row)` returns a
  `String[]` of every column via `"" + (v & 0xFF)` / `& 0xFFFF` — the whole API
  boundary is strings, which is why callers like `aj.a(int)` parse them back.
- The key column is `keyColIndex`; `u` builds a `key → rowIndex` hashtable from
  its stringified value. `u.a(String)` looks up that key.

Verified against `enemy.db`: `magic=0x4442 ver=1 flags=0x01 (BIG, UTF-16)
len=16890 (== file size) keyCol=0 cols=32 rows=88`.

## SPRX — sprite/animation sheets  · loader `ac.java` · 106 files · **BIG-ENDIAN** · validated across all 106 by `Export.java`

```
i32  magic = 0x53505258 'SPRX'            (big-endian, like all SPRX ints/shorts)
u8   version == 34 (0x22)
u8   flags   (bit0==1 required; bit2 set → module-rect block omitted)
i32  moduleCount
 [if !bit2]  moduleCount × { i16 x, i16 y, i16 w, i16 h }   ← sub-rects of the paired .png
i32  frameCount
 frameCount × frame:
   i32 n7, i32 n8, i32 n9                 (group counts)
   i16[4] box                            (frame bounds: top,bottom,left,right = minY,maxY,minX,maxX — ac.java:337-359: n()=box[1]-box[0]=height, m()=box[3]-box[2]=width)
   n7 × { i16 module, i16 dx, i16 dy, i16 transform }   ← DRAWABLE placements (signed offsets)
   n8 × { i16 x, i16 y, i16 w, i16 h }   ← group 2 = the frame's COLLISION RECTS
   n9 × { i16 ×2 }                       (group 3 — unused by all 106 sprites)
i32  animCount
 animCount × { i32 n10, u8 type, i32 param, n10 × (type==1 ? {i16 frame, i16 dur} : {i16 frame}) }
```

The 8 MIDP `drawRegion` transforms are the `transform` field per part; `ac.java` fields `a[8][8]`/`b[8][4]` are the composition/corner-remap tables (transcribe for the renderer). Dart loader: `game/lib/formats/sprite.dart` (golden-tested vs `logoSecond.sprite`).

**⚠ Group 2 is the combat system, not metadata.** `ac.a()` (ac.java:302-312)
takes the **first** group-2 rect as that frame's hit volume, and `ac.a(ac)`
(:407-414) AABB-tests two sprites' current rects offset by their world
positions via `t.a(int ×8)` (t.java:383-388 — **inclusive** `<=`, and a zero w
or h short-circuits to false). A zero w/h therefore means *"cannot hit this
frame"*: that is how the engine gates damage to a swing's active frames instead
of by a timer. **52 of 106 sprites / 758 frames** carry them — the port
discarded all of them until M5 (PORTING\_NOTES P25). The data also settles the
hit model: `sword.sprite` has **zero** volumes, so the blade is not the hitbox —
the player's is the `effect.sprite` overlay. Per-sprite counts: `SPRITES.md`.

**8 MIDP `drawRegion` transforms** are applied per module; `ac.java` carries the exact permutation tables (transcribe verbatim for F2):

```
// ac.java field a[8][8] — transform composition table
{0,1,2,3,4,5,6,7},{1,0,3,2,5,4,7,6},{2,3,0,1,6,7,4,5},{3,2,1,0,7,6,5,4},
{4,6,5,7,0,2,1,3},{5,7,4,6,1,3,0,2},{6,4,7,5,2,0,3,1},{7,5,6,4,3,1,2,0}
// ac.java field b[8][4] — corner remap per transform
{6,5,2,1},{7,4,3,0},{4,7,0,3},{5,6,1,2},{1,2,5,6},{0,3,4,7},{3,0,7,4},{2,1,6,5}
```

In Flame each transform = `(rotation ∈ {0, π/2, π, 3π/2}, flipH ∈ {false,true})` fed to `SpriteBatch.add(rotation:, flip:)`. Build a `transformCode → (radians, flipH)` lookup.

## PLTE — runtime palette-swap tables · 26 files · **already handled**

`[u16 nameLen][ASCII base image name]` + ~8 header bytes + run of 3-byte RGB triples. Original patches the base indexed PNG's PLTE chunk and re-decodes. **Pre-baked to RGBA variants in `reverse/converted/recolored/` — ship those; do not replicate runtime PLTE patching (no synchronous Flutter equivalent).**

## PNG / MIDI / INI

- **PNG** ×186 — all indexed (color-type 3, 8-bit). Ship as-is; recolored variants come from `recolored/`.
- **MIDI** ×12 (`music/`) — standard SMF. Pre-render to OGG offline (FluidSynth + GM soundfont); no runtime synth on Flutter/Android.
- **INI** — plain ASCII key/value (`config.ini`, `ui/*.ini` keypad layouts). Read directly.

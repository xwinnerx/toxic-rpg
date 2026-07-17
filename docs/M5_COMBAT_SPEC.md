Read all the referenced files plus verified the load-bearing facts against bytecode and the real `.db`/`.sprite` assets. Spec follows.

---

# PORT SPEC — M5: First combat (First Blood + sword trial)

Confidence: **[S]** = source/bytecode/asset-verified during this pass. **[U]** = inferred, needs the J2ME-Loader oracle.

---

## 0. What the first combat actually *is* [S]

Two separate fights in `/map/wcww/wcww.s`, gated on `event_getLabel(0)`:

| | label | script | enemies | win condition |
|---|---|---|---|---|
| **First Blood** | `0==1` | `wcww.s` instr 1078-1179 + `message.s` | 2× type **1**, ids 1/2, tiles (24,15)/(27,15), dir R/L, flag 0 | **NONE at script level** — `message.s` has no `getEnemyNum`. It sets mission 9→13 ("return to the city and report") and returns. The "win" is a mission-label change + walking north through the `/wcww-wc.s` .eve strip. |
| **Sword trial** | `0==2` | `wcww.s` instr 1192-1313 | 3× type **85**, ids 3/4/5, tiles (6,3)/(4,9)/(9,8), dirs D/U/L, flag 1 | `getNowEnemyNum()→loc[5]`; spawn ×3; `getEnemyNum(loc[5])` — **blocks** until `enemies.length <= loc[5]`. |

Enemies spawn **frozen**: `wcww.s:1173 map_isEnemyRun(0)`. `message.s:115 map_isEnemyRun(1)` is the instruction that starts the fight (after "Don't let him leave here alive! Kill him!"). `message.s:104 map_delectScriptTile` deregisters its own trigger — one-shot. The trigger is registered *at runtime*, not from `.eve`: `wcww.s:1120 map_addMoreScript("/map/wcww/message.s", 20, 1, 20, 9)` → a **1-wide × 9-tall tile column at x=20, y=1..9** [S: `f.java:2328-2332`, `n142 = n139+1-n141 = 1`, `n143 = n138+1-n140 = 9`].

**Both fights use the same AI**: `enemy.db` col20 (类型) == 1 for *both* type 1 and type 85 → melee (`f.a(aj,i,tx,ty)`). Only the subtype differs (col24 AI等级: type 1 → i=1, type 85 → i=4). **No boss (d==3), ranged (d==2) or turret (d==4) AI is needed for M5.** [S — dumped from `gamedb/enemy.db` this pass]

---

## 1. Smallest playable vertical slice

**In scope (the whole slice is d==1 melee):**

1. `formats/db.dart` — the DB loader (blocker: nothing else can spawn an enemy).
2. `engine/rng.dart` — Java-exact LCG + `t.d(n)` / `t.a(a,b)`.
3. `formats/sprite.dart` — **stop discarding collision rects** (group 2). Currently line 79-81 skips `n8*4` shorts. Those *are* the hitboxes; nothing hits without them.
4. `game/enemy.dart` — `Enemy extends Actor` + `aj.e()` states 0,1,2,4,5,6.
5. `game/combat.dart` — `f.B()` hit scan, `f.a(x,aj)` damage, melee AI + chase + leash.
6. `game/enemy_handlers.dart` — the ~10 live commands.
7. `world.dart` — `enemies` list, surround slots, `enemiesVisible`/`aiRun`, wait poller, extended `stepFrame()`.
8. Assets: `dj`, `sis`, `cxdh`, `effect`, `skill12`, `gdg`, `look` (+`sword.sprite`, no png) → `assets/` + pubspec. **None are currently shipped.** [S — checked `game/assets/`]

**Deferrable without breaking First Blood:**

- **Drops / exp / level-up** (`aj.h()`, `aj.b()/c()/d()`) — nothing in `wcww.s` reads them.
- **Skills / projectiles / `ao.java`** — no skill state (3) is reachable for d==1, i∈{1,4}.
- **`f.a(x,int,int,boolean)`** — the terrain-collision mover. Enemy movement can be a naive per-axis step for M5; wcww is open field. **[U] flag: goblins will walk through walls.**
- **Boss/ranged/turret AI, `map_getEnemyHp`, `map_setRepetition`, `f.x()`'s boss/player-HP waits** — arm the same single `h` slot; only the `getEnemyNum` branch is needed.
- **`map_setEnemyLook`** can ship as a stub for a *playable* slice, but `message.s` calls it 5× — the cutscene reads wrong without it. Cheap (7-anim `look.sprite` above the head). Put it in.
- **The sword trial's `map_wearEquip`** — see §7 open question O1. First Blood is playable without any equipment code; the trial is not *correct* without it.

---

## 2. `map_addEnemy` — arg order + type resolution

### 2.1 Signature [S]

```
map_addEnemy(typeId, instanceId, tileX, tileY, dir, spawnFx)   // 6 args, PUSH order
```

Verbatim, `reverse/scripts/map/map_wcww_wcww.s.txt:1083-1089`:

```
  1083: push 1
  1084: push 1
  1085: push 24
  1086: push 15
  1087: push 3
  1088: push 0
  1089: api map_addEnemy(1, 1, 24, 15, 3, 0)
```

The handler pops in reverse **and then re-reverses**, so the impl reads left-to-right in script order — do **not** double-reverse (`f.java:2045-2051`):

```java
boolean bl = i2.a(); int n87=i2.e(); n88; n89; n90; int n91=i2.e();
this.a(n91, n90, n89, n88, n87, bl);   // == a(typeId, instanceId, tileX, tileY, dir, spawnFx)
```

Impl `f.java:2604-2617`:

```java
aj2.a(n2);                              // typeId → enemy.db row
aj2.Q = (short)n3;                      // instanceId  ← the handle other cmds address
aj2.R = (short)(n4 * 16 + 8);           // home anchor X  == spriteAnchorX()
aj2.S = (short)((n5 + 1) * 16);         // home anchor Y  == spriteAnchorY()  (BOTTOM edge)
aj2.c(aj2.R, aj2.S);                    // live pos = home
aj2.j = (byte)n6;                       // dir 0=U 1=D 2=L 3=R
if (bl) { aj2.k = 6; aj2.c(j.a("/cxdh.sprite","/cxdh.png")); }  // STATE 6 = emerge
else    { aj2.a(true); }                                        // STATE 0 = idle
```

- `R`/`S` are **exactly** the port's existing `spriteAnchorX/Y`. Reuse them.
- **Guard, first statement:** `if (n) return;` — `n:Z` = `map_setIsBackTown`. Silent no-op, args not consumed. [S]
- `aj2.k = (short)6` is a **CFR artifact** — bytecode is `bipush 6; putfield aj.k:B`. That's `x.k:B` (state), **not** `aj.k:S` (HP). [S: `f.class` offset 79-81, CP `#478 = aj.k:B` vs `#479 = aj.k:S`]
- The `if (v)` hard-mode scaling block (`f.java:2618-2628`) never fires in M5 (`v` set only by `map_setRepetition`). Port it or skip it; skipping is safe.

### 2.2 Two ID namespaces — the #1 porting trap [S]

| field | source | matched by |
|---|---|---|
| `x.s:S` = **TYPE** | arg1 (also the `enemy.db` key) | `removeEnemy`, `addEnemyHp`, `addEnemyAttack`, `setEnemyAction`, `setViewToEnemy`, `getEnemyHp` |
| `aj.Q:S` = **HANDLE** | arg2 | `setEnemyDir`, `setEnemyCartoon`, `setEnemyRoute`, `setEnemySpeed`, `addEnemyEffect`, `setEnemyFlash`, `setEnemySite`, `setMissionEnemy` |

Both lookups scan the vector **backwards** (`size-1 → 0`) and return the first hit → with duplicate types the type-keyed family hits the **most recently spawned**. Port the direction literally.

`message.s`'s `map_setEnemyDir(1, 0)` / `(2, 0)` address **handles** 1 and 2 (both are type 1 — degenerate, but the `beach` script disambiguates: it spawns handles 557/558 of types 30/32 and then calls `map_setEnemyLook(557,4)`).

### 2.3 `.db` loader — **required**, and it is small [S]

`aj.a(int n2)` is the whole resolver (`aj.java:106-118`): stringify the type id → key into `/gamedb/enemy.db` → the row's **col21/col22 are the sprite/png paths**. `ah.c[]` is not involved for the body sprite. So yes, **M5 needs a DB loader**. Table: `gamedb/enemy.db` only (32 cols × 88 rows).

Format, transcribed from `u.java` and re-verified by dumping the file this pass:

```
u16 magic (ALWAYS big-endian) == 0x4442 'DB'
u8  ver == 1
u8  flags   → le = (flags & 0x80) >> 7   (0 ⇒ BIG-endian for everything after)
            → enc = flags & 0xF          (must be 1 = UTF-16)
i32 totalLen (== file size)
u8  keyColIndex
u8  colCount
u16 rowCount
colCount ×  { u8 type, u16 byteLen, byteLen/2 × u16 char }     // column names
rowCount ×  colCount × value                                   // ROW-MAJOR
   type 1 = u8, 2 = u16, 3 = i32, 4 = string (u16 byteLen + chars)
```
`enemy.db` header measured: `magic=0x4442 ver=1 flags=0x01 → le=0 (BIG) enc=1 len=16890 keyCol=0 cols=32 rows=88`. Values are read **unsigned** (`u.java:178/183`). This upgrades `FORMATS.md`'s "DB — confidence: medium" to solid.

**Columns M5 needs** (names verified as codepoints):

| col | name | → field | type 1 (First Blood) | type 85 (trial) |
|---|---|---|---|---|
| 0 | ID (key) | `x.s` | 1 | 85 |
| 3 | 生命 | `i:S`=max, `k:S`=cur | **80** | **60** |
| 4 | 攻击 | `x.v:S` | **11** | **13** |
| 5 | 防御 | `aj.z:S` | **4** | **0** |
| 6 | 命中 | `x.w:S` | 10 | 0 |
| 7 | 躲闪 | `aj.A:S` | 1 | 0 |
| 8 | 暴击 | `x.x:S` | 10 | 0 |
| 20 | 类型 | `aj.d:B` (AI class) | **1** | **1** |
| 21/22 | 精灵/图片 | `x.c` (ac) | `/dj.sprite` + `dj` | `/sis.sprite` + `sis` |
| 23 | 调色板 | `aj.N:S` | "0" → skip | "0" → skip |
| 24 | AI等级 | `i:B = v%10`, `s:B = v~/10` | **1** | **4** |
| 30 | 移动速度 | `x.n:B` **and** `x.o:B` | 3 | 4 |
| 31 | 视口范围 | `aj.d:S` **and** `aj.e:S` = v×16 | 5 → **80 px** | 5 → **80 px** |

Cols 9-19 (drops/exp) and 25-29 (weapon/effect overlays) are **deferrable** for M5 — but see §4.3: cols 11-15/20 draw RNG **at spawn time**. Both M5 types have col26/28 == "0" so no weapon/effect overlay is attached. [S]

Sprite sanity check (ran `dump_sprite` this pass): `dj` = 48 modules / 64 frames / **21 anims**; `sis` = 60/53/**25**. 21 anims is enough for the enemy table 0-19 and *not* enough for a 24-anim table — independent confirmation that enemy hurt is **12-15**, not 20-23.

---

## 3. Enemy state machine, AI numbers, player attack

### 3.1 The state field [S]

**One byte, `x.k:B`**, set by `al.l(int)`. CFR renders it `this.k = (ac)((byte)n2)` — the `(ac)` cast is an artifact (`putfield #64 // al.k:B`). Handlers are split across two switches on the *same* field:

- `al.e()` — `lookupswitch {0,1,10,30,40}`
- `aj.e()` — `tableswitch {2..7}`, and it calls `super.e()` (=`al.e()`) **first**

| k | meaning | handler | M5? |
|---|---|---|---|
| 0 | idle | `al.e()` case 0 | ✅ |
| 1 | move-to-target | `al.e()` case 1 → `a()` step + `f(t,u)` arrival | ✅ |
| 2 | attack | `aj.j()` | ✅ |
| 3 | skill | `aj.k()` | ❌ unreachable for d==1,i∈{1,4} |
| 4 | hurt | `aj.i()` | ✅ |
| 5 | die | `aj.g()` | ✅ |
| 6 | spawn/emerge | inline in `aj.e()` | ✅ (trial uses flag=1) |
| 7 | level-up freeze | `aj.e()` case 7 = bare return | player only |
| 10/30/40 | cartoon / route walk / forced move | `al.e()` | ❌ |

**`x.k:B` (state) vs `aj.k:S` (HP) vs `aj.k:Z` (level-up flag)** are three fields CFR prints identically. `aj.i()` contains `if (k:S <= 0) k:B = 5;` on *adjacent bytecodes*. Never trust a CFR cast on `k`.

### 3.2 Enemy anim table (d != 0), slot order **D,L,U,R** [S]

```
stand  0..3     (j==1→0, j==2→1, j==0→2, j==3→3)   ← al.a(boolean)
walk   4..7     (D4 L5 U6 R7)                       ← al.a()
attack 8..11    (D8  L9  U10 R11)                   ← aj.j()  (no combo; d==0 adds +h)
hurt   12..15   (D12 L13 U14 R15)                   ← aj.i()
die    16..19   (D16 L17 U18 R19)                   ← aj.g()
```
The mapping is a **permutation, not identity** — `al.a(boolean)` is `j==1→e(0), j==0→e(2), j==2→e(1), j==3→e(3)`. The port's existing `Actor._standByDir = [2,0,1,3]` already encodes exactly this. Reuse.

`aj.e(int)` bounds-checks (`if (n2 >= c.d()) { println; return; }`) — an out-of-range anim silently no-ops.

### 3.3 Statics + hitbox table [S]

```
aj.e = 30      // attack cooldown, frames  (≈2.4 s @ 80 ms)
aj.b = 200     // corpse → respawn delay, frames (≈16 s)
f.j  = 64      // leash box side, px (centred on R,S)
f.k  = byte    // wander duration — a GLOBAL static SHARED by all enemies (quirk; port literally)
```
`switch (aj.d:B)` — **the AI-class byte**, *not* the `d:S` view range assigned 13 bytes earlier (CFR makes this look self-referential; bytecode is `getfield #115 // d:B`). For d==1 (both M5 types):

```
q:S = 20   r:S = 10   f:S = 50   g:S = 30
```
(`q`/`r` = body box W/H; `f:S`/`g:S` = per-axis attack range. Ctor defaults `f:S=g:S=70`, `d:S=e:S=100`, overwritten by the db.)

**Collision trap:** `aj.f:B` (cooldown counter) vs `aj.f:S` (X attack range) — `f.java:4003` writes `f:B`, `f.java:4005` reads `f:S`. Same for `g:B` (wander counter) vs `g:S` (Y range).

### 3.4 Melee AI — `f.a(aj, subtype, targetX, targetY)`, verbatim [S]

Called from `f.B()` as `this.a(enemy, enemy.i:B, surroundSlot[n][0], surroundSlot[n][1])`.

```
if (k==4) { if (sub==1) {c=0; f:B=0;} else if (f:B < sub*4+2) f:B = t.a(sub*4+2, sub*5+5);  return; }   ← RNG
if (k==5) return;
if (sub==0 || sub==10) return;                       // passive  (sub==10 unreachable: i = col24 % 10)
if (playerL==false && INSIDE aggro(d:S,e:S)) {
    f:B++;
    bl = false;
    // HORIZONTAL band — parenthesized, true centre-to-centre
    if (abs(px - o) < f:S && abs((py - pr/2) - (p - r/2)) < r:S/2 + 2) {
        j = (o - px <= 0) ? 3 : 2;                   // face R / L
        if (f:B >= 30) bl = true;
    }
    // VERTICAL band — NOT parenthesized. ORIGINAL BUG. Port verbatim.
    else if (abs(py - pr/2 - p - r/2) < g:S && abs(px - o) < q:S/2 + 2) {
        j = (p - py <= 0) ? 1 : 0;                   // face D / U
        if (f:B >= 30) bl = true;
    }
    g:B = 0;
    if (bl) { l(2); f:B = 0; c:S = 0;
        if (i==3) { if (t.d(10) < 3) a:I = t:B+1; }          // = 8   ← RNG
        else if (i==4) { if (t.d(10) < 7) a:I = t:B+1; }     // = 8   ← RNG  (type 85!)
        else if (i==5) { a:I = t:B+1; }
    }
    else if (c:S > 20) chase(enemy, targetX, targetY);
    c:S++;
} else leash(enemy);
```

The vertical term is `playerCentreY - (p + r/2)`, i.e. biased by a full `+r` versus the symmetric form. **Do not "fix" it.** `aj.t:B = 7` (ctor, never reassigned) so `t+1 = 8`.

Aggro test `aj.a(px,py,hw,hh)` is an **inverted predicate** — returns TRUE when **OUTSIDE**:
```java
return Math.abs(px - this.o) > hw || Math.abs(py - (this.p - this.r/2)) > hh;
```
Note the asymmetry: the player's **raw p** (feet) is compared against the enemy's **centre** (`p - r/2`), with integer division. Every aggro call site negates it — but the same helper is used un-negated elsewhere; polarity is per-call-site.

`f.a.l == 0` gate: that's `al.l:Z`, assigned exactly once (`iconst_0` in the `al(f)` ctor) and never written again → **permanently false, vestigial**. Port as always-pass (or omit).

**Chase** `f.a(aj,tx,ty)` and **leash** `f.c(aj)`:
```
chase: if (c:S > 100) { c:S=0; a(false); return; }      // give up
       f:B = 30;                                        // attack instantly ready on arrival
       if (k != 1) l(1); else if (!f:Z) { c:S=0; a(false); return; }
       // axis-greedy, 2px deadband; the X branches gate on the PLAYER's p, not ty:
       o - tx <= -q:S/2 + 2 && abs(p - py) > r:S  → j=3
       o - tx >  q:S/2 - 2 && abs(p - py) > r:S  → j=2
       p - ty <= -r:S/2 + 2                       → j=1
       p - ty >  r:S/2 - 2                        → j=0
       else a(false)

leash: c:S = 0; g:B++; f:B = 30;
       if (INSIDE 64×64 box at (R-32, S-32)) {
           if (k != 1 && g:B >= 20) {
               if (t.a(0,100) > 50) return;               ← RNG (1 draw)
               g:B = 0; j = t.a(0,3); f.k = t.a(6,10); l(1);   ← RNG (2 more draws)
           } else if (g:B >= f.k || !f:Z) a(false);
       } else if (g:B >= 10) { q:Z = true; k:B = 1; e(R, S); }   // return home
```
`a(boolean)` is **conditional**: `if (k:B == 1 || force) { l(0); <stand anim per j>; }` — `a(false)` only resets from state 1.

### 3.5 Surround slots [S]

Rebuilt **every frame** in `f.d()` (`f.a:[[S = new short[4][2]`):
```
slot0 = (px,      py - 24)   // above
slot1 = (px,      py + 24)   // below
slot2 = (px - 30, py)        // left
slot3 = (px + 30, py)        // right
```
`f.B()` hands slot index `n4` = the running index of **filter-surviving actors of ANY class** (not just melee), then `n4 = min(3, n4)`. The vector iterates **backwards**; the 8 skip-`continue`s do **not** consume a slot index. Only d==1 reads the slots.

### 3.6 Player attack path [S]

```
f.g(), input phase:
  if (k:S <= 0 || k:B==3 || k:B==7 || k:B==4 || npcActive) return;   // ← k:S then k:B ×3!
  if (ap.a(131136)) {                       // LEVEL-triggered: ap.a() peeks, never clears
      if (pickupItem(true)) return;
      if (!f.b:Z) return;                   // map_setCanAttack; default true
      f.a.g:B = (k:B == 2) ? currentAnimFrame : 0;    // combo input buffer
      a.l(2);                               // → state 2. NO DAMAGE HAPPENS HERE.
      if (c == null && j < 5) autoFaceNearestEnemy();
  }
```
**The keypress deals no damage.** All damage is resolved in `f.B()`.

Player attack anim (d==0): `8 + slot*3 + h:B`, h∈0..2 → D 8/9/10, L 11/12/13, U 14/15/16, R 17/18/19. Combo chain (`aj.j()`):
```
if (c.c() || (h==0 && g:B >= c.g() - 2)) {
    if (d != 0 || g:B < c.g() - 2)  { a(true); h=0; g:B=0; }        // END → idle
    else { g:B = 0; h = (h+1) % 3; e(base + h); }                    // CHAIN
}
```
Because FIRE is level-triggered, `f.g()` refreshes `g:B` to the live anim frame every held frame → holding FIRE chains. **`aj.h:B` (combo) ≠ `aj.h:S` (LEVEL).**

Combo-3 lunge (`h==2`): per-frame table indexed by `ac.e()` — D `{3,2,1,0,0,0}` on +y, U `{-3,-2,-1,0,0,0}` on -y, L `{-3,…}` on x, R `{3,…}` on x. Plus `f.a(2,2,1)` / `f.a(1,2,1)` — that's the **screen shake**, not damage (the port's existing `ScreenEffects.setTremor`).

### 3.7 The hit test — the effect sprite IS the hitbox [S]

`f.B()` player→enemy, after the skip list:

```java
if (enemy.c:Z) {                                              // i-frames elapsed
  if ((player.a(enemy) /*band pre-gate*/) && f.a.b.a(enemy.c) /*ac vs ac*/) {
      this.a((x)player, (aj)enemy);       // damage
      this.a(0, 5, enemy, 1);             // spark: skill12.sprite anim 5 on the enemy
  }
  if (enemy.k:S <= 0) continue;           // dead-HP enemy doesn't swing back
}
if (enemy.k:B == 2 && f.a.c:Z) { …enemy→player… this.a(0, 12, player, 1); }
```

- `f.a.b` = the player's **`/effect.sprite`** overlay, `enemy.c` = the enemy's **body** sprite.
- **There is no attack-state check.** The player damages whenever `effect.sprite`'s *current frame* has a non-empty collision rect 0 that overlaps. Idle/walk anims have empty rects → no hit. **Fully data-driven.**
- `effect.sprite` = 51 modules / 136 frames / **37 anims** — lockstep with `actor1.sprite` (37 anims). `aj.e(int)` forwards the anim index to `a:Lac` (sword) and `b:Lac` (effect), **conditionally**: `if (d != 3 || i==1 || i==3 || i==6)`. For the player (d==0) it always forwards.
- Skip list: `if (b:B != 0 || k:B==5 || k:B==6 || g:Z==false || offScreen(x)) continue;`
- Pre-gate `aj.a(x)`: `j<2 ? abs(x2.o - o) <= q/2 + x2.q/2 : abs(x2.p - x2.r/2 - (p - r/2)) <= r/2 + x2.r/2`.

**`ac.a(ac)` — the primitive** [S]:
```java
short[] r1 = this.a(), r2 = ac2.a();                 // collision rect 0 of the CURRENT frame
if (r1[2]==0 || r1[3]==0 || r2[2]==0 || r2[3]==0) return false;
return t.a(this.i + r1[0], this.j + r1[1], r1[2], r1[3],
           ac2.i + r2[0], ac2.j + r2[1], r2[2], r2[3]);
```
`t.a(8 ints)` is **inclusive** (`<=`) — edge-touching counts. **Do not confuse `t.a(8 ints)` (AABB) with `t.a(2 ints)` (RNG range).**

**SPRX layout for the rects** (this is the change to `formats/sprite.dart`) [S, `ac.java:104-140` + `ac.a()`]:
```
b[frame] = [len, n7, n8, n9, box0..box3, <n7 parts × 4>, <n8 RECTS × 4>, <n9 pairs × 2>]
ac.a()      = rect 0    → offset 8 + n7*4,          count n8
ac.a(int n) = rect n    → offset 8 + n7*4 + n*4,    null if n >= n8
rect fields = (dx, dy, w, h), used as (ac.i + dx, ac.j + dy, w, h)
```
Dart's `SpriteFrame.g = [n7,n8,n9]` already records the counts — just keep the group-2 payload:
```dart
final rects = <List<int>>[];
for (var j = 0; j < n8; j++) { rects.add([r.i16be(), r.i16be(), r.i16be(), r.i16be()]); }
for (var j = 0; j < n9 * 2; j++) { r.i16be(); }   // group 3 still skipped
frames.add(SpriteFrame(box, [n7, n8, n9], parts, rects));
```

**[U] — one-frame staleness.** `ac.i`/`ac.j` are **screen** coords written by the *previous* frame's draw (`a[i].d(o - cam.d(), p - cam.e())`). `f.B()` runs in the update phase, so it tests last-frame positions. Both actors share the camera offset, so **world coords are equivalent** — but they are one frame *ahead*. With an inclusive AABB this can flip an edge case. Recommendation: use world coords, and record the deviation for oracle diffing.

---

## 4. Damage + RNG

### 4.1 The formula — `f.a(x attacker, aj victim)` [S]

There is **no** level scaling, **no** variance, **no** multiplicative model. Verbatim order:

```java
// 0. bl = (attacker == f.a) i.e. the player is attacking; also sets c = victim; u = 0
if (!bl && !t.b) return;                                        // t.b = config.ini isDead
// 1. hard invuln (map_setPlayerInv)
if (aj2.b:Z) return;                                            // BEFORE miss/damage/anim
// 2. DODGE — two-stage, SHORT-CIRCUITED
int n2 = t.d(1000);                                             // ← DRAW 1 (always)
if (n2 < aj2.A:S && (n2 = t.d(1000)) >= x2.w:S) {               // ← DRAW 2 (only if roll1 < A)
    aj2.a(0, false); return;                                    // floats "0", no damage, NO crit draw
}
// 3. (player-attacker only) stagger, gated on !(d==3 && i!=6) and i in {4,5}:
if (aj2.i != 2 && aj2.i != 3) {
    if (aj2.i == 4)      { if (t.d(10) < 3) { aj2.a:Z = true; aj2.g:B = 0; aj2.a:I = 5; } }  // ← DRAW
    else if (aj2.i == 5 && t.d(10) < 5) { aj2.a:Z = true; aj2.g:B = 0; aj2.a:I = 5; }        // ← DRAW
}
// 4. BASE DAMAGE — stored NEGATIVE, truncated to signed 16-bit (CFR HIDES the i2s)
int n3 = (short)(-(x2.v:S - aj2.z:S));
if (n3 >= 0) n3 = -1;                                           // always at least 1
// 5. CRIT — always drawn for a non-dodged hit
n2 = t.d(1000);                                                 // ← DRAW (always)
if (n2 < x2.x:S) { n3 *= 2; bl2 = true; if (bl) f.a(1,4,2); }   // ×2 exactly; NO i2s on the doubling
// 6. APPLY — skipped entirely while the knockdown flag is set
if (!aj2.a:Z) { aj2.b(n3); aj2.a(n3, bl2); }
```

`aj.b(int)` (`aj.java:962-970`) is **additive + clamped**, clamp order matters:
```java
k:S += n;  if (k < 0) k = 0;  else if (k > i:S) k = i:S;  k = (short)Math.max(m:S, k);
```
`m:S` = the HP **floor**, written **only** by `map_getEnemyHp` (1 putfield in the whole jar) → 0 for every M5 enemy. `aj.a(this.m = 3)` is a *different* field (`x.m:B`).

**Secondary path** `f.a(int, aj)` — flat, **no dodge, no crit, ZERO draws**, crit flag hard-`false`. Not reachable in M5 (skill/projectile only).

**Every `(byte)` cast CFR prints on `v/w/x/z/A/i/k` is an artifact.** Bytecode is `i2s; putfield …:S`. `aj` declares shadowing `byte v/w/x`; the `:S` refs resolve up to `x.v:S`/`x.w:S`/`x.x:S`. A naive transpile silently caps every stat at 127.

**On-hit reaction (player→enemy, `bl==true`)** [S]:
```
a:I = 3                                     // i-frames
if (d==3 && i!=6) { …boss path, skips flip+l(4)… }
else { j:B = attacker.j ^ 1;  l(4); }       // XOR 1 flips U↔D and L↔R
c:[S = !a:Z ? (player.h:B == 2 ? {4,3,2,0,0,0} : new short[6]) : {2,2,2,0,0,0}
c:Z = false
```
**Only the 3rd combo hit knocks back** (`f.a.h:B == 2` — the combo counter, not the level); hits 1-2 get an all-zero table (state 4 but no displacement). Enemy→player is different: `a:I = 6`, table **always** `{4,3,2,0,0,0}`, plus `N=true; H=0` (screen flash).

`aj.i()` consumes `c:[S` by **two different indices**: the knockdown path (`a:Z`) indexes by `g:B` (self-incrementing, capped at 5); the normal path indexes by `ac.e()` (the anim frame). Do not unify them.

**Death:** HP is checked at the **END of the hurt anim**, not at damage time (`aj.i()`): `if (c.c()) { g=0; a:Z=false; if (k:S <= 0) { k:B = 5; E:B = 0; } else a(true); }`. So an enemy always plays its full hurt anim before dying. (d==3/d==4 skip the anim entirely — not M5.)

### 4.2 i-frames vs hard invuln — two different mechanisms [S]

| | field | effect |
|---|---|---|
| hard | `aj.b:Z` (`map_setPlayerInv`) | `f.a(x,aj)` returns *before* miss/damage/knockback/anim |
| i-frames | `aj.a:I` | `aj.e()`: `if (a:I > 0) { a:I--; c:Z = false; } else c:Z = true;` — `f.B()` gates on `c:Z` |
| knockdown | `aj.a:Z` | suppresses **damage only** (`if (!aj2.a)`), reaction still plays |

`aj.a:I` values: 3 (player hits enemy), 5 (stagger roll), 6 (enemy hits player), 8 (=`t:B+1`, melee-AI roll), 20 (`getEnemyHp` resume). `aj` has **13 fields named `a`** — resolve every one by descriptor.

### 4.3 RNG — the whole inventory [S]

Exactly **three** `java.util.Random` instances in the jar. Only **one** drives gameplay:

| | field | role |
|---|---|---|
| **`t.a`** | `private static Random a = new Random();` | **THE gameplay RNG.** Reached *only* via `t.d(n)` and `t.a(min,max)`. |
| `f.a` | `public static Random a;` | weather/snow only (`f.k(int)`: 3 draws × 150 particles). **Must be a separate stream** or traces desync. |
| `j.a` | `public static Random a = new Random();` | **dead** — one `putstatic` in `j`'s own `<clinit>`, never read anywhere in the jar. Do not port. |

```java
public static int d(int n2) { return Math.abs(a.nextInt()) % n2; }              // [0, n)
public static int a(int n2, int n3) { return t.d(Math.abs(n3-n2)+1) + Math.min(n2,n3); }  // INCLUSIVE
```
Both consume **exactly one `nextInt()`**. Three defects to reproduce, not fix:
1. **Modulo bias** — port literally as `abs(nextInt()) % n`, **never** `nextInt(n)` (Java's `nextInt(int)` uses `next(31)` + rejection → different bit count and possibly a different draw count).
2. `Math.abs(Integer.MIN_VALUE) == Integer.MIN_VALUE` → ~1 in 2³² draws returns **negative** (`t.d(1000)` → -648).
3. `n == 0` throws (`% 0`). `n < 0` does **not** throw (returns `[0,|n|)`).

**Seeding is not reproducible against the original.** All three use no-arg `new Random()` (CLDC-1.0: time-seeded). So **trace parity does not mean value-matching the shipped jar.** It means: *our* seeded generator + *our* draw order must match a **seeded Java reference** of the same functions.

**Per-hit draw counts** — this *is* the harness's content:

| case | draws |
|---|---|
| roll1 ≥ A (no dodge attempt) | 2 (dodge1, crit) |
| roll1 < A, dodge **lands** | 2 (dodge1, dodge2) — early return, **no crit draw** |
| roll1 < A, dodge fails | 3 (dodge1, dodge2, crit) |
| + i∈{4,5} & player attacking | **+1** (stagger `t.d(10)`) |

Type 1 (A=1, i=1): 2 or 3. Type 85 (A=0, i=4): **always 3** (dodge1 never triggers roll2; stagger always drawn; crit always drawn).

**The short-circuit is the #1 desync hazard.** `if (n2 < aj2.A && (n2 = t.d(1000)) >= x2.w)` — Java `&&` means draw 2 happens *only if* draw 1 < A. Eager evaluation desyncs on every attack against A < 1000.

**Other draws in the M5 slice:**
- Melee AI hurt state: `t.a(sub*4+2, sub*5+5)` — 1 draw/frame while `k==4 && f:B < sub*4+2`.
- Melee AI attack start: `t.d(10)` for i==3/4 (type 85 → i==4 → `< 7`).
- Leash `f.c(aj)`: `t.a(0,100)` each frame that `k != 1 && g:B >= 20`; if ≤ 50, **2 more** (`t.a(0,3)`, `t.a(6,10)`). Otherwise 0.
- **Spawn-time draws in `aj.a(int)`**: cols 11/12 share **one** rolled index; cols 13/14 share a **second** roll; col 15 gets a **third**; col 20 does `t.d(len)` but is an int column (always length 1 → `t.d(1)` — still **consumes a draw**). Both M5 types have cols 11-15 == "0" or a single token, but **`t.d` is still called** → count them.

**Dart implementation** — Java's LCG is `seed = (seed * 0x5DEECE66D + 0xB) mod 2^48`, `next(32) = seed >>> 16`. Native Dart ints are 64-bit but **dart2js/CanvasKit ints are doubles (53-bit)** → `seed * 0x5DEECE66D` overflows. Use a 24-bit split (every partial product < 2⁴⁸ < 2⁵³, exact in doubles):

```dart
// lib/engine/rng.dart
class JavaRandom {                       // bit-exact java.util.Random
  static const _mHi = 1502, _mLo = 15525485;   // 0x5DEECE66D = _mHi<<24 | _mLo
  int _hi = 0, _lo = 0;                        // seed = _hi<<24 | _lo, each 24 bits
  JavaRandom(int seed) {
    final s = (seed ^ 0x5DEECE66D) & 0xFFFFFFFFFFFF;
    _hi = (s ~/ 0x1000000) & 0xFFFFFF; _lo = s & 0xFFFFFF;
  }
  int _next(int bits) {
    final lo = _lo * _mLo + 0xB;
    final carry = lo ~/ 0x1000000;
    final nlo = lo & 0xFFFFFF;
    final nhi = (_hi * _mLo + _lo * _mHi + carry) & 0xFFFFFF;
    _hi = nhi; _lo = nlo;
    final seed = nhi * 0x1000000 + nlo;                 // 48 bits, exact
    return (seed ~/ (1 << (48 - bits)));                // unsigned >>>
  }
  int nextInt() { final v = _next(32); return v >= 0x80000000 ? v - 0x100000000 : v; }
}

class Rng {                              // the port of t.d / t.a — ONE stream
  final JavaRandom _r;
  int draws = 0;                         // harness hook
  Rng(int seed) : _r = JavaRandom(seed);
  int d(int n) { draws++; final v = _r.nextInt(); final a = v == -2147483648 ? v : v.abs(); return a % n; }
  int range(int a, int b) => d((b - a).abs() + 1) + (a < b ? a : b);   // t.a(int,int), INCLUSIVE
}
```
`world.rng` = gameplay (`t.a`). If weather is ever ported, give it `world.weatherRng` — **never share**.

**Trace-parity harness (concrete):**
1. `reverse/tools/CombatOracle.java` — a single-file Java program that `new Random(SEED)`s, re-implements `t.d`/`t.a` verbatim, and drives `f.a(x,aj)` + the melee AI on the *dumped* type-1/type-85 rows, printing one CSV line per resolved hit: `frame,drawIndex,drawArg,drawResult,hp,state`.
2. `test/combat_trace_test.dart` — runs the Dart `CombatSystem` from the same seed against the same scripted inputs and diffs line-for-line.
3. `Rng.draws` asserted per hit against the table in §4.3.
This gives real parity on *order + count + value* without needing the jar to be seedable. The jar remains the oracle for **behaviour** (does the goblin lunge? how long to kill?), not for RNG values.

---

## 5. Which commands block the VM

**Blocking (suspend via `i2.a(false)`, resumed from `f.x()` in the per-frame tick):**

| command | mechanism |
|---|---|
| **`map_getEnemyNum(n)`** [S] | `t:S = max(0, pop()); h = ctx; ctx.a(false);` → `f.x()`: `if (t != -1 && b.size() <= t) { h.b(true); h.a(true); h = null; t = -1; }` |
| `map_getEnemyHp(id, pct)` | not M5, but arms the same slot |
| `map_getPlayerHp(pct)` | dead command (0 call sites) |

**Three facts that decide the port:**

1. **`map_getEnemyNum` is not a getter.** It pushes **nothing** at dispatch. `map_getNowEnemyNum` is the getter (`i2.g(b.size())`). The names lie.
2. **It always resumes RC = 1.** The resume is `h.b(true)` with a hardcoded `iconst_1`, and there is no `h.b(false)` anywhere in `f.java`. So the `if (RA == 0) goto <skip>` that follows **all 19** call sites is **dead code** — at `wcww.s:1290` it would skip the sword's reward line `"谜之剑：主人，我将永远效忠你。"`. **A port that leaves RC stale will silently skip the reward.** Set RC=1 on resume.
3. **`h`/`t` are single statics** — only one such wait can be armed process-wide, and the sentinel `t = -1` is the guard (the handler clamps negatives to 0, so a script can never arm -1 itself). Mirror the single-slot design.
4. **≥1 frame minimum.** The check lives only in `f.x()`, so the script suspends for at least one frame even if already satisfied.

**Non-blocking (all of them):** `map_addEnemy`, `map_removeEnemy`, `map_showEnemy`, `map_hideEnemy`, `map_isEnemyRun`, `map_setEnemyDir`, `map_setEnemySite`, `map_setEnemyLook`, `map_closeEnemyLook`, `map_getNowEnemyNum`, `map_setPlayerInv`, `map_setMissionLabel`, `map_getMissionLabel`, `map_setMissionNpc`, `map_tremorScreen`.

**Naming traps** [S]: `map_isEnemyRun(0|1)` is a **SETTER**, pushes nothing (0/31 sites read RC); `map_hideEnemy`/`map_showEnemy` take **ZERO args** and are **global** gates; `map_setEnemyAlive` **does not exist**.

**`map_hideEnemy` is not render-only** [S]: `j:Z` is read by `f.a(boolean)`, which rebuilds the flattened actor array `f.a:[x]` — and that array drives **both** the draw loop *and* the per-frame `e()` update loop. So hidden enemies **stop thinking, moving and attacking**. It also drops vector `l` (enemy projectiles). Porting it as "skip drawing" is a real bug (invisible enemies would still attack).

---

## 6. Recommended Dart shape

```
lib/engine/rng.dart          NEW  JavaRandom, Rng (t.d / t.a)
lib/formats/db.dart          NEW  DbTable.parse(bytes) → rows by key
lib/formats/sprite.dart      EDIT keep group-2 collision rects (see §3.7)
lib/game/sprite_renderer.dart EDIT AnimPlayer.rect0 / rect(n) (ac.a() / ac.a(int)) + ac.a(ac)
lib/game/enemy_db.dart       NEW  EnemyType (32-col row → typed fields)
lib/game/enemy.dart          NEW  Enemy extends Actor  (aj + x's combat half)
lib/game/combat.dart         NEW  CombatSystem (f.B + f.a(x,aj) + melee AI/chase/leash)
lib/game/enemy_handlers.dart NEW  registerEnemyHandlers(engine, world)
lib/game/world.dart          EDIT enemies, slots, gates, wait slot, stepFrame()
```

```dart
// enemy.dart — the state field is x.k:B; HP is aj.k:S. Never one field.
class Enemy extends Actor {
  final EnemyType type;
  int handle;                      // aj.Q  — addEnemy arg2
  int typeId;                      // x.s   — addEnemy arg1 == enemy.db key
  int k = 0;                       // x.k:B STATE  (0,1,2,4,5,6)
  int hp = 0, maxHp = 0;           // aj.k:S / aj.i:S
  int hpFloor = 0;                 // aj.m:S — 0 unless getEnemyHp
  int atk = 0, def = 0, hit = 0, dodge = 0, crit = 0;   // x.v:S aj.z:S x.w:S aj.A:S x.x:S
  int aiClass = 1, subtype = 1;    // aj.d:B (col20), aj.i:B (col24 % 10)
  int viewW = 80, viewH = 80;      // aj.d:S / aj.e:S  = col31 * 16
  int boxW = 20, boxH = 10;        // x.q:S / x.r:S    (from the d:B switch)
  int rangeX = 50, rangeY = 30;    // aj.f:S / aj.g:S  (from the d:B switch)
  int cooldown = 0;                // aj.f:B  — NOT rangeX
  int wander = 0;                  // aj.g:B  — NOT rangeY
  int chaseT = 0;                  // aj.c:S
  int iFrames = 0;                 // aj.a:I
  bool hittable = true;            // aj.c:Z
  bool knockdown = false;          // aj.a:Z — suppresses DAMAGE only
  bool hardInv = false;            // aj.b:Z — map_setPlayerInv / setEnemyInv
  int phase = 0;                   // aj.b:B — 0 alive, 1 dying/payout, 2 corpse
  int deathT = 0;                  // aj.a:S
  int homeX = 0, homeY = 0;        // aj.R / aj.S — NEVER rewritten by setEnemySite
  List<int> knockback = List.filled(6, 0);   // aj.c:[S
  int tx = 0, ty = 0; bool moveArmed = false; // al.t/u/q

  static const List<int> _standByDir = [2, 0, 1, 3];   // reuse Actor's table
  int get animAttack => 8  + _standByDir[dir];
  int get animHurt   => 12 + _standByDir[dir];
  int get animDie    => 16 + _standByDir[dir];

  /// aj.a(px,py,hw,hh) — INVERTED: true when OUTSIDE.
  bool outside(int px, int py, int hw, int hh) =>
      (px - x).abs() > hw || (py - (y - boxH ~/ 2)).abs() > hh;

  void setState(int s) => k = s;                 // al.l(int)

  /// al.a(boolean) — CONDITIONAL: only resets from state 1 unless forced.
  void toIdle({bool force = false}) {
    if (k != 1 && !force) return;
    setState(0);
    anim.setAnim(_standByDir[dir]);
  }
  void stepState();                              // aj.e() → super.e() then switch(k) 2..7
}
```

```dart
// world.dart additions
final List<Enemy> enemies = [];                  // f.b (Vector)
Enemy? enemyByHandle(int q)  { for (var i = enemies.length-1; i >= 0; i--) if (enemies[i].handle == q) return enemies[i]; return null; }
Enemy? enemyByType(int s)    { for (var i = enemies.length-1; i >= 0; i--) if (enemies[i].typeId == s) return enemies[i]; return null; }

bool enemiesVisible = true;        // f.j:Z — hide/showEnemy. Gates AI *and* draw.
bool enemyAiRun = true;            // f.r:Z — isEnemyRun
bool canAttack = true;             // f.b:Z — setCanAttack
final List<List<int>> slots = List.generate(4, (_) => [0, 0]);   // f.a[4][2]

ScriptContext? waitCtx;            // f.h — the SINGLE wait slot
int waitTarget = -1;               // f.t — sentinel -1 = disarmed
late final Rng rng = Rng(kTraceSeed);

/// f.d()'s order. The VM ticks BEFORE this (unchanged).
void stepFrame() {
  tickTeach(keys);
  camera.step()  …                       // f.e()  — existing
  _rebuildSlots();                       // f.d()  — surround slots, EVERY frame
  fx.tickTremor(camera);                 // f.y()  — existing
  for (final e in enemies) e.stepState();// a[n].e()
  _pollWaits();                          // f.x()
  combat.scan();                         // f.B()  — AI + hit resolution
  npcs.removeWhere((n) => n.reapable);   // f.z()  — existing
  enemies.removeWhere((e) => e.reaped);
  … blackscreen / flash / keys.endFrame()
}

void _pollWaits() {                      // f.x(), getEnemyNum branch only
  if (waitTarget != -1 && enemies.length <= waitTarget) {
    waitCtx!.reg(2).setInt(1);           // h.b(true) — RC = 1, ALWAYS, BEFORE resume
    waitCtx!.resume();                   // h.a(true)
    waitCtx = null; waitTarget = -1;
  }
}
```

```dart
// enemy_handlers.dart — remove these from cutscene.dart's _stubbed list
void registerEnemyHandlers(ScriptEngine e, GameWorld w) {
  e.on('map_addEnemy', (c, a) {
    if (w.isBackTown) return;                              // f.java:2042 — silent no-op
    w.enemies.add(Enemy.spawn(w.enemyDb.type(a[0].i),      // arg1 = TYPE = db key
        handle: a[1].i, tileX: a[2].i, tileY: a[3].i,
        dir: a[4].i, emerge: a[5].i == 1));
  });
  e.on('map_removeEnemy',  (c, a) => w.enemies.remove(w.enemyByType(a[0].i)));  // TYPE, one only
  e.on('map_showEnemy',    (c, a) => w.enemiesVisible = true);   // 0 args
  e.on('map_hideEnemy',    (c, a) => w.enemiesVisible = false);  // 0 args
  e.on('map_isEnemyRun',   (c, a) => w.enemyAiRun = a[0].i != 0);// SETTER
  e.on('map_setEnemyDir',  (c, a) { final x = w.enemyByHandle(a[0].i); if (x==null) return; x.dir = a[1].i; x.toIdle(force: true); });
  e.on('map_setPlayerInv', (c, a) => w.player.hardInv = a[0].i != 0);
  e.on('map_getNowEnemyNum', (c, a) => c.reg(2).setInt(w.enemies.length));      // 0 args, returns RC
  e.on('map_getEnemyNum', (c, a) {                                             // BLOCKS
    w.waitTarget = a[0].i < 0 ? 0 : a[0].i;
    w.waitCtx = c; c.suspend();
  });
  e.on('map_setEnemySite', (c, a) { … });   // Q-keyed, BUT see the fall-through below
}
```

**`map_setEnemySite` — port the bug** [S]: the loop assigns `aj14` *before* testing `Q`, so the `if (aj14 == null)` guard fires **only when the vector is empty**. A non-matching id silently moves `enemies[0]`. This is live: `map_md-dmd_md-dmd.s.txt:193` passes the **type** (42) into the Q-keyed lookup, and it "works" only because element 0 happens to be the intended boss. A null-guard "fix" breaks that map. (Not on the M5 path — wcww never calls it — but write it correctly when you do.)

**VM note (good news):** the disassembler's `.txt` arg lists over-report (they scan back over pushes, including ones already consumed). `map_addEnemy(RC, 85, 3, 6, 3, 1, 1)` at `wcww.s:1271` renders 7 args; the real pushes are 6. **Dart's `ScriptEngine.dispatch` is a real stack machine and is already correct** — the `RA = pop()` at instr 1263 drains RC, and the `ys-by` arithmetic chains are stack-balanced. Never read args positionally from the `.txt`.

---

## 7. Do NOT invent / open questions

**Do NOT invent:**
- **Do not "fix" the vertical band bug** (§3.4). It is `playerCentreY - (p + r/2)`, biased by `+r`.
- **Do not make `map_getEnemyNum` a getter.** It blocks; RC is always 1; the `RA==0` branch is dead.
- **Do not add a win condition to First Blood.** `message.s` has none. The objective is the mission label + walking north.
- **Do not use `nextInt(n)`.** Modulo bias + the `MIN_VALUE` negative are load-bearing for parity.
- **Do not eagerly evaluate the second dodge roll.** Short-circuit or desync.
- **Do not port `j.a` (the dead Random)**, and do not share the gameplay stream with weather.
- **Do not trust any CFR `(byte)` cast** on `v/w/x/z/A/i/k/h/m/f/g/d/a`. `aj` has 13 fields named `a`, 3 named `k`, 3 named `i`, 3+ named `f`/`g`. Resolve every one via `javap` descriptors.
- **Do not hand-roll enemy hitboxes.** They are group-2 rects in `effect.sprite`/`dj.sprite`.
- **Do not assume `map_hideEnemy` is visual.**
- **Do not port `aj.d:B` as a per-enemy random.** Col20 is an int column → `t.a(str,',')` yields length 1 → `t.d(1)` == 0 always. The roll is degenerate *here*, but real (and paired) for the drop columns.

**Open questions (oracle required):**

- **O1 — the player is unarmed at First Blood, and the numbers are brutal.** [S on the numbers, U on the conclusion] Player base atk = **5** (`actor.db` col3), def = **0** (`aj.a()` explicitly sets `z:S = 0`; actor.db has no defence column). Type-1 goblin: **80 HP, atk 11, def 4**. So player damage = `max(1, 5-4)` = **1/hit vs 80 HP**, while the goblin deals **11 vs the player's 45 HP** (5 hits to die). That cannot be intended. **I found the missing piece:** `npc_npc_sgz.s.txt:472/477` — the Sergeant Major does `map_wearEquip(0, 1, 0, 1)` + `map_wearEquip(1, 26, 0, 1)` at mission-9 label **9** ("请装备上新手剑、皮甲" — equip the novice sword and leather armour), which is **before** label 12 (First Blood). `weapon.db` row 1 = flat attack **5** → player atk becomes **10** → 6 dmg/hit ≈ 14 hits. **Decision for M5:** either (a) implement a minimal equip-stat layer (`r.a(aj,slot,item)`: `v += item.a[0]; z += item.i; x += item.g; A += item.h`) plus a `weapon.db`/armour loader, or (b) hardcode the wc1 starting loadout as a temporary constant and gate it behind a TODO. **Verify against the oracle before balancing anything.**
- **O2 — `map_wearEquip` consumes RNG.** [S] `r.a(int,int,int)` case 0 rolls the weapon's attack from a CSV range: `t.a(nArray[0], nArray[1])`, plus `t.d(len)` on cols 24 and 25. Weapon 1's col8 is the single token `"5"` → the `length == 1` branch → **no roll**. Weapon **62** (the sword trial) is `"9,12/7,10/5,9/2,4"` → **rolled**. So the sword trial's `map_wearEquip(0, 62, 0, 5)` at `wcww.s:1230` is an RNG consumer sitting *before* `getNowEnemyNum`. Also `n5 = |n4 - 3| = 3` selects tier `"2,4"` → `t.a(2,4)` = 2..4, which looks *weaker* than the novice sword's flat 5 — likely I have the tier index or `r.a(r,5)` proficiency call wrong. **Unresolved; do not port the trial's damage numbers until this is settled.**
- **O3 — one-frame hitbox staleness** (§3.7). Recommendation: world coords, record the deviation.
- **O4 — enemy movement without terrain collision.** `f.a(x,int,int,boolean)` (the stepped, collision-resolving mover, `f.java:884-940+`) is unported. M5 uses a naive per-axis step. Verify the goblins don't clip anything in wcww.
- **O5 — combo timing.** `aj.j()` needs `g:B >= c.g() - 2`, and `g:B` is refreshed by `f.g()` every held frame. Whether `f.g()` (input) runs before or after `aj.e()` (actor tick) within one 80 ms frame decides whether holding FIRE reliably chains. `af.java`'s loop order was not traced. **Test on the oracle: hold vs tap FIRE, count swings.**
- **O6 — `t.d(0)` reachability.** Only via `f.java:3829` (`t.d(aj2.v / 2)` when attack ∈ {-1,0,1}) — skill case 5, not M5. Guard it when you get there.
- **O7 — `f.k` is a global wander duration** shared by all enemies (`putstatic Field k:B`). Almost certainly an original bug. Port literally; flag if it looks wrong with 2 goblins.
- **O8 — actor1 anim 36 and sword anim 37** are unaccounted for (37 and 38 anims respectively vs the 0-35 table). Harmless; don't guess.

---

## 8. Ordering of work

| # | step | gate |
|---|---|---|
| 1 | `engine/rng.dart` + `test/rng_test.dart` | Diff 10 000 draws against a 5-line Java `new Random(12345)` harness. **Nothing else starts until this is bit-exact on both VM *and* web.** |
| 2 | `formats/db.dart` + `test/db_test.dart` | Parse `enemy.db` (88×32) and `actor.db` (1×13); assert row 1 = `{HP 80, atk 11, def 4, /dj.sprite, AI 1, type 1}`, consume exactly 16 890 bytes. |
| 3 | `formats/sprite.dart` keep group-2 rects + `AnimPlayer.rect0/rect(n)` + `ac.a(ac)` | Golden: `effect.sprite` anim 0 (idle) rect0 is empty; some attack-anim frame is non-empty. **If idle isn't empty, the whole hit model is wrong — stop and re-read `ac.java`.** |
| 4 | Assets: copy `dj`, `sis`, `cxdh`, `effect`, `skill12`, `gdg`, `look` (+`sword.sprite`) → `assets/`, pubspec | `flutter test` loads all 8. |
| 5 | `enemy_db.dart` + `enemy.dart` (states 0,1,5,6; anims; no AI) | `map_addEnemy(1,1,24,15,3,0)` spawns a `dj` at pixel (392, 256) facing R, state 0. `?scene=map` renders it. |
| 6 | `enemy_handlers.dart` (non-blocking set) + delete from `_stubbed` | `wcww.s` label-1 branch runs end-to-end: 2 goblins, `showEnemy`, `isEnemyRun(0)`, `setControl(1)`. `message.s` runs: `setEnemyDir(1,0)/(2,0)`, `setEnemyLook`, `isEnemyRun(1)`. |
| 7 | `combat.dart` part 1 — `f.a(x, aj)` damage only, driven by a unit test | `test/combat_trace_test.dart` vs `CombatOracle.java`, same seed. Assert `Rng.draws` per hit = §4.3's table. |
| 8 | `combat.dart` part 2 — `f.B()` scan + surround slots + skip list | The player's swing damages a goblin; i-frames gate to one hit/4 frames; spark anim 5 plays. |
| 9 | `combat.dart` part 3 — melee AI + chase + leash; states 2/4 | Goblins aggro at 80 px, close, attack on a 30-frame cooldown, flinch, leash home outside the 64×64 box. |
| 10 | State 5 + `phase` (b:B) 0/1/2 + reap | Goblins die and are removed. **First Blood is playable.** |
| 11 | `_pollWaits()` + `map_getEnemyNum` blocking + `map_setPlayerInv` | `test/wait_test.dart`: script suspends, resumes with RC==1 after ≥1 frame. |
| 12 | Sword trial: type 85 (i=4 → the extra `t.d(10)` draws), flag=1 emerge (state 6 + `cxdh`) | wcww label-2 branch runs; the reward `main_say` **fires** (proves RC=1). |
| 13 | **O1/O2** — equip stat layer *or* the hardcoded loadout | Oracle diff: time-to-kill one goblin, and the trial's damage numbers. |

Steps 1-3 are hard blockers. Step 7 before step 8 — get the formula and the draw order right in isolation before wiring the scan, or you will be debugging two systems at once.
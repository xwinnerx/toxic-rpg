import '../script/vm.dart';
import 'enemy.dart';
import 'world.dart';

/// Enemy spawn/control commands (M5), ported from `f.java`.
///
/// Arg lists are in SCRIPT PUSH order and each is confirmed against a real call
/// in `reverse/scripts/`. Note `f.java`'s addEnemy pops in reverse and then
/// re-reverses at the call site (`this.a(n91, n90, …)`), so its impl reads
/// left-to-right — do NOT double-reverse.
void registerEnemyHandlers(ScriptEngine e, GameWorld w) {
  // map_addEnemy(typeId, handle, tileX, tileY, dir, spawnFx)
  // `1089: api map_addEnemy(1, 1, 24, 15, 3, 0)` — the First Blood goblin.
  // f.java:2604-2617: type → enemy.db row; Q = handle; R/S = the spawn anchor
  // (== spriteAnchorX/Y); live pos = home; j = dir; spawnFx → state 6 (emerge,
  // with the cxdh sprite) else a(true) → state 0 (idle).
  e.on('map_addEnemy', (c, a) {
    if (w.isBackTown) return; // f.java's first statement: `if (n) return;`
    final db = w.enemyDb;
    if (db == null) return; // enemy.db not loaded yet — spawn is a no-op
    final t = db.type(a[0].i);
    if (t == null) return;
    final en = Enemy(t, a[1].i, a[2].i, a[3].i, dir: a[4].i)
      ..state = a[5].i != 0 ? EnemyState.emerge : EnemyState.idle;
    w.enemies.add(en);
  });

  // map_removeEnemy(typeId) — keyed by TYPE, not handle (`f.d(f.a(e(), b))`),
  // and the lookup scans BACKWARDS, so it drops the most recent of that type.
  e.on('map_removeEnemy', (c, a) {
    final i = w.lastEnemyIndexByType(a[0].i);
    if (i >= 0) w.enemies.removeAt(i);
  });

  // map_showEnemy() / map_hideEnemy() — ZERO args, and GLOBAL: they flip one
  // flag for every enemy at once (`j = true/false; m = true`), not one actor.
  e.on('map_showEnemy', (c, a) => w.enemiesVisible = true);
  e.on('map_hideEnemy', (c, a) => w.enemiesVisible = false);

  // map_isEnemyRun(bool) — the global AI gate (`r = i2.a()`). The prologue
  // spawns the goblins FROZEN with isEnemyRun(0); message.s turns it on, and
  // that is the instruction that actually starts the fight.
  e.on('map_isEnemyRun', (c, a) => w.enemiesRun = a[0].i != 0);

  // map_setEnemyDir(handle, dir) — pop1 = dir means dir was pushed LAST, so
  // the script signature is (handle, dir): message.s calls setEnemyDir(1,0) /
  // (2,0) = "turn goblins 1 and 2 to face up". Then `aj.j = dir; aj.a(true)`.
  e.on('map_setEnemyDir', (c, a) {
    final en = w.enemyByHandle(a[0].i);
    if (en == null) return;
    en.dir = a[1].i;
  });

  // map_setIsBackTown(bool) — gates addEnemy entirely (f.java's `n`).
  e.on('map_setIsBackTown', (c, a) => w.isBackTown = a[0].i != 0);

  // map_getNowEnemyNum() — the real GETTER (i2.g(b.size())): RC = live count.
  e.on('map_getNowEnemyNum', (c, a) => c.reg(2).setInt(w.enemies.length));

  // map_getEnemyNum(n) — NOT a getter: it BLOCKS until enemies.length <= n and
  // resumes RC = 1. `1290: api map_getEnemyNum(loc[5])` gates the sword's
  // reward line; a stub that returned RC=0 without blocking would skip it.
  e.on('map_getEnemyNum', (c, a) => w.armEnemyNumWait(a[0].i, c));
}

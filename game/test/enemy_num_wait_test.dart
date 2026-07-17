import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/game/camera_fx.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/enemy_handlers.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/value.dart';
import 'package:toxic_rpg/script/vm.dart';

// M5 step 11: map_getEnemyNum BLOCKS until enemies.length <= n, then resumes
// RC = 1 — it is not a getter. A stub that returned RC=0 without blocking would
// silently skip the sword trial's reward line (wcww.s:1290).
const _root = '..';

EnemyDb _db() => EnemyDb(DbTable.parse(
    File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db').readAsBytesSync()));

({GameWorld w, ScriptEngine e, ScriptContext ctx}) _harness() {
  final w = GameWorld()..enemyDb = _db();
  final e = ScriptEngine();
  registerGameHandlers(e, w);
  registerCameraHandlers(e, w);
  registerEnemyHandlers(e, w);
  registerCutsceneHandlers(e, w);
  final mod = SModule.parse(
      '/map/wcww/wcww.s',
      File('$_root/reverse/converted/scripts/map/wcww/wcww.s').readAsBytesSync());
  e.addModule(mod);
  final ctx = ScriptContext(e, mod, mod.functions.first);
  return (w: w, e: e, ctx: ctx);
}

void _call(ScriptEngine e, ScriptContext ctx, String cmd, List<int> args) {
  ctx.stack
    ..clear()
    ..addAll(args.map(Value.ofInt));
  e.dispatch(ctx, cmd);
}

void main() {
  test('getNowEnemyNum is a getter: RC = the live enemy count', () {
    final h = _harness();
    final type = h.w.enemyDb!.type(1)!;
    h.w.enemies
      ..add(Enemy(type, 1, 5, 5))
      ..add(Enemy(type, 2, 6, 5));
    _call(h.e, h.ctx, 'map_getNowEnemyNum', []);
    expect(h.ctx.reg(2).i, 2);
    h.w.enemies.removeLast();
    _call(h.e, h.ctx, 'map_getNowEnemyNum', []);
    expect(h.ctx.reg(2).i, 1);
  });

  test('getEnemyNum blocks, then resumes RC=1 when few enough remain', () {
    final h = _harness();
    final type = h.w.enemyDb!.type(1)!;
    h.w.enemies.add(Enemy(type, 1, 5, 5));
    h.ctx.reg(2).setInt(99); // dirty RC to prove it is set to 1 on resume

    // getEnemyNum(0): wait until 0 enemies remain.
    _call(h.e, h.ctx, 'map_getEnemyNum', [0]);
    expect(h.w.waitingOnEnemyNum, isTrue, reason: 'it armed a wait');
    expect(h.ctx.state, RunState.sleeping, reason: 'the context is sleeping (event-suspended)');

    // Still 1 enemy → polling does not resume.
    h.w.pollEnemyNumWait();
    expect(h.ctx.state, RunState.sleeping);
    expect(h.w.waitingOnEnemyNum, isTrue);

    // Enemy dies → next poll resumes with RC = 1.
    h.w.enemies.clear();
    h.w.pollEnemyNumWait();
    expect(h.w.waitingOnEnemyNum, isFalse, reason: 'the wait cleared');
    expect(h.ctx.reg(2).i, 1, reason: 'RC = 1 on resume (never 0)');
    expect(h.ctx.state, isNot(RunState.sleeping), reason: 'resumed');
  });

  test('a negative target is clamped to 0 (the -1 sentinel is unreachable)', () {
    final h = _harness();
    _call(h.e, h.ctx, 'map_getEnemyNum', [-5]);
    expect(h.w.waitingOnEnemyNum, isTrue);
    // With 0 enemies and target clamped to 0, the very next poll satisfies it.
    h.w.pollEnemyNumWait();
    expect(h.w.waitingOnEnemyNum, isFalse);
    expect(h.ctx.reg(2).i, 1);
  });

  test('getEnemyNum takes at least one frame even when already satisfied', () {
    final h = _harness(); // 0 enemies already
    _call(h.e, h.ctx, 'map_getEnemyNum', [0]);
    // Armed and suspended — NOT resumed at dispatch time.
    expect(h.ctx.state, RunState.sleeping,
        reason: 'the check only runs in the per-frame poll, so ≥1 frame');
    h.w.pollEnemyNumWait();
    expect(h.ctx.state, isNot(RunState.sleeping));
  });
}

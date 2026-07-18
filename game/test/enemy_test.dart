import 'dart:io';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/game/camera_fx.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/enemy.dart';
import 'package:toxic_rpg/game/enemy_handlers.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/value.dart';
import 'package:toxic_rpg/script/vm.dart';

// M5 steps 5-6: map_addEnemy spawns a DB-resolved enemy at the engine anchor,
// and the enemy-control commands are live. Handlers pop their args from the
// context stack (push order), so tests push Values and dispatch — the same path
// the interpreter takes.
const _root = '..';

EnemyDb _db() => EnemyDb(DbTable.parse(
    File('$_root/heroes-of-warcraft-dota/gamedb/enemy.db').readAsBytesSync()));

SModule _wcww() => SModule.parse(
    '/map/wcww/wcww.s',
    File('$_root/reverse/converted/scripts/map/wcww/wcww.s').readAsBytesSync());

/// A test harness that can drive a registered handler directly.
class _H {
  final GameWorld w = GameWorld();
  late final ScriptEngine e;
  late final SModule mod;
  late final ScriptContext ctx;

  _H() {
    w.enemyDb = _db();
    e = ScriptEngine();
    registerGameHandlers(e, w);
    registerCameraHandlers(e, w);
    registerEnemyHandlers(e, w);
    registerCutsceneHandlers(e, w);
    mod = _wcww();
    e.addModule(mod);
    ctx = ScriptContext(e, mod, mod.functions.first);
  }

  /// Push [args] (in script order) and dispatch [cmd], as the VM would.
  void call(String cmd, List<int> args) {
    ctx.stack
      ..clear()
      ..addAll(args.map(Value.ofInt));
    e.dispatch(ctx, cmd);
  }

  void addEnemy(int type, int handle, int tx, int ty, int dir, int fx) =>
      call('map_addEnemy', [type, handle, tx, ty, dir, fx]);
}

void main() {
  test('EnemyType resolves the First Blood goblin from enemy.db', () {
    final t = _db().type(1);
    expect(t, isNotNull);
    expect([t!.hp, t.attack, t.defence], [80, 11, 4]);
    expect(t.spritePath, contains('dj'));
    expect(t.aiClass, 1, reason: 'melee');
  });

  test('addEnemy places the goblin at the engine anchor, idle', () {
    final h = _H()..addEnemy(1, 1, 24, 15, 3, 0);
    expect(h.w.enemies, hasLength(1));
    final en = h.w.enemies.first;
    expect([en.type.id, en.handle, en.dir], [1, 1, 3]);
    expect([en.x, en.y], [spriteAnchorX(24), spriteAnchorY(15)],
        reason: 'R = tileX*16+8, S = (tileY+1)*16');
    expect(en.homeX, spriteAnchorX(24));
    expect(en.state, EnemyState.idle);
    expect([en.hp, en.maxHp], [80, 80]);
  });

  test('spawnFx != 0 makes the enemy emerge (state 6)', () {
    final h = _H()..addEnemy(85, 3, 6, 3, 1, 1);
    expect(h.w.enemies.single.state, EnemyState.emerge);
  });

  test('the two ID namespaces do not cross (type vs handle)', () {
    final h = _H()
      ..addEnemy(1, 1, 24, 15, 3, 0)
      ..addEnemy(1, 2, 27, 15, 2, 0);
    // handle addresses the exact one
    expect(h.w.enemyByHandle(2)!.dir, 2);
    expect(h.w.enemyByHandle(1)!.dir, 3);
    // type addresses the MOST RECENT (backwards scan)
    expect(h.w.enemyByType(1)!.handle, 2);
    // removeEnemy(type) drops the most recent of that type
    h.call('map_removeEnemy', [1]);
    expect(h.w.enemies.single.handle, 1);
  });

  test('show/hide and isEnemyRun are GLOBAL flags (zero-arg / bool)', () {
    final h = _H()..call('map_hideEnemy', []);
    expect(h.w.enemiesVisible, isFalse);
    h.call('map_showEnemy', []);
    expect(h.w.enemiesVisible, isTrue);
    h.call('map_isEnemyRun', [0]);
    expect(h.w.enemiesRun, isFalse);
  });

  test('isBackTown gates addEnemy entirely', () {
    final h = _H();
    h.w.isBackTown = true;
    h.addEnemy(1, 1, 24, 15, 3, 0);
    expect(h.w.enemies, isEmpty, reason: 'f.java returns before spawning');
  });

  test('the real wcww.s sword-trial branch spawns 3 type-85 foes', () {
    final w = GameWorld()..enemyDb = _db();
    final e = ScriptEngine();
    registerGameHandlers(e, w);
    registerCameraHandlers(e, w);
    registerEnemyHandlers(e, w);
    registerCutsceneHandlers(e, w);
    final wcww = _wcww();
    e.addModule(wcww);
    w.flags.setLabel(0, 2); // force the sword-trial branch (event label 0 == 2)
    e.spawn(wcww, 'main');

    var now = 0;
    for (var i = 0; i < 8000 && w.enemies.length < 3; i++) {
      if (!e.idle) e.tick(now);
      if (w.dialogue != null) {
        w.dialogue!.options != null ? w.chooseSelect(0) : w.advanceDialogue();
      }
      while (w.teaching) {
        w.keys.mask = w.teachKeys!.last;
        w.stepFrame();
        w.keys.reset();
      }
      w.stepRoutes();
      w.stepFrame();
      w.tickCutscene(0.08); // cues need elapsed time to skip/auto-advance
      now += 80;
    }
    expect(w.enemies.length, greaterThanOrEqualTo(3),
        reason: 'the trial spawns three type-85 enemies');
    expect(w.enemies.every((en) => en.type.id == 85), isTrue);
    for (final en in w.enemies) {
      expect(en.spritePath, endsWith('.sprite'));
      expect(en.x % 16, 8);
    }
  });
}

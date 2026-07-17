import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/menu/menu_model.dart';
import 'package:toxic_rpg/script/vm.dart';
import 'package:toxic_rpg/state/game_state.dart';
import 'package:toxic_rpg/state/save_manager.dart';
import 'package:toxic_rpg/state/save_store.dart';

void main() {
  group('GameState codec', () {
    test('round-trips every field including the Label array', () {
      final gs = GameState.newGame()
        ..level = 7
        ..exp = 1234
        ..money = 5000
        ..playerDir = 2;
      gs.label[0] = 1;
      gs.label[199] = -5;

      final back = GameState.fromBytes(gs.toBytes());
      expect(back.mapName, 'wcww');
      expect(back.playerX, 4);
      expect(back.playerY, 27);
      expect(back.playerDir, 2);
      expect(back.level, 7);
      expect(back.exp, 1234);
      expect(back.money, 5000);
      expect(back.label[0], 1);
      expect(back.label[199], -5);
    });

    test('new game defaults to the prologue map wcww at tile (4,27)', () {
      final gs = GameState.newGame();
      expect([gs.mapName, gs.playerX, gs.playerY, gs.level], ['wcww', 4, 27, 1]);
      expect(gs.slotLabel, 'Ур. 1 · wcww');
    });
  });

  group('SaveManager (3-tier)', () {
    test('save → load round-trips a slot', () {
      final sm = SaveManager(InMemorySaveStore());
      expect(sm.hasSlot(1), isFalse);

      final gs = GameState.newGame()
        ..level = 4
        ..money = 800;
      sm.save(1, gs);

      expect(sm.hasSlot(1), isTrue);
      expect(sm.slotLabel(1), 'Ур. 4 · wcww');
      final loaded = sm.load(1)!;
      expect(loaded.level, 4);
      expect(loaded.money, 800);
    });

    test('meta tier survives a fresh boot (menu lists the slot before opening it)',
        () {
      final store = InMemorySaveStore();
      final first = SaveManager(store)..saveLabel[5] = 9;
      first.save(0, GameState.newGame()..level = 3);

      // Simulate a fresh launch: a new manager reading the same store at boot.
      final booted = SaveManager(store);
      expect(booted.slotLabel(0), 'Ур. 3 · wcww',
          reason: 'slot label restored from rmsN at boot');
      expect(booted.saveLabel[5], 9, reason: 'persistent milestone restored');
      expect(booted.hasSlot(0), isTrue);
      expect(booted.hasSlot(1), isFalse);
    });

    test('deleteSlot clears the slot and its meta label', () {
      final sm = SaveManager(InMemorySaveStore());
      sm.save(2, GameState.newGame());
      sm.deleteSlot(2);
      expect(sm.hasSlot(2), isFalse);
      expect(sm.slotLabel(2), isNull);
    });

    test('in-RAM event tier round-trips a map-transition snapshot', () {
      final sm = SaveManager(InMemorySaveStore());
      expect(sm.restoreEvent(), isNull);
      sm.snapshotEvent(GameState.newGame()..playerX = 9);
      expect(sm.restoreEvent()!.playerX, 9);
    });
  });

  group('menu slot routing', () {
    MenuModel menu(SaveStore store) =>
        MenuModel(ScriptEngine())..saves = SaveManager(store);

    test('empty slot → New Game; filled slot → Continue', () {
      final store = InMemorySaveStore();

      // Empty slot 0 → new game.
      final m = menu(store)
        ..state = 3
        ..slotSelection = 0;
      expect(m.slotText(0), 'Новая игра');
      m.input(MenuKey.ok);
      expect(m.newGameSlot, 0);
      expect(m.loadSlot, isNull);
      expect(m.startGame, isTrue);

      // Persist a game into slot 0.
      m.saves!.save(0, GameState.newGame());

      // Fresh menu on the same store: slot now listed → Continue routing.
      final m2 = menu(store)
        ..state = 3
        ..slotSelection = 0;
      expect(m2.slotText(0), startsWith('Ур.'));
      m2.input(MenuKey.ok);
      expect(m2.loadSlot, 0);
      expect(m2.newGameSlot, isNull);
    });
  });
}

import 'dart:io';
import 'dart:typed_data';

import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/menu/menu_model.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/vm.dart';

// Authoritative (.rc-unpacked) scripts; module path must match the string
// begin.s pushes ("/gamess/mainmenu.s").
SModule _load(String modulePath, String file) {
  final bytes = Uint8List.fromList(
      File('../reverse/converted/scripts/$file').readAsBytesSync());
  return SModule.parse(modulePath, bytes);
}

MenuModel _bootMenu() {
  final begin = _load('/gamess/begin.s', 'gamess/begin.s');
  final menu = _load('/gamess/mainmenu.s', 'gamess/mainmenu.s');
  final engine = ScriptEngine()..addModule(menu);
  final model = MenuModel(engine)..registerHandlers();
  model.boot(begin);
  return model;
}

/// Boot and dismiss the title so we're on the main list (state 2).
MenuModel _atList() {
  final m = _bootMenu();
  m.input(MenuKey.up); // any key dismisses the title
  return m;
}

void main() {
  group('M1 menu (driven by mainmenu.s)', () {
    test('boot runs begin.s → mainmenu init → title with 5 items', () {
      final m = _bootMenu();
      expect(m.state, 1, reason: 'starts on the title splash');
      expect(m.menuNum, 5);
    });

    test('any key on the title advances to the main list', () {
      final m = _bootMenu();
      m.input(MenuKey.ok);
      expect(m.state, 2);
    });

    test('list selection wraps with up/down', () {
      final m = _atList();
      expect(m.selection, 0);
      m.input(MenuKey.up);
      expect(m.selection, 4);
      m.input(MenuKey.down);
      expect(m.selection, 0);
      m.input(MenuKey.down);
      expect(m.selection, 1);
    });

    test('item 0 "Start Game" → save slots (state 3)', () {
      final m = _atList()..selection = 0;
      m.input(MenuKey.ok);
      expect(m.state, 3);
    });

    test('item 2 "About" → text page with the game info', () {
      final m = _atList()..selection = 2;
      m.input(MenuKey.ok);
      expect(m.state, 4);
      expect(m.text, contains('真魔兽无双DOTA英雄'));
    });

    test('item 3 "More games" → the promo URL (not auto-opened)', () {
      final m = _atList()..selection = 3;
      m.input(MenuKey.ok);
      expect(m.pendingUrl, 'http://155.cn/com.php?id=9');
      expect(m.state, 2, reason: 'stays on the list');
    });

    test('item 4 "Exit" → confirm (state 5); soft-keys resolve it', () {
      final m = _atList()..selection = 4;
      m.input(MenuKey.ok);
      expect(m.state, 5);
      m.input(MenuKey.softLeft); // No
      expect(m.state, 2);

      final m2 = _atList()..selection = 4;
      m2.input(MenuKey.ok);
      m2.input(MenuKey.softRight); // Yes
      expect(m2.exitRequested, isTrue);
    });

    test('text page returns to the list on OK', () {
      final m = _atList()..selection = 2;
      m.input(MenuKey.ok); // → state 4
      m.input(MenuKey.ok); // dismiss
      expect(m.state, 2);
      expect(m.text, isNull);
    });

    test('empty save slot → new-game handoff', () {
      final m = _atList()..selection = 0;
      m.input(MenuKey.ok); // → slots (state 3)
      m.input(MenuKey.ok); // pick empty slot
      expect(m.startGame, isTrue);
    });
  });
}

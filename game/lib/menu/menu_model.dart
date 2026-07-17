import '../script/s_module.dart';
import '../script/vm.dart';
import '../state/save_manager.dart';

/// Abstract menu input (touch buttons or keys map onto these).
enum MenuKey { up, down, ok, softLeft, softRight }

/// The main-menu state, driven entirely by the original `mainmenu.s` bytecode
/// via the VM (mirrors `z.java`). The API commands mutate this model; the
/// screen renders from it and feeds [input] back.
///
/// States (from z.java): 1 title · 2 main list (5 items) · 3 save slots ·
/// 4 help/about text · 5 exit-confirm.
class MenuModel {
  final ScriptEngine engine;
  SModule? _menu;

  int state = 0;
  int menuNum = 0;
  int selection = 0; // highlighted list item; getSelect() returns this into RC
  String? text; // help / about page (state 4)
  String? pendingUrl; // setMore(url,0) — NOT auto-opened (external side-effect)
  bool touch = false; // isChuMo()

  int slotCount = 3;
  int slotSelection = 0;

  bool startGame = false; // clearMenu / temp_toScript → hand off to the game (M3)
  bool exitRequested = false;

  /// Save/load tier. When set, the slot screen shows real labels and routes
  /// empty→new game / filled→load.
  SaveManager? saves;
  int? newGameSlot; // set when an empty slot is chosen
  int? loadSlot; // set when a filled slot is chosen

  MenuModel(this.engine);

  /// Label to draw for slot [i]: a saved game's label, or "Новая игра" if empty.
  String slotText(int i) => saves?.slotLabel(i) ?? 'Новая игра';

  /// Wire the menu API commands to this model. Logo commands are stubbed for M1.
  void registerHandlers() {
    engine.on('main_toLogo', _noop);
    engine.on('main_setLogoBgColor', _noop);
    engine.on('main_addSpriteLogo', _noop); // no logo pause in M1
    engine.on('main_addMusicLogo', _noop);
    engine.on('main_loadMusic', _noop);
    engine.on('main_toMenu', (c, a) => _menu = engine.module(a[0].s));

    engine.on('setMenuNum', (c, a) => menuNum = a[0].i);
    engine.on('setState', (c, a) => state = a[0].i);
    engine.on('getState', (c, a) => c.reg(2).setInt(state));
    engine.on('getSelect', (c, a) => c.reg(2).setInt(selection));
    engine.on('setText', (c, a) {
      text = a[0].s;
      state = 4;
    });
    engine.on('setMore', (c, a) {
      if (a[1].i == 0) {
        pendingUrl = a[0].s;
      } else {
        state = 6;
      }
    });
    engine.on('isChuMo', (c, a) => c.reg(2).setInt(touch ? 1 : 0));
    engine.on('clearMenu', (c, a) => startGame = true);

    // New-game path (mainmenu.s `newGame`) — the M3 seam.
    engine.on('main_initGame', _noop);
    engine.on('temp_toScript', (c, a) => startGame = true);
  }

  void _noop(ScriptContext c, List args) {}

  /// Boot: run begin.s → (logo stubbed) → main_toMenu → mainmenu.s `init`.
  void boot(SModule beginModule) {
    engine.spawn(beginModule, 'main');
    engine.runToIdle();
    if (_menu != null) {
      engine.spawn(_menu!, 'init'); // setMenuNum(5), setState(1)
      engine.runToIdle();
    }
  }

  void input(MenuKey key) {
    switch (state) {
      case 1: // title splash → main list on any key
        state = 2;
        break;
      case 2: // main list
        if (key == MenuKey.up) {
          selection = (selection - 1 + menuNum) % menuNum;
        } else if (key == MenuKey.down) {
          selection = (selection + 1) % menuNum;
        } else if (key == MenuKey.ok) {
          _runMenuMain();
        }
        break;
      case 3: // save slots
        if (key == MenuKey.up) {
          slotSelection = (slotSelection - 1 + slotCount) % slotCount;
        } else if (key == MenuKey.down) {
          slotSelection = (slotSelection + 1) % slotCount;
        } else if (key == MenuKey.ok) {
          final slot = slotSelection;
          if (saves != null && saves!.hasSlot(slot)) {
            loadSlot = slot; // filled → Continue
          } else {
            newGameSlot = slot; // empty → New Game (saved into this slot)
          }
          startGame = true;
        } else if (key == MenuKey.softLeft || key == MenuKey.softRight) {
          state = 2;
        }
        break;
      case 4: // help/about page
        if (key != MenuKey.up && key != MenuKey.down) {
          text = null;
          state = 2;
        }
        break;
      case 5: // exit confirm
        if (key == MenuKey.softRight) {
          exitRequested = true; // Yes
        } else if (key == MenuKey.softLeft) {
          state = 2; // No
        }
        break;
    }
  }

  /// OK on the list runs `mainmenu.s main`, which reads getSelect and branches
  /// (into setState / setText / setMore) — real bytecode, not hand-coded.
  void _runMenuMain() {
    if (_menu == null) return;
    engine.spawn(_menu!, 'main');
    engine.runToIdle();
  }
}

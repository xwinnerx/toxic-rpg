/// The MIDP key layer, ported from `ap` + `af.keyPressed/keyReleased`
/// (foundation contract F0-S5: synthesize the original keypad constants so
/// ported `f.java` key logic works unchanged).
///
/// The engine keeps ONE int bitmask. Bit `i` is set while the key at index `i`
/// of the `/config.ini` table is held. The table is **data, not code**
/// (`af.a()`: `ap.a[i] = config.get("" + i)`), and ships as:
///
/// ```
/// 0=0   1=48('0') 2=49('1') 3=50('2') 4=51('3') 5=52('4') 6=53('5')
/// 7=54('6') 8=55('7') 9=56('8') 10=57('9') 11=42('*') 12=35('#')
/// 13=-1(UP) 14=-2(DOWN) 15=-3(LEFT) 16=-4(RIGHT) 17=-5(FIRE)
/// 18=-6(SOFT1) 19=-7(SOFT2)
/// ```
///
/// So a "direction" is TWO bits — the number key OR the D-pad key — which is
/// exactly how the engine's constants decode (e.g. UP = `8200` = bit13|bit3).
class Keys {
  /// Table indices (`/config.ini`).
  static const int up = 13, down = 14, left = 15, right = 16;
  static const int fire = 17, soft1 = 18, soft2 = 19;
  static const int star = 11, hash = 12;

  /// Index of a number key: `'0'` → 1 … `'9'` → 10.
  static int digit(int d) => d + 1;

  /// Combined masks exactly as `f.java`'s setTeachKey/`b.f()` use them.
  static const int mUp = 8200; // bit13 | bit3  ('2')
  static const int mDown = 16896; // bit14 | bit9  ('8')
  static const int mLeft = 32800; // bit15 | bit5  ('4')
  static const int mRight = 65664; // bit16 | bit7 ('6')
  static const int mFire = 131136; // bit17 | bit6 ('5')

  /// `map_setTeachKey`'s string → mask table, transcribed from f.java:1868-1905.
  static const Map<String, int> teachMask = {
    '2': mUp,
    '4': mLeft,
    '6': mRight,
    '8': mDown,
    '5': mFire,
    '*': 2048, // bit11
    '#': 4096, // bit12
    '7': 256, // bit8
    '9': 1024, // bit10
    '0': 2, // bit1
  };

  /// `ap.a` (the int). Bit 0 is the engine's **"nothing is down"** flag:
  /// `keyPressed` clears it, `keyReleased` sets it (`ap.a()` = `(a & 1) == 0`).
  int mask = 1;

  /// `ap.a(int)` — peek; does NOT consume.
  bool peek(int m) => (mask & m) != 0;

  /// `ap.b(int)` — test AND CLEAR. This is how the engine gets edge-triggered
  /// behaviour out of a level-triggered mask: a menu/dialogue read consumes the
  /// press so it fires once. The teach-key check deliberately uses [peek].
  bool consume(int m) {
    final hit = (mask & m) != 0;
    mask &= ~m;
    return hit;
  }

  /// `ap.b()` — some real key (not just the flag) is down.
  bool get anyDown => mask != 1 && mask != 0;

  void press(int index) {
    mask &= ~1; // af.keyPressed: ap.a &= 0xFFFFFFFE
    mask |= 1 << index;
  }

  void release(int index) {
    mask |= 1; // af.keyReleased: ap.a |= 1
    mask &= ~(1 << index);
  }

  /// Press and release in one frame — for synthesized (touch) input, which has
  /// no key-up. See PORTING_NOTES: the original's tutorial is keypad-only.
  void tap(int index) {
    press(index);
    _pendingRelease.add(index);
  }

  final List<int> _pendingRelease = [];

  /// Call at the END of each engine frame to release synthesized taps.
  void endFrame() {
    if (_pendingRelease.isEmpty) return;
    for (final i in _pendingRelease) {
      release(i);
    }
    _pendingRelease.clear();
  }

  void reset() {
    mask = 1;
    _pendingRelease.clear();
  }
}

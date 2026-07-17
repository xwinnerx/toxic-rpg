import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/input.dart';

// M4d / F0-S5: the MIDP key mask (ap) and map_setTeachKey's constants.
//
// The engine's masks are DERIVED: /config.ini maps table index -> MIDP keyCode,
// and a bit is set per index. A direction is therefore TWO bits — the number
// key OR the D-pad key. These tests pin that derivation, because the whole
// tutorial gate reads the mask directly.
void main() {
  test('the teach masks decode to (number key | D-pad key) per /config.ini', () {
    // config.ini: 3='2'(50) 5='4'(52) 6='5'(53) 7='6'(54) 9='8'(56)
    //             13=UP(-1) 14=DOWN(-2) 15=LEFT(-3) 16=RIGHT(-4) 17=FIRE(-5)
    expect(Keys.mUp, (1 << 13) | (1 << 3), reason: 'UP | "2" = 8200');
    expect(Keys.mDown, (1 << 14) | (1 << 9), reason: 'DOWN | "8" = 16896');
    expect(Keys.mLeft, (1 << 15) | (1 << 5), reason: 'LEFT | "4" = 32800');
    expect(Keys.mRight, (1 << 16) | (1 << 7), reason: 'RIGHT | "6" = 65664');
    expect(Keys.mFire, (1 << 17) | (1 << 6), reason: 'FIRE | "5" = 131136');
    // The raw values f.java's setTeachKey table uses.
    expect([Keys.mUp, Keys.mDown, Keys.mLeft, Keys.mRight, Keys.mFire],
        [8200, 16896, 32800, 65664, 131136]);
    // The single-bit keys.
    expect(Keys.teachMask['0'], 2); //  index 1  = '0'(48)
    expect(Keys.teachMask['7'], 256); // index 8  = '7'(55)
    expect(Keys.teachMask['9'], 1024); // index 10 = '9'(57)
    expect(Keys.teachMask['*'], 2048); // index 11 = '*'(42)
    expect(Keys.teachMask['#'], 4096); // index 12 = '#'(35)
  });

  test('a direction is reachable by EITHER its arrow or its number key', () {
    final k = Keys();
    k.press(Keys.up); // the D-pad
    expect(k.peek(Keys.mUp), isTrue);
    k.release(Keys.up);
    expect(k.peek(Keys.mUp), isFalse);

    k.press(Keys.digit(2)); // the '2' key — same taught mask
    expect(k.peek(Keys.mUp), isTrue);
  });

  test('peek does not consume; consume clears the bit (ap.a vs ap.b)', () {
    final k = Keys()..press(Keys.fire);
    expect(k.peek(Keys.mFire), isTrue);
    expect(k.peek(Keys.mFire), isTrue, reason: 'ap.a(int) is a pure read');

    expect(k.consume(Keys.mFire), isTrue);
    expect(k.peek(Keys.mFire), isFalse,
        reason: 'ap.b(int) tests AND clears — that is how menus fire once');
    expect(k.consume(Keys.mFire), isFalse);
  });

  test('bit 0 is the engine\'s "nothing is down" flag', () {
    final k = Keys();
    expect(k.mask, 1, reason: 'idle: only the flag');
    expect(k.anyDown, isFalse);
    k.press(Keys.left);
    expect(k.mask & 1, 0, reason: 'keyPressed clears bit 0');
    expect(k.anyDown, isTrue);
    k.release(Keys.left);
    expect(k.mask & 1, 1, reason: 'keyReleased sets bit 0');
    expect(k.anyDown, isFalse);
  });

  test('a synthesized tap lasts exactly one frame', () {
    final k = Keys()..tap(Keys.right);
    expect(k.peek(Keys.mRight), isTrue);
    k.endFrame();
    expect(k.peek(Keys.mRight), isFalse);
  });
}

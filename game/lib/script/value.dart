/// A script VM value — the tagged union `l` in the original bytecode.
/// The engine only ever stores ints or strings on the stack / in registers.
class Value {
  static const int tInt = 0;
  static const int tString = 2;

  int type;
  int i; // int payload (type 0)
  String s; // string payload (type 2)

  Value.ofInt(this.i)
      : type = tInt,
        s = '';
  Value.ofString(this.s)
      : type = tString,
        i = 0;
  Value.copy(Value o)
      : type = o.type,
        i = o.i,
        s = o.s;

  bool get isInt => type == tInt;
  bool get isString => type == tString;

  void setInt(int v) {
    type = tInt;
    i = v;
  }

  void setString(String v) {
    type = tString;
    s = v;
  }

  void setFrom(Value o) {
    type = o.type;
    i = o.i;
    s = o.s;
  }

  @override
  String toString() => isString ? '"${s.replaceAll("\n", "\\n")}"' : '$i';
}

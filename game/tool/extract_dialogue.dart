import 'dart:convert';
import 'dart:io';

// Extracts the dialogue strings (main_say / main_toCue / main_toSelectSay text
// args) from a .s.txt disassembly, in order, deduped. Emits JSON [{id, zh}].
void main(List<String> args) {
  final path = args.isNotEmpty
      ? args[0]
      : '../reverse/scripts/map/map_wcww_wcww.s.txt';
  final text = File(path).readAsStringSync();
  final re = RegExp(r'api (?:main_say|main_toCue|main_toSelectSay)\("([^"]*)"');
  final seen = <String>{};
  final out = <Map<String, dynamic>>[];
  for (final m in re.allMatches(text)) {
    final zh = m.group(1)!;
    if (seen.add(zh)) out.add({'id': out.length, 'zh': zh});
  }
  stdout.write(const JsonEncoder.withIndent('  ').convert(out));
}

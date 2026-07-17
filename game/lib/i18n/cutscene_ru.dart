/// Russian translation of the wcww cutscene dialogue (M4a). Keyed on the
/// emphasis-code-stripped Chinese ([normCutscene]); populated by the
/// `translate-cutscene` workflow. Missing keys fall back to the raw text.
const Map<String, String> cutsceneRu = {
  // filled from the translation workflow
};

/// Strip the engine's inline emphasis codes so a runtime string (control bytes
/// \\x02/\\x00) and a translation key match regardless of representation.
String normCutscene(String s) => s
    .replaceAll(RegExp(r'[\x00-\x1f]'), '')
    .replaceAll(RegExp(r'\\[0-9]'), '');

/// Translate a cutscene line to Russian, or return it unchanged if untranslated.
String cutsceneRuOf(String zh) => cutsceneRu[normCutscene(zh)] ?? zh;

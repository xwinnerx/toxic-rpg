import '../i18n/cutscene_ru.dart';
import '../script/value.dart';
import '../script/vm.dart';
import 'world.dart';

/// M4a — the dialogue backbone. Registers the blocking dialogue commands
/// (`main_say`/`toCue`/`toSelectSay`) that suspend the VM and resume on input,
/// plus arg-consuming stubs for the rest of the cutscene vocabulary so
/// `wcww.s` runs top-to-bottom. NPC movement (M4b), camera (M4c), tutorial
/// input (M4d) and combat/effects (M4e) fill the stubs in later.
void registerCutsceneHandlers(ScriptEngine e, GameWorld w) {
  int face(List<Value> a) => a.isNotEmpty ? a.last.i : 0;

  // main_say(text, speakerId, faceDir) — also a 5-arg positioned form whose
  // last arg is still the face dir. Text is shown in Russian (remaster).
  void say(ScriptContext c, List<Value> a) => w.beginDialogue(
      Dialogue(cutsceneRuOf(a[0].s),
          speakerId: a.length > 1 ? a[1].i : 0, faceDir: face(a)),
      c);
  e.on('main_say', (c, a) => say(c, a));
  e.on('main_sayUp', (c, a) => say(c, a));

  // main_toCue(text, durationMs, fadeMs, blockFlag). blockFlag==0 → the script
  // waits for the cue; otherwise it plays on and the script continues.
  e.on('main_toCue', (c, a) {
    final dur = a.length > 1 ? a[1].i : 1500;
    final blocks = a.last.i == 0;
    w.beginDialogue(
        Dialogue(cutsceneRuOf(a[0].s), cue: true, durationMs: dur),
        blocks ? c : null);
  });

  // main_toSelectSay(prompt, "opt0,opt1") then main_getSelect → chosen index.
  e.on('main_toSelectSay', (c, a) => w.beginDialogue(
      Dialogue(cutsceneRuOf(a[0].s),
          options: a[1].s.split(',').map(cutsceneRuOf).toList()),
      c));
  e.on('main_getSelect', (c, a) => c.reg(2).setInt(w.lastSelect));

  e.on('map_showMapName', (c, a) => w.mapName = a[0].s);

  // Return-valued stubs (no enemies/missions yet → 0).
  e.on('map_getNowEnemyNum', (c, a) => c.reg(2).setInt(0));
  e.on('map_getEnemyNum', (c, a) => c.reg(2).setInt(0));
  e.on('map_getMissionLabel', (c, a) => c.reg(2).setInt(0));

  // Everything else in the cutscene vocabulary: consume args, no-op for now.
  for (final cmd in _stubbed) {
    e.on(cmd, (c, a) {});
  }
}

/// Cutscene commands stubbed in M4a (implemented in later phases). Excludes the
/// commands already registered by [registerGameHandlers] (map_setControl,
/// map_setPlayerDir, event_*, main_showMap/toEffect, map_setMissionLabel, …).
const List<String> _stubbed = [
  // NPC entities + scripted movement: map_addNpc/removeNpc/setNpcAlive/
  // setNpcDir/setNpcSite/setNpcSpeed/setNpcRoute/setPlayerRoute are LIVE in
  // registerGameHandlers (M4b). These are the rest of that vocabulary.
  'map_addNpcSprite', 'map_setPlayerSpeed',
  'map_setNpcLayout', 'map_setNpcAction', 'map_setNpcNextAction',
  'map_setPlayerAction', 'map_setPlayerAlive',
  // Camera (M4c)
  'map_setCamera', 'map_setViewToPlayer', 'map_setViewToNpc',
  'map_setCameraSpeed',
  // Screen / visual effects (M4e)
  'map_addNpcEffect', 'map_setNpcCartoon', 'map_setPlayerCartoon',
  'map_setNpcFlash', 'map_playSkill', 'map_npcPlaySkill', 'map_tremorScreen',
  'map_setBlackScreen', 'map_playFlash', 'map_addArrowXY',
  // Combat + missions (M4e / M5)
  'map_addEnemy', 'map_showEnemy', 'map_hideEnemy', 'map_isEnemyRun',
  'map_setMissionNpc', 'map_addMoreScript', 'map_addBldg',
  // Transformation + items (M5)
  'map_beginBecome', 'map_setBecome', 'map_playerChange', 'map_wearEquip',
  'map_setPlayerInv', 'map_setIsSave', 'map_setHintSite',
  // Tutorial input (M4d)
  'map_setTeachKey', 'map_setMenuKey',
  // Misc
  'main_loadMusic', 'map_drawPlaerState',
];

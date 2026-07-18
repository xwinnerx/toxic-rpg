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

  // main_toCue(text, durationMs, minSkipMs, blockFlag). blockFlag==0 → the
  // script waits for the cue. The 3rd arg is NOT a fade: it is the minimum
  // elapsed ms before FIRE may skip the cue (af.java:576) — nearly every
  // shipped call passes 500. durationMs==0 = key-skip only, no auto-advance.
  e.on('main_toCue', (c, a) {
    final dur = a.length > 1 ? a[1].i : 1500;
    final minSkip = a.length > 2 ? a[2].i : 0;
    final blocks = a.last.i == 0;
    w.beginDialogue(
        Dialogue(cutsceneRuOf(a[0].s),
            cue: true, durationMs: dur, minSkipMs: minSkip),
        blocks ? c : null);
  });

  // main_toSelectSay(prompt, "opt0,opt1") then main_getSelect → chosen index.
  e.on('main_toSelectSay', (c, a) => w.beginDialogue(
      Dialogue(cutsceneRuOf(a[0].s),
          options: a[1].s.split(',').map(cutsceneRuOf).toList()),
      c));
  e.on('main_getSelect', (c, a) => c.reg(2).setInt(w.lastSelect));

  e.on('map_showMapName', (c, a) => w.mapName = a[0].s);

  // ---- cutscene actor animation (al.e() state machine) ----
  // Arg orders are read off f.java's pops (REVERSE push order); every one of
  // these pops the actor id FIRST, so it is the LAST pushed value. [fromEnd]
  // counts back from the top of the operand stack. setNpcCartoon has a 5-arg
  // form whose leading value the engine never pops — [fromEnd] ignores it.
  int fromEnd(List<Value> a, int k) => a[a.length - 1 - k].i;

  // setNpcCartoon(…, F, G, D, npcId): al.c(F,G,D). npcId last; then F,G,D down.
  // Dispatcher special clause (bytecode): after c(), npc 19 playing cartoon 16
  // DROPS its lockstep overlay (`if (al.s==19 && D==16) al.k = null`) — the
  // goblin's /djgw weapon disappears with its death one-shot (wcww op 633).
  e.on('map_setNpcCartoon', (c, a) {
    final n = w.npcById(fromEnd(a, 0));
    if (n == null) return;
    n.cartoon(fromEnd(a, 1), fromEnd(a, 2), fromEnd(a, 3));
    if (n.id == 19 && fromEnd(a, 3) == 16) {
      n.overlaySprite = null;
      n.overlayPng = null;
    }
  });
  // setPlayerCartoon(…, F, G, D): a.c(F,G,D), no id (leading 4th arg unused).
  e.on('map_setPlayerCartoon',
      (c, a) => w.player.cartoon(fromEnd(a, 0), fromEnd(a, 1), fromEnd(a, 2)));
  // setNpcAction(action, npcId): al.e(action); al.l(0).
  e.on('map_setNpcAction',
      (c, a) => w.npcById(fromEnd(a, 0))?.setAction(fromEnd(a, 1)));
  // setPlayerAction(action): a.e(action); a.l(0).
  e.on('map_setPlayerAction', (c, a) => w.player.setAction(a[0].i));
  // setNpcNextAction(npcId, action) in PUSH order — the dispatcher pops the
  // ACTION first (→ al.J), then the id: `694: api map_setNpcNextAction(22, 0)`
  // = Dracula, queue stand. (The code below always indexed correctly.)
  e.on('map_setNpcNextAction',
      (c, a) => w.npcById(fromEnd(a, 1))?.setNextAction(fromEnd(a, 0)));
  // addNpcSprite(npcId, sprite, png): al.k = j.a(sprite, png) — lockstep overlay.
  e.on('map_addNpcSprite',
      (c, a) => w.npcById(a[0].i)?.setOverlaySprite(a[1].s, a[2].s));
  // setNpcLayout(npcId, layout) in PUSH order (pop1 = layout → al.y; al.h =
  // true) — a whole-actor MIDP transform, e.g. `map_setNpcLayout(74, 0)`.
  e.on('map_setNpcLayout', (c, a) {
    final n = w.npcById(fromEnd(a, 1));
    if (n == null) return;
    n.transform = fromEnd(a, 0);
    n.hasTransform = true;
  });

  // ---- skills + effect entities (M6-C, the death-intro visuals) ----
  // addNpcEffect(targetId, loops) — f.java:1812-1819 pops loops FIRST. The
  // anim is the CONSTANT 12 of /skill12; the script's number is a repeat
  // count, NOT an effect selector. Target id 0 = the player (static aj).
  e.on('map_addNpcEffect', (c, a) {
    final loops = fromEnd(a, 0), id = fromEnd(a, 1);
    final t = id == 0 ? w.player : w.npcById(id);
    if (t != null) w.spawnActorEffect(0, 12, t, loops);
  });
  // playSkill(skillId) — the player casts; gated on his cast anim (aj.k()).
  e.on('map_playSkill', (c, a) => w.playSkill(a[0].i));
  // npcPlaySkill(npcId, skillId) — pops skillId first; enqueues immediately.
  e.on('map_npcPlaySkill',
      (c, a) => w.npcPlaySkill(fromEnd(a, 1), fromEnd(a, 0)));

  // ---- transformation (f.P/Q/S become driver) ----
  // setBecome(sprite, png): prime the transform (prologue passes ""/"").
  e.on('map_setBecome', (c, a) => w.armBecome());
  // beginBecome(): start the ~4.9 s ramp and BLOCK until it lands (f.j resumes).
  e.on('map_beginBecome', (c, a) => w.beginBecome(c));
  // playerChange(bl): bl=1 → Erix skin, bl=0 → revert to Alex.
  e.on('map_playerChange', (c, a) => w.playerChange(a[0].i == 1));

  // Return-valued stub (missions not ported yet → 0). getNowEnemyNum /
  // getEnemyNum are LIVE in registerEnemyHandlers (M5 step 11).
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
  'map_setPlayerSpeed', 'map_setPlayerAlive',
  // Camera + screen effects are LIVE in registerCameraHandlers (M4c).
  // addNpcEffect / playSkill / npcPlaySkill are LIVE above (M6-C).
  'map_addArrowXY',
  // Combat + missions: addEnemy/removeEnemy/show/hide/isEnemyRun/setEnemyDir
  // are LIVE in registerEnemyHandlers (M5).
  'map_setMissionNpc', 'map_addMoreScript', 'map_addBldg',
  // Items (M5) — become/playerChange are LIVE (M6-B).
  'map_wearEquip', 'map_setPlayerInv', 'map_setIsSave', 'map_setHintSite',
  // Tutorial input (M4d)
  'map_setMenuKey', // map_setTeachKey is LIVE in registerCameraHandlers (M4d)
  // Misc
  'main_loadMusic', 'map_drawPlaerState',
];

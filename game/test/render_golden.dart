import 'dart:io';
import 'dart:typed_data';
import 'dart:ui' as ui;

import 'package:flutter/services.dart' show FontLoader;
import 'package:flutter_test/flutter_test.dart';
import 'package:toxic_rpg/engine/camera.dart';
import 'package:toxic_rpg/engine/input.dart';
import 'package:toxic_rpg/engine/rng.dart';
import 'package:toxic_rpg/formats/blay.dart';
import 'package:toxic_rpg/formats/bobj.dart';
import 'package:toxic_rpg/formats/bset.dart';
import 'package:toxic_rpg/formats/db.dart';
import 'package:toxic_rpg/formats/sprite.dart';
import 'package:toxic_rpg/game/actor.dart';
import 'package:toxic_rpg/game/become_fx.dart';
import 'package:toxic_rpg/game/book_scene.dart';
import 'package:toxic_rpg/game/camera_fx.dart';
import 'package:toxic_rpg/game/enemy_handlers.dart';
import 'package:toxic_rpg/game/cutscene.dart';
import 'package:toxic_rpg/game/dialogue_box.dart';
import 'package:toxic_rpg/game/effects.dart';
import 'package:toxic_rpg/game/skill_effect.dart';
import 'package:toxic_rpg/game/ui_frame.dart';
import 'package:toxic_rpg/game/sprite_renderer.dart';
import 'package:toxic_rpg/game/world.dart';
import 'package:toxic_rpg/i18n/prologue_ru.dart';
import 'package:toxic_rpg/script/s_module.dart';
import 'package:toxic_rpg/script/vm.dart';

// Renders BookScene frames to PNGs offline (headless), independent of the flaky
// browser preview. Inspect the PNGs in the scratchpad dir. NOT a pass/fail test —
// a visual-proof generator: `flutter test test/render_golden.dart`.
const _root = '..';
const _outDir =
    r'C:\Users\devpx\AppData\Local\Temp\claude\C--Users-devpx-workspace-toxic-rpg\ec8302d2-2e4b-43e1-b94b-7cb3090f6e8c\scratchpad';

const _lore = [
  '战争一直存在/n随着大陆上/n第一批人类的出现而出现/n人类与动物的战争/n人类与人类的战争/n人类与恶魔的战争/n帝国曾经拥有光一样的辉煌/n当时这一切都外表/n光鲜的外表下是恐怖的诅咒',
  '诅咒/n一个让人不寒而栗的词语/n掺杂者黑暗的魔法/n恐怖的异教徒/n而似乎这些人类找到了破解诅咒的方法/n而这种方法的代价/n则是出卖灵魂',
  '死亡/n鲜血从山间流到田野/n从田野流到村庄/n人类似乎失败了/n失败的很彻底/n战士们失败了/n他们没有战死沙场/n而死在恶魔的手上/n然而，危险来临了吗/n危险，从未过去',
];

Future<ui.Image> _decode(String path) async {
  final codec = await ui.instantiateImageCodec(File(path).readAsBytesSync());
  return (await codec.getNextFrame()).image;
}

Future<void> _dump(String name, void Function(ui.Canvas) draw) async {
  final rec = ui.PictureRecorder();
  final c = ui.Canvas(rec);
  // Neutral grey viewport frame so we can see the black book bg vs letterbox.
  c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
      ui.Paint()..color = const ui.Color(0xFF14161C));
  draw(c);
  final img = await rec.endRecording().toImage(240, 320);
  final bytes = await img.toByteData(format: ui.ImageByteFormat.png);
  File('$_outDir\\$name.png').writeAsBytesSync(bytes!.buffer.asUint8List());
}

void main() {
  TestWidgetsFlutterBinding.ensureInitialized();
  Directory(_outDir).createSync(recursive: true);

  test('render book + loader goldens', () async {
    // Load the real subset Unifont so goldens show the actual remaster font.
    final bytes = File('assets/fonts/unifont-ru.otf').readAsBytesSync();
    await (FontLoader('Unifont')
          ..addFont(Future.value(ByteData.view(bytes.buffer))))
        .load();
    bookFontFamily = 'Unifont';

    final sheet = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/start.sprite').readAsBytesSync());
    final png = await _decode('$_root/heroes-of-warcraft-dota/start.png');

    // A Russian story page rendered in Unifont (what the player actually sees).
    final ru = prologueRu.values.toList();
    final bru = BookScene.fromLore(sheet, png, ru);
    for (var i = 0; i < 4000 && bru.page == 0; i++) {
      bru.update(1 / 60);
    }
    bru.update(1.5);
    await _dump('golden_book_ru', bru.render);

    // Story page 1, partly scrolled (shows illustration + scrolling text).
    final b1 = BookScene.fromLore(sheet, png, _lore);
    b1.update(3.0);
    await _dump('golden_book_p1', b1.render);

    // Story page 2 (advance until page flips once).
    final b2 = BookScene.fromLore(sheet, png, _lore);
    while (b2.page == 0 && b2.phase == BookPhase.story) {
      b2.update(1 / 60);
    }
    b2.update(2.5);
    await _dump('golden_book_p2', b2.render);

    // Loading preloader (quote + jindu bar + %), partly filled.
    final jindu = await _decode('$_root/heroes-of-warcraft-dota/ui/jindu.png');
    final b3 = BookScene.fromLore(sheet, png, _lore, jindu: jindu, quoteIndex: 2);
    b3.skip();
    b3.update(BookScene.loadingFrames * BookScene.frameMs * 0.6);
    await _dump('golden_loader', b3.render);

    // Mid page-turn: drive until a turn anim (odd) is running, capture it.
    final b4 = BookScene.fromLore(sheet, png, _lore);
    for (var i = 0; i < 4000 && b4.spr.animIndex != 1; i++) {
      b4.update(1 / 60);
    }
    b4.update(0.2); // a few frames into the turn
    await _dump('golden_book_turn', b4.render);

    // Mosaic transition, mid-cover (dissolve pattern over the story).
    final b5 = BookScene.fromLore(sheet, png, _lore);
    b5.skip();
    b5.notifyMapReady();
    for (var i = 0; i < 4000 && b5.phase != BookPhase.transition; i++) {
      b5.update(1 / 60);
    }
    b5.update(0.4); // into the cover sweep
    await _dump('golden_mosaic', b5.render);

    // Cutscene dialogue boxes (M4a) using the REAL /ui/k6.ini frame + next
    // sprite, over a map-ish backdrop, in Unifont.
    final k6 = UiFrame.parse(
        File('$_root/heroes-of-warcraft-dota/ui/k6.ini').readAsBytesSync(),
        await _decode('$_root/heroes-of-warcraft-dota/ui/k6.png'));
    final nextSheet = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/ui/next.sprite').readAsBytesSync());
    final nextPng = await _decode('$_root/heroes-of-warcraft-dota/ui/next.png');
    final dlg = DialogueRenderer(k6,
        nextSheet: nextSheet, nextPng: nextPng, font: 'Unifont');

    // Static shots show the fully-typed page (the app types 1 char/80 ms).
    Future<void> dumpDlg(String name, Dialogue d, {int sel = 0}) => _dump(name,
        (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E)); // stand-in for the map
      dlg..sync(d)..showAll();
      dlg.render(c, d, selection: sel);
    });
    await dumpDlg(
        'golden_dialogue_say',
        const Dialogue(
            'Солдат: Капитан Алекс, давайте передохнём здесь! Думаю, эти твари '
            'не осмелятся сюда сунуться. Проверьте, на месте ли Кровавая луна…',
            speakerId: 6));
    await dumpDlg('golden_dialogue_select',
        const Dialogue('Войти в обучение?', options: ['Да', 'Нет']),
        sel: 0);
    await dumpDlg('golden_dialogue_cue',
        const Dialogue('Издалека донёсся торопливый топот шагов', cue: true));

    // Isolate the frame renderer: the dialogue box rect and a small name plate.
    await _dump('golden_frame_only', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      k6.draw(c, 4, 260, 232, 55); // the dialogue box geometry
      k6.draw(c, 12, 247, 72, 21); // the speaker plate geometry
    });

    // Typing + paging (b.a(Graphics) / b.f()): a long line must not be
    // truncated at 3 lines — it pages. These prove both states.
    const longSay = Dialogue(
        'Солдат: Капитан Алекс, давайте передохнём здесь! Даже самые наглые из '
        'этих тварей не осмелятся сюда сунуться. Скорее проверьте, на месте ли '
        'Кровавая луна…',
        speakerId: 6);
    Future<void> dumpState(String name, void Function() setup) => _dump(name,
        (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      setup();
      dlg.render(c, longSay);
    });
    // Mid-typing: 24 frames in, only part of page 1 is on screen.
    await dumpState('golden_dialogue_typing', () {
      dlg.sync(longSay);
      for (var i = 0; i < 24; i++) {
        dlg.step();
      }
    });
    // Page 2 — the tail the old truncating renderer silently dropped.
    await dumpState('golden_dialogue_page2', () {
      dlg
        ..sync(longSay)
        ..showAll()
        ..advance() // page 1 full → page on
        ..showAll();
    });

    // The hero (f.java p(): "/actor1.sprite") + a soldier NPC, in every facing,
    // standing (top row) and walking (bottom row). Proves the sourced tables:
    // Dir U=0 D=1 L=2 R=3; stand D0 L1 U2 R3; walk = stand + 4.
    final hero = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/actor1.sprite').readAsBytesSync());
    final heroPng = await _decode('$_root/heroes-of-warcraft-dota/actor1.png');
    final npc = SpriteSheet.parse(File(
            '$_root/heroes-of-warcraft-dota/npcpic/shibing.sprite')
        .readAsBytesSync());
    final npcPng =
        await _decode('$_root/heroes-of-warcraft-dota/npcpic/shibing.png');
    await _dump('golden_actors', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      for (var dir = 0; dir < 4; dir++) {
        for (var row = 0; row < 4; row++) {
          final sheet = row < 2 ? hero : npc;
          final img = row < 2 ? heroPng : npcPng;
          final walking = row.isOdd;
          final a = Actor.atTile(0, 0, 0)..dir = dir;
          // stand index straight from the actor; +4 (walk) when the row asks.
          final idx = (a.animIndex + (walking ? 4 : 0))
              .clamp(0, sheet.anims.length - 1);
          final ap = AnimPlayer(sheet, anim: idx);
          renderSpriteFrame(c, sheet, img, ap.spriteFrame, 34.0 + dir * 56,
              72.0 + row * 66, p);
        }
      }
    });

    // M4c screen effects over the hero: the cinematic letterbox (setBlackScreen
    // = two opaque black bars, NOT a fade) at its three real resting heights,
    // and the playFlash strobe frame (a black full-screen fill, not white).
    await _dump('golden_letterbox', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      renderSpriteFrame(c, hero, heroPng, AnimPlayer(hero, anim: 0).spriteFrame,
          120, 190, p);
      final black = ui.Paint()..color = const ui.Color(0xFF000000);
      const j = 50.0; // the (1,0,110,5) resting letterbox
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, j), black);
      c.drawRect(const ui.Rect.fromLTWH(0, 320 - j, 240, j), black);
    });

    // The tutorial hint (f.e(int,int)): one 22×22 tile per PENDING key, around
    // the player's screen position. Left pane = all four still to press, right
    // pane = after up+left were pressed (they wink out one by one).
    final keyPng = await _decode('$_root/heroes-of-warcraft-dota/key.png');
    void hint(ui.Canvas c, double px, double py, List<int> pending) {
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      void tile(double sx, double dx, double dy, bool bottom) => c.drawImageRect(
          keyPng,
          ui.Rect.fromLTWH(sx, 0, 22, 22),
          ui.Rect.fromLTWH(dx - 11, bottom ? dy - 22 : dy, 22, 22),
          p);
      for (final m in pending) {
        if (m == Keys.mUp) tile(0, px, py - 40, true);
        if (m == Keys.mLeft) tile(22, px - 35, py - 22, false);
        if (m == Keys.mDown) tile(44, px, py + 10, false);
        if (m == Keys.mRight) tile(66, px + 35, py - 22, false);
      }
    }

    await _dump('golden_teach_hint', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      // All four pending.
      renderSpriteFrame(c, hero, heroPng, AnimPlayer(hero, anim: 0).spriteFrame,
          70, 110, p);
      hint(c, 70, 110, [Keys.mUp, Keys.mLeft, Keys.mDown, Keys.mRight]);
      // Up + left already pressed → only down/right remain.
      renderSpriteFrame(c, hero, heroPng, AnimPlayer(hero, anim: 0).spriteFrame,
          170, 240, p);
      hint(c, 170, 240, [Keys.mDown, Keys.mRight]);
    });

    // M5: the First Blood goblin (enemy.db type 1 → /dj.sprite) in each of its
    // four facings, idle. Proves the DB→sprite resolution and the D,L,U,R slot
    // order enemies share with the actors.
    final dj = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/dj.sprite').readAsBytesSync());
    final djPng = await _decode('$_root/heroes-of-warcraft-dota/dj.png');
    await _dump('golden_enemy_goblin', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      // stand slots: D0 L1 U2 R3 (EnemyAnim.index(stand, dirSlot))
      const dirSlot = [2, 0, 1, 3]; // U D L R -> slot (Actor._standByDir)
      for (var d = 0; d < 4; d++) {
        final anim = AnimPlayer(dj, anim: dirSlot[d].clamp(0, dj.anims.length - 1));
        renderSpriteFrame(
            c, dj, djPng, anim.spriteFrame, 40.0 + d * 52, 150, p);
      }
    });

    // M5 combat: the hero mid-swing (actor1 attack-right anim 17 + the
    // effect.sprite overlay whose frame IS the hitbox) beside a goblin — what a
    // live First Blood frame looks like.
    final effect = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/effect.sprite').readAsBytesSync());
    final effectPng = await _decode('$_root/heroes-of-warcraft-dota/effect.png');
    await _dump('golden_combat', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      renderSpriteFrame(
          c, dj, djPng, AnimPlayer(dj, anim: 0).spriteFrame, 150, 175, p);
      final base = 17; // attack-right
      renderSpriteFrame(c, hero, heroPng,
          AnimPlayer(hero, anim: base).spriteFrame, 110, 175, p);
      renderSpriteFrame(c, effect, effectPng,
          AnimPlayer(effect, anim: base).spriteFrame, 110, 175, p);
    });

    // End-to-end: run the real wcww.s cutscene to its first line → the box shows
    // the actual translated soldier line.
    final engine = ScriptEngine();
    final world = GameWorld();
    registerGameHandlers(engine, world);
    registerCameraHandlers(engine, world);
    registerEnemyHandlers(engine, world);
    registerCutsceneHandlers(engine, world);
    final wcww = SModule.parse(
        '/map/wcww/wcww.s',
        File('$_root/reverse/converted/scripts/map/wcww/wcww.s')
            .readAsBytesSync());
    engine.addModule(wcww);
    engine.spawn(wcww, 'main');
    engine.tick(0); // run to the first blocking dialogue
    if (world.dialogue != null) {
      await dumpDlg('golden_cutscene_live', world.dialogue!);
    }

    // M6-A: the cutscene fight poses, driven through the REAL al.e() cartoon
    // state machine (not hand-picked frames). Goblin body (djg) + its djgw
    // weapon overlay in lockstep on an attack cartoon; the hero on a
    // setPlayerCartoon action; a soldier held in a knocked-down setAction pose.
    final djg = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/djg.sprite').readAsBytesSync());
    final djgPng = await _decode('$_root/heroes-of-warcraft-dota/djg.png');
    final djgw = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/djgw.sprite').readAsBytesSync());
    final djgwPng = await _decode('$_root/heroes-of-warcraft-dota/djgw.png');
    await _dump('golden_cutscene_fight', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;

      // Goblin: run cartoon(2,0,10) a few frames and draw body + overlay at the
      // exact anim/frame the state machine settled on.
      final gob = Actor(18, 0, 0, dir: Dir.down)
        ..setOverlaySprite('/djgw.sprite', '/djgw.png');
      final gBody = AnimPlayer(djg), gOver = AnimPlayer(djgw);
      gob.cartoon(2, 0, 10);
      for (var i = 0; i < 3; i++) {
        gob.stepAnim(gBody, gOver, 80);
      }
      renderSpriteFrame(c, djg, djgPng, gBody.spriteFrame, 60, 120, p);
      renderSpriteFrame(c, djgw, djgwPng, gOver.spriteFrame, 60, 120, p);

      // Hero: setPlayerCartoon action D=14 (a cutscene swing on actor1).
      final h = Actor(-1, 0, 0, dir: Dir.down);
      final hBody = AnimPlayer(hero);
      h.cartoon(2, 0, 14);
      for (var i = 0; i < 3; i++) {
        h.stepAnim(hBody, null, 80);
      }
      renderSpriteFrame(c, hero, heroPng, hBody.spriteFrame, 140, 120, p);

      // Soldier: held in a knocked-down setAction pose (action 10).
      final sol = Actor(6, 0, 0, dir: Dir.down);
      final sBody = AnimPlayer(npc);
      sol.setAction(10);
      sol.stepAnim(sBody, null, 80);
      renderSpriteFrame(c, npc, npcPng, sBody.spriteFrame, 110, 220, p);
    });

    // M6-B: the hero's sword overlay (f.p(): aj.a(sword)) — sword.sprite pairs
    // 1:1 with actor1 (138 frames each), drawn at the same anchor so it sits in
    // his hand for every pose. Top row Alex + sword2_0; bottom the Erix skin +
    // sword0_1. Four facings (stand): D0 L1 U2 R3.
    final sword = SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota/sword.sprite').readAsBytesSync());
    final sword2 = await _decode('$_root/heroes-of-warcraft-dota/sword2_0.png');
    final sword01 = await _decode('$_root/heroes-of-warcraft-dota/sword0_1.png');
    final becomeSkin = await _decode('assets/actor1_p0.png');
    await _dump('golden_hero_sword', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      const stand = [2, 0, 1, 3]; // Actor._standByDir, indexed by Dir U D L R
      for (var d = 0; d < 4; d++) {
        final anim = stand[d];
        final bf = AnimPlayer(hero, anim: anim).spriteFrame;
        final sf = AnimPlayer(sword, anim: anim).spriteFrame;
        // Alex + normal sword.
        renderSpriteFrame(c, hero, heroPng, bf, 40.0 + d * 52, 120, p);
        renderSpriteFrame(c, sword, sword2, sf, 40.0 + d * 52, 120, p);
        // Erix skin + become sword.
        renderSpriteFrame(c, hero, becomeSkin, bf, 40.0 + d * 52, 220, p);
        renderSpriteFrame(c, sword, sword01, sf, 40.0 + d * 52, 220, p);
      }
    });

    // M6-B: the transformation. Alex (actor1) beside the pre-baked Erix become
    // skin (actor1_p0), same sprite geometry — what map_beginBecome swaps to.
    final becomePng =
        await _decode('assets/actor1_p0.png'); // bundled recolored skin
    await _dump('golden_become', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      final frame = AnimPlayer(hero, anim: 0).spriteFrame; // stand-down
      renderSpriteFrame(c, hero, heroPng, frame, 70, 130, p); // Alex
      renderSpriteFrame(c, hero, becomePng, frame, 170, 130, p); // Erix skin
      // Mid-ramp: dimmed scene + the transforming hero spotlit (f.j).
      c.drawRect(const ui.Rect.fromLTWH(0, 180, 240, 140),
          ui.Paint()..color = const ui.Color(0xB8000000));
      renderSpriteFrame(c, hero, becomePng, frame, 120, 270, p);
    });

    // The become SCREEN (f.j, f.java:6115): while Q is armed the world is
    // replaced by black + the hero's 46×22 sheet-region as 22 cosine-waved
    // rows — drawn through the REAL drawBecomeWave at four ramp moments:
    // S=0 (intact Alex silhouette, the dark-dialogue look), S=1200 (waving),
    // S=2000 (max shred, the sheet just swapped to Erix), S=2800 (reforming).
    await _dump('golden_become_wave', (c) {
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF000000));
      const stages = [(0, 37.0), (1200, 112.0), (2000, 187.0), (2800, 262.0)];
      for (final (timer, y) in stages) {
        drawBecomeWave(c, becomeShowsNewSkin(timer) ? becomeSkin : heroPng,
            97, y, timer, p);
      }
    });

    // M6-C: the death-intro visuals — the REAL SkillPlayer (ao) ticked to a
    // mid-flight frame, drawn exactly as main.dart draws it.
    final skillDb = DbTable.parse(
        File('$_root/heroes-of-warcraft-dota/gamedb/skill.db')
            .readAsBytesSync());
    SpriteSheet skillSheet(String base) => SpriteSheet.parse(
        File('$_root/heroes-of-warcraft-dota$base.sprite').readAsBytesSync());
    final skill7 = skillSheet('/skill7');
    final skill7Png = await _decode('$_root/heroes-of-warcraft-dota/skill7.png');
    final skill8 = skillSheet('/skill8');
    final skill8Png = await _decode('$_root/heroes-of-warcraft-dota/skill8.png');
    final skill12 = skillSheet('/skill12');
    final skill12Png =
        await _decode('$_root/heroes-of-warcraft-dota/skill12.png');

    SkillPlayer cast(int id, Actor caster) => SkillPlayer(
        SkillDef.load(skillDb, id, facing: caster.dir)!, caster,
        camera: Camera(),
        fx: ScreenEffects(),
        rng: JavaRandom(4242),
        sheets: (b) => skillSheet(b))
      ..init();

    void drawSkill(
        ui.Canvas c, SkillPlayer sp, SpriteSheet sheet, ui.Image png) {
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      for (final k in sp.copies) {
        if (k == null || !k.visible) continue;
        renderSpriteFrame(
            c, sheet, png, k.ap.spriteFrame, k.x.toDouble(), k.y.toDouble(), p);
      }
      final b = sp.burst;
      if (b != null && sp.burstVisible) {
        renderSpriteFrame(c, sheet, png, b.spriteFrame, sp.burstX.toDouble(),
            sp.burstY.toDouble(), p);
      }
    }

    // Skill 13 "Doomsday": the /skill7 flame ring around channelling Erix —
    // 26 ticks in: delays expired, hold done, the ring has begun to spiral.
    await _dump('golden_doomsday', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      final erix = Actor(-1, 120, 190, dir: Dir.down);
      final sp = cast(13, erix);
      for (var t = 0; t < 26; t++) {
        sp.tick();
      }
      // The g=4 channel pose (aj.k(): dir down → anim 32).
      renderSpriteFrame(
          c, hero, becomeSkin, AnimPlayer(hero, anim: 32).spriteFrame, 120, 190, p);
      drawSkill(c, sp, skill7, skill7Png);
    });

    // ... and the finale: copy 0's removal hands off to the anim-3 burst.
    await _dump('golden_doomsday_burst', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      final erix = Actor(-1, 120, 190, dir: Dir.down);
      final sp = cast(13, erix);
      var guard = 0;
      while (!sp.burstVisible && guard++ < 200) {
        sp.tick();
      }
      sp.tick(); // one more so the remaining copies advance past the handoff
      renderSpriteFrame(
          c, hero, becomeSkin, AnimPlayer(hero, anim: 32).spriteFrame, 120, 190, p);
      drawSkill(c, sp, skill7, skill7Png);
    });

    // Skill 17 "Lightning Storm": Dracula's /skill8 bolts on the 3×3 screen
    // grid — 12 ticks in: copy 0 impacting, copies 1-2 still falling.
    await _dump('golden_storm', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF243B2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      final dracula = Actor(22, 120, 90, dir: Dir.down);
      final sp = cast(17, dracula);
      for (var t = 0; t < 12; t++) {
        sp.tick();
      }
      renderSpriteFrame(
          c, hero, becomeSkin, AnimPlayer(hero, anim: 2).spriteFrame, 120, 260, p);
      drawSkill(c, sp, skill8, skill8Png);
    });

    // map_addNpcEffect: the /skill12 anim-12 burst (frames 28→30, one per
    // 80 ms) — the drain (0,10) over Erix and a goblin hit, all three stages.
    await _dump('golden_drain_effect', (c) {
      c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
          ui.Paint()..color = const ui.Color(0xFF3B5A2E));
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      renderSpriteFrame(
          c, hero, becomeSkin, AnimPlayer(hero, anim: 0).spriteFrame, 60, 160, p);
      renderSpriteFrame(c, djg, djgPng, AnimPlayer(djg, anim: 0).spriteFrame,
          180, 160, p);
      // Anim 12's three frames, growing: over the hero mid-body (o, p−n()/2).
      final refs = skill12.anims[12].refs;
      renderSpriteFrame(c, skill12, skill12Png, refs[0], 60, 140, p);
      renderSpriteFrame(c, skill12, skill12Png, refs[1], 120, 140, p);
      renderSpriteFrame(c, skill12, skill12Png, refs[2], 180, 140, p);
    });

    // M6-C LIVE INTEGRATION: play the REAL wcww.s (skill.db + sheets wired
    // exactly like main.dart) to the doomsday and storm moments, then render
    // the whole world the way _drawGame composes it — NPCs, hero, skill
    // copies y-sorted together, effects as the flat overlay.
    {
      final eng2 = ScriptEngine();
      final w2 = GameWorld()
        ..skillDb = skillDb
        ..skillSheets = (b) => skillSheet(b);
      registerGameHandlers(eng2, w2);
      registerCameraHandlers(eng2, w2);
      registerEnemyHandlers(eng2, w2);
      registerCutsceneHandlers(eng2, w2);
      final m2 = SModule.parse(
          '/map/wcww/wcww.s',
          File('$_root/reverse/converted/scripts/map/wcww/wcww.s')
              .readAsBytesSync());
      eng2.addModule(m2);
      eng2.spawn(m2, 'main');
      w2.player.tileX = 4; // start.s: map_setPlayerTo(4, 27)
      w2.player.tileY = 27;

      final heroAp = AnimPlayer(hero);
      final npcSheets = <String, SpriteSheet>{};
      final npcAnims = <int, AnimPlayer>{};
      final npcOver = <int, AnimPlayer>{};
      var now = 0;

      SpriteSheet sheetOf(String path) => npcSheets.putIfAbsent(
          path,
          () => SpriteSheet.parse(
              File('$_root/heroes-of-warcraft-dota$path').readAsBytesSync()));

      void frame() {
        eng2.tick(now);
        w2.stepRoutes();
        w2.stepFrame();
        w2.tickCutscene(0.08); // cues need elapsed time to skip/auto-advance
        w2.player.stepAnim(heroAp, null, 80);
        for (final n in w2.npcs) {
          if (n.spritePath.isEmpty) continue;
          final ap = npcAnims.putIfAbsent(n.id, () => AnimPlayer(sheetOf(n.spritePath)));
          AnimPlayer? ov;
          if (n.overlaySprite != null) {
            ov = npcOver.putIfAbsent(n.id, () => AnimPlayer(sheetOf(n.overlaySprite!)));
          }
          n.stepAnim(ap, ov, 80);
        }
        now += 80;
      }

      // Advance the cinematic like a fast player (cutscene_test's proven
      // flow). NOTE: do NOT gate the dismissal on !anyWalking — the ambush
      // goblins' collision-blocked routes never complete, so anyWalking stays
      // true from the ambush onwards and a "polite" wait deadlocks.
      bool runUntil(bool Function() cond, int budget) {
        for (var i = 0; i < budget; i++) {
          if (cond()) return true;
          if (w2.teaching) {
            w2.keys.mask = w2.teachKeys!.last;
            w2.stepFrame();
            w2.keys.reset();
          } else if (w2.dialogue != null) {
            if (w2.dialogue!.options != null) {
              w2.chooseSelect(1);
            } else {
              w2.advanceDialogue();
            }
          }
          frame();
        }
        return false;
      }

      Future<void> dumpWorld(String name) async {
        final cx = w2.camera.x.toDouble(), cy = w2.camera.y.toDouble();
        final pngs = <String, ui.Image>{};
        for (final n in w2.npcs) {
          if (!n.alive || n.pngPath.isEmpty) continue;
          pngs[n.pngPath] ??=
              await _decode('$_root/heroes-of-warcraft-dota${n.pngPath}');
          final op = n.overlayPng;
          if (op != null) {
            pngs[op] ??= await _decode('$_root/heroes-of-warcraft-dota$op');
          }
        }
        await _dump(name, (c) {
          c.drawRect(const ui.Rect.fromLTWH(0, 0, 240, 320),
              ui.Paint()..color = const ui.Color(0xFF2B3A26));
          final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
          final ents = <(double, void Function())>[];
          for (final n in w2.npcs) {
            final ap = npcAnims[n.id];
            if (!n.alive || ap == null) continue;
            if (!n.tickBlink()) continue;
            final sheet = npcSheets[n.spritePath]!;
            final png = pngs[n.pngPath];
            if (png == null) continue;
            final ov = npcOver[n.id];
            final ovSheet =
                n.overlaySprite == null ? null : npcSheets[n.overlaySprite!];
            final ovPng = n.overlayPng == null ? null : pngs[n.overlayPng!];
            ents.add((n.y, () {
              renderSpriteFrame(
                  c, sheet, png, ap.spriteFrame, n.x - cx, n.y - cy, p);
              if (ov != null && ovSheet != null && ovPng != null) {
                renderSpriteFrame(
                    c, ovSheet, ovPng, ov.spriteFrame, n.x - cx, n.y - cy, p);
              }
            }));
          }
          ents.add((w2.player.py, () {
            renderSpriteFrame(
                c,
                hero,
                w2.becomeShowForm ? becomeSkin : heroPng,
                heroAp.spriteFrame,
                w2.player.px - cx,
                w2.player.py - cy,
                p);
          }));
          for (final sp in w2.skills) {
            final art = sp.spriteBase == '/skill7' ? skill7 : skill8;
            final artPng = sp.spriteBase == '/skill7' ? skill7Png : skill8Png;
            // The burst resolves via burstBase, NOT the copy sheet — mirror
            // main.dart's separate lookup (they differ when effspx != spx).
            final bArt = sp.burstBase == '/skill7' ? skill7 : skill8;
            final bPng = sp.burstBase == '/skill7' ? skill7Png : skill8Png;
            for (final k in sp.copies) {
              if (k == null || !k.visible) continue;
              ents.add((k.y.toDouble(), () {
                renderSpriteFrame(
                    c, art, artPng, k.ap.spriteFrame, k.x - cx, k.y - cy, p);
              }));
            }
            final b = sp.burst;
            if (b != null && sp.burstVisible) {
              ents.add(((sp.burstY + cy).toDouble(), () {
                renderSpriteFrame(c, bArt, bPng, b.spriteFrame,
                    sp.burstX.toDouble(), sp.burstY.toDouble(), p);
              }));
            }
          }
          ents.sort((a, b) => a.$1.compareTo(b.$1));
          for (final e2 in ents) {
            e2.$2();
          }
          for (final layer in w2.fxEffects) {
            for (var fi = layer.length - 1; fi >= 0; fi--) {
              final fe = layer[fi];
              renderSpriteFrame(c, skill12, skill12Png, fe.ap.spriteFrame,
                  fe.x - cx, fe.y - cy, p);
            }
          }
        });
      }

      bool skillVisible(int id) => w2.skills.any((s) =>
          s.def.id == id && s.copies.any((k) => k != null && k.visible));

      if (runUntil(() => skillVisible(13), 6000)) {
        for (var i = 0; i < 8; i++) {
          frame(); // let the ring fill in
        }
        await dumpWorld('golden_death_live_doom');
      } else {
        // ignore: avoid_print
        print('golden_death_live_doom: doomsday never became visible!');
      }
      if (runUntil(() => skillVisible(17), 6000)) {
        for (var i = 0; i < 6; i++) {
          frame(); // a few bolts at once
        }
        await dumpWorld('golden_death_live_storm');
      } else {
        // ignore: avoid_print
        print('golden_death_live_storm: the storm never became visible!');
      }
    }

    // ignore: avoid_print
    print('goldens written to $_outDir');
  });

  test('render wcww map goldens (overlap check)', () async {
    const dir = '$_root/heroes-of-warcraft-dota/map';
    final bset = Bset.parse(File('$dir/emd.set').readAsBytesSync());
    final sheet = await _decode('$dir/emd.set.png');
    final l0 =
        BlayLayer.parse(File('$dir/wcww/wcww_layer_0.lay').readAsBytesSync());
    final l1 =
        BlayLayer.parse(File('$dir/wcww/wcww_layer_1.lay').readAsBytesSync());

    Future<ui.Image> flatten(List<BlayLayer> layers) async {
      final tw = l0.tileW, th = l0.tileH, cols = l0.cols, rows = l0.rows;
      final rec = ui.PictureRecorder();
      final c = ui.Canvas(rec);
      final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
      for (final layer in layers) {
        for (var y = 0; y < layer.rows; y++) {
          for (var x = 0; x < layer.cols; x++) {
            final cell = layer.cellAt(x, y);
            final ti = BlayLayer.tileIndex(cell);
            if (BlayLayer.tilesetIndex(cell) < 0 ||
                ti < 0 ||
                ti >= bset.tiles.length) continue;
            final src = ui.Rect.fromLTWH(bset.srcX(ti).toDouble(),
                bset.srcY(ti).toDouble(), tw.toDouble(), th.toDouble());
            final dst = ui.Rect.fromLTWH(
                (x * tw).toDouble(), (y * th).toDouble(), tw.toDouble(),
                th.toDouble());
            c.drawImageRect(sheet, src, dst, p);
          }
        }
      }
      return rec.endRecording().toImage(cols * tw, rows * th);
    }

    Future<void> dumpImg(String name, ui.Image img) async {
      final bytes = await img.toByteData(format: ui.ImageByteFormat.png);
      File('$_outDir\\$name.png').writeAsBytesSync(bytes!.buffer.asUint8List());
    }

    await dumpImg('golden_map_both', await flatten([l0, l1]));
    await dumpImg('golden_map_l0', await flatten([l0]));
    await dumpImg('golden_map_l1', await flatten([l1]));

    // Full map + all BOBJ trees drawn as the app does (renderSpriteFrame frame 0
    // at object pixel pos), y-sorted, plus a player marker at start (4,27).
    final mapImg = await flatten([l0, l1]);
    final bobj = Bobj.parse(
        File('$dir/wcww/wcww_object.obj').readAsBytesSync());
    final treeSheet = SpriteSheet.parse(
        File('$dir/yezishu.sprite').readAsBytesSync());
    final treePng = await _decode('$dir/yezishu.png');

    final rec = ui.PictureRecorder();
    final c = ui.Canvas(rec);
    final p = ui.Paint()..filterQuality = ui.FilterQuality.none;
    c.drawImageRect(
        mapImg,
        ui.Rect.fromLTWH(0, 0, mapImg.width.toDouble(), mapImg.height.toDouble()),
        ui.Rect.fromLTWH(0, 0, mapImg.width.toDouble(), mapImg.height.toDouble()),
        p);
    var treeCount = 0;
    for (final o in bobj.objects) {
      final parts = o.param.split(',');
      if (parts.isEmpty || !parts[0].endsWith('.sprite')) continue;
      renderSpriteFrame(c, treeSheet, treePng, 0, o.x.toDouble(), o.y.toDouble(), p);
      // small red dot at the object's anchor point to see exact placement
      c.drawCircle(ui.Offset(o.x.toDouble(), o.y.toDouble()), 2,
          ui.Paint()..color = const ui.Color(0xFFFF0000));
      treeCount++;
    }
    // player start anchor (72, 448)
    c.drawCircle(const ui.Offset(72, 447), 4,
        ui.Paint()..color = const ui.Color(0xFF2196F3));
    await dumpImg('golden_map_ingame',
        await rec.endRecording().toImage(mapImg.width, mapImg.height));
    // ignore: avoid_print
    print('map goldens written (${l0.cols}x${l0.rows} tiles, $treeCount trees)');
  });
}

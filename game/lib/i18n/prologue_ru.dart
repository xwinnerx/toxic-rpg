/// Russian remaster text for the prologue book. Keys are the exact Chinese page
/// strings emitted by `main_setStart` in /gamess/start.s (with the `/n` line
/// markers the engine uses); values are the Russian translation, line breaks
/// preserved so the book's per-line scroll matches the original cadence.
///
/// (The loading-screen aphorisms are translated inline in [book_scene.dart].)
const Map<String, String> prologueRu = {
  // Page 1 — the eternal war.
  '战争一直存在/n随着大陆上/n第一批人类的出现而出现/n人类与动物的战争/n人类与人类的战争/n人类与恶魔的战争/n帝国曾经拥有光一样的辉煌/n当时这一切都外表/n光鲜的外表下是恐怖的诅咒':
      'Война была всегда/nС тех пор как на этот континент/nпришли первые люди/nВойна людей со зверями/nВойна людей с людьми/nВойна людей с демонами/nКогда-то Империя сияла как свет/nно за этим блеском/nскрывалось ужасное проклятие',

  // Page 2 — the curse.
  '诅咒/n一个让人不寒而栗的词语/n掺杂者黑暗的魔法/n恐怖的异教徒/n而似乎这些人类找到了破解诅咒的方法/n而这种方法的代价/n则是出卖灵魂':
      'Проклятие/nСлово, от которого стынет кровь/nпропитанное тёмной магией/nжуткие еретики/nИ люди будто нашли, как снять его/nно цена ему/nодна — продать душу',

  // Page 3 — death, and the danger that never passed.
  '死亡/n鲜血从山间流到田野/n从田野流到村庄/n人类似乎失败了/n失败的很彻底/n战士们失败了/n他们没有战死沙场/n而死在恶魔的手上/n然而，危险来临了吗/n危险，从未过去':
      'Смерть/nКровь текла с гор в поля/nиз полей в деревни/nКазалось, люди проиграли/nпроиграли до конца/nВоины пали/nно не в бою на поле брани/nа от руки демонов/nНо миновала ли опасность?/nОпасность не уходила никогда',
};

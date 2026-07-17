import java.util.Random;

/// Trace-parity oracle for the M5 damage formula (f.java:3655-3730 = f.a(x,aj)).
///
/// Re-implements t.d/t.a verbatim on a SEEDED java.util.Random and drives a
/// sequence of hits, printing one CSV line per hit:
///   seed,hitIndex,drawsThisHit,dodged,crit,staggered,damage,victimHp
/// test/combat_trace_test.dart runs the Dart CombatSystem from the same seed and
/// the same scripted stats and diffs line-for-line.
///
/// Run:  java reverse/tools/CombatOracle.java > reverse/converted/combat_ref.txt
public class CombatOracle {
    static Random rng;
    static int draws;

    static int d(int n) { draws++; return Math.abs(rng.nextInt()) % n; }

    // A combatant's stat surface, matching game/lib/game/combat.dart.
    static class C {
        int attack, defence, hitRate, crit, dodge, aiSub, hp, maxHp, hpFloor;
        boolean knockedDown, invulnerable;
        C(int atk, int def, int hr, int cr, int dg, int ai, int hp) {
            attack = atk; defence = def; hitRate = hr; crit = cr; dodge = dg;
            aiSub = ai; this.hp = hp; maxHp = hp;
        }
        void addHp(int delta) {
            hp += delta;
            if (hp < 0) hp = 0; else if (hp > maxHp) hp = maxHp;
            if (hp < hpFloor) hp = hpFloor;
        }
    }

    // f.a(x, aj), player-attacking (bl=true). Returns "dodged,crit,staggered,damage".
    static final boolean isDead = true; // config.ini isDead (t.b)

    static String hit(C attacker, C victim, boolean isPlayer) {
        if (!isPlayer && !isDead) return "0,0,0,0";
        if (victim.invulnerable) return "0,0,0,0";

        int n = d(1000);
        if (n < victim.dodge && (n = d(1000)) >= attacker.hitRate) {
            return "1,0,0,0"; // dodged
        }
        if (isPlayer) {
            if (victim.aiSub != 2 && victim.aiSub != 3) {
                if (victim.aiSub == 4) {
                    if (d(10) < 3) { victim.knockedDown = true; }
                } else if (victim.aiSub == 5 && d(10) < 5) {
                    victim.knockedDown = true;
                }
            }
        }
        int dmg = -(attacker.attack - victim.defence);
        if (dmg >= 0) dmg = -1;
        int critRoll = d(1000);
        int crit = 0;
        if (critRoll < attacker.crit) { dmg *= 2; crit = 1; }

        boolean staggered = victim.knockedDown;
        int applied = 0;
        if (!victim.knockedDown) { victim.addHp(dmg); applied = dmg; }
        return "0," + crit + "," + (staggered ? 1 : 0) + "," + applied;
    }

    static void run(long seed, C attacker, C victim, boolean isPlayer, int hits) {
        rng = new Random(seed);
        for (int i = 0; i < hits; i++) {
            draws = 0;
            String r = hit(attacker, victim, isPlayer);
            // reset the per-hit knockdown so each line is an independent swing,
            // matching how the trace test re-arms the victim.
            victim.knockedDown = false;
            System.out.println(seed + "," + i + "," + draws + "," + r + "," + victim.hp);
        }
    }

    public static void main(String[] args) {
        // Player (actor.db: atk 5, def 0) vs the type-1 goblin (enemy.db:
        // hp 80, atk 11, def 4, dodge 1, crit unknown → use the dumped values).
        // Stats are passed in so the Dart side uses the SAME literals.
        // type 1: hitRate/crit/dodge from enemy.db cols 6/8/7.
        // Player crit/hitRate from actor.db.
        // We hardcode the load-bearing pair the trace test also hardcodes.

        // Player attacking a type-1 goblin: dodge=1, so draw1<1 (==0) rarely
        // triggers draw2; i=1 → no stagger; crit always drawn. → 2 or 3 draws.
        run(12345L, new C(5, 0, 100, 20, 0, 1, 100),
                    new C(11, 4, 0, 0, 1, 1, 80), true, 40);
        // Player attacking a type-85 foe: dodge=0 → never draw2; i=4 → stagger
        // draw ALWAYS; crit always. → exactly 3 draws every hit.
        run(999L, new C(5, 0, 100, 30, 0, 1, 100),
                  new C(20, 6, 0, 0, 0, 4, 100), true, 40);
        // Enemy attacking the player (isPlayer=false): the formula runs, no
        // stagger branch (that is player-only), so 1 dodge draw + 1 crit draw.
        run(7L, new C(11, 4, 0, 50, 0, 1, 100),
                new C(5, 0, 0, 0, 0, 1, 45), false, 20);
    }
}

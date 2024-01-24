package monkey;

import logic.game.GameSystem;

import java.util.ArrayList;

public class Ape extends BaseMonkey {

    public Ape(int maxHp, int atk, int def) {
        super(maxHp, atk, def);
    }

    @Override
    public void attack(BaseMonkey m) {
        int damage = Math.max(0, this.getAtk() - m.getDef());
        m.setHp(m.getHp() - damage);
    }

    public void attackAOE() {
        ArrayList<BaseMonkey> monkeys = GameSystem.getInstance().getMonkeyContainer();
        for (BaseMonkey m : monkeys) {
            this.attack(m);
        }
    }
}

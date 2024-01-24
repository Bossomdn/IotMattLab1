package monkey;

import static org.junit.internal.Classes.getClass;

public class BaseMonkey {
    private int maxHp;
    private int hp;
    private int atk;
    private int def;

    public BaseMonkey() {
        this(30, 20, 5);
    }

    public BaseMonkey(int maxHp, int atk, int def) {
        setMaxHp(maxHp);
        setAtk(atk);
        setHp(maxHp);
        setDef(def);
    }

    public void attack(BaseMonkey m) {
        int damage = Math.max(0, this.atk - m.def);
        m.hp = Math.max(0, m.hp - damage);
    }

    public String getType() {
        return getClass().getSimpleName();
    }

    public String toString() {
        return getType() + " hp=" + hp + " atk=" + atk + " def=" + def;
    }


    public int getMaxHp() {
        return maxHp;
    }

    public void setMaxHp(int maxHp) {
        this.maxHp = Math.max(0, maxHp);
        this.hp = Math.min(this.hp, maxHp);
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    public int getAtk() {
        return atk;
    }

    public void setAtk(int atk) {
        this.atk = Math.max(0, atk);
    }

    public int getDef() {
        return def;
    }

    public void setDef(int def) {
        this.def = Math.max(0, def);
    }
}

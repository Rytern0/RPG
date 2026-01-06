import java.util.Random;

abstract class Weapon {
    protected String name;
    protected double damage;
    protected int attackspeed;
    protected int range;
    protected int dispersion;

    public Weapon(String name, int damage,int attackspeed, int range, int dispersion) {
        this.name = name;
        this.damage = damage;
        this.attackspeed = attackspeed;
        this.range = range;
        this.dispersion = dispersion;
    }

    public int getDispersion() {
        return dispersion;
    }

    public int getRange() {
        return range;
    }

    public int getAttackspeed() {
        return attackspeed;
    }

    public int getDamage() {
        return (int)damage;
    }

    public void setDamage(double damage) {
        this.damage = damage;
    }

    public void setAttackspeed(int attackspeed) {
        this.attackspeed = attackspeed;
    }

    public int randDmg(double dis) {
        Random rand = new Random();
        int min = (int) (this.damage - this.damage * dis/100);
        int max = (int) (this.damage + this.damage * dis/100);
        return rand.nextInt((max - min) + 1) + min;
    }

}
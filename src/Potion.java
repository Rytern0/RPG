import java.util.Objects;

abstract class Potion {
    protected String name;
    protected int amount;
    protected String effect;

    public Potion(String name, int amount, String effect) {
        this.name = name;
        this.amount = amount;
        this.effect = effect;
    }

    public String getName() {
        return name;
    }

    public int getAmount() {
        return amount;
    }

    public String getEffect() {
        return effect;
    }

    public void usePotion(Character player) {
        if(Objects.equals(this.name, "Healing Potion") && this.amount > 0) {
            System.out.println("Použil jsi healing potion!");
            player.setHealth(player.getHealth() + 25);
            System.out.println("Tvé současné životy: " + player.getHealth() );
            this.amount -= 1;
        }
    }

}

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

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public void usePotion(Character player) {

        if(this.amount > 0) {

            player.setPotionIsUsed(true);

            switch (this.name) {
                case "Healing Potion":
                    System.out.println("\nPoužil jsi Healing Potion!");
                    if((player.getHealth() + 25) >= player.getMaxHealth()){
                        int realHeal = (int)(player.getMaxHealth() - player.getHealth());
                        System.out.println("Vyléčil jsi se o: " + realHeal + " životů");
                        player.setHealth((int)player.getMaxHealth());
                    }else{
                        System.out.println("Vyléčil jsi se o: " + 25 + " životů");
                        player.setHealth(player.getHealth() + 25);
                    }
                    System.out.println("Tvé současné životy: " + player.getHealth() );
                    this.amount -= 1;
                    break;
                case "Strength Potion":
                    System.out.println("\nPoužil jsi Strength Potion!");
                    player.getWeapon().setDamage(player.getWeapon().getDamage() + 10);
                    System.out.println("Současný damage tvé zbraně: " + player.getWeapon().getDamage());
                    this.amount -= 1;
                    player.howManyPotionUsed = 0;
                    break;
                case "Attack Speed Potion":
                    System.out.println("\nPoužil jsi Attack Speed Potion!");
                    player.getWeapon().setAttackspeed(player.getWeapon().getAttackspeed() + 10);
                    System.out.println("Současný attack speed tvé zbraně: " + player.getWeapon().getAttackspeed());
                    this.amount -= 1;
                    player.howManyPotionUsed = 0;
                    break;
            }
        }
    }

}

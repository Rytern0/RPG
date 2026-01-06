import java.util.Random;

abstract class Character {
    protected String name;
    protected int health;
    protected int maxHealth;
    protected double defense;
    protected String ability;
    protected Weapon weapon;
    protected double level;
    protected int Class;
    protected boolean abilityUsed;
    protected int howManyAbilityUsed;
    protected boolean canUseAbility = true;
    protected boolean whichCharacter;
    protected int howManyAbilitiesCanBeUsed;
    protected int whatDifficulty;
    protected boolean potionIsUsed = false;
    protected int howManyPotionUsed;
    protected boolean potionUsed = false;
    protected Potion [] Potions;
    protected int atkSpdPotionCounter = 0;
    protected int strengthPotionCounter = 0;
    protected String whatPotion = "";

    public Character(String name, int health,double defense,String ability,Weapon weapon,double level, int Class, boolean whichCharacter) {
        this.name = name;
        this.health = health;
        this.defense = defense;
        this.ability = ability;
        this.weapon = weapon;
        this.level = level;
        this.Class = Class;
        this.whichCharacter = whichCharacter;
    }



    public int randDef(){
        Random rand = new Random();
        int min = (int) (this.defense - this.defense * 0.1);
        int max = (int) (this.defense + this.defense * 0.1);
        return rand.nextInt((max - min) + 1) + min;
    }



    public void takeDamage(int amount, double randomDefense) {
            int effectiveDamage = amount - (int) randomDefense;
            if (effectiveDamage < 0){
                effectiveDamage = 0;
            }
            this.health -= effectiveDamage;
            if (this.health < 0) this.health = 0;
    }

    public int getCharacterClass() {
        return Class;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void setDefense(double defense) {
        this.defense = defense;
    }

    public double getDefense() {
        return defense;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public double getMaxHealth() {
        return maxHealth;
    }

    public boolean getwhichCharacter() {
        return whichCharacter;
    }

    public void setPotionIsUsed(boolean potionUsed) {
        this.potionIsUsed = potionUsed;
    }

    public void setPotions(Potion [] potions) {
        this.Potions = potions;
    }

    public void setwhatPotion(String whatPotion) {
        this.whatPotion = whatPotion;
    }

    public void Introduce(){
        System.out.println("\nTvá postava:\n" + "Jméno: " + this.name + "\n" + "Class: " + this.getClass().getSimpleName() + "\n" + "Životy: " + this.health + "\n" + "Obrana: " + (int)this.defense  + "\n" + "Ability: " + this.ability + "\n" + "\n" + "Zbraň: " + this.weapon.name + "\n" + "% Rozptylu zbraně: " + this.weapon.getDispersion() + "\n" + "Průměrný damage: " + (int)this.weapon.damage + "\n" + "Rychlost zbraně: " + this.weapon.attackspeed + "\n" + "Vzdálenost zbraně: " + this.weapon.range + "\n" + "Level: " + this.level + "\n");
    }



    public void IntroduceCharacters(Character enemy){
        System.out.println();
        System.out.printf("%-35s%-35s%n","Tvá postava:", "Nepřítel:");
        System.out.printf("%-35s%-35s%n", "Jméno: " + this.name, "Jméno: " + enemy.name);
        System.out.printf("%-35s%-35s%n", "Class: " + this.getClass().getSimpleName(), "Class: " + enemy.getClass().getSimpleName());
        System.out.printf("%-35s%-35s%n", "Životy: " + this.health, "Životy: " + enemy.health);
        System.out.printf("%-35s%-35s%n", "Obrana: " + (int)this.defense, "Obrana: " + (int)enemy.defense);
        System.out.printf("%-35s%-35s%n", "Ability: " + this.ability, "Ability: " + enemy.ability);
        for (Potion p : this.Potions) {
            if (p != null && p.getAmount() > 0) {
                System.out.printf("%-35s%-35s%n", "Potion: " + p.getName() + " " + p.getAmount() + "x", "Potion: " + "X");
            }
        }
        System.out.printf("%-35s%-35s%n", "Level: " + this.level, "Obtížnost: " + (int)enemy.level);
        System.out.println();
        System.out.printf("%-35s%-35s%n", "Zbraň: " + this.weapon.name, "Zbraň: " + enemy.weapon.name);
        System.out.printf("%-35s%-35s%n", "% Rozptylu zbraně: " + this.weapon.getDispersion(), "% Rozptylu zbraně: " +  enemy.weapon.getDispersion());
        System.out.printf("%-35s%-35s%n", "Průměrný damage: " + (int)this.weapon.damage, "Průměrný damage: " + (int)enemy.weapon.damage);
        System.out.printf("%-35s%-35s%n", "Rychlost zbraně: " + this.weapon.attackspeed, "Rychlost zbraně: " + enemy.weapon.attackspeed);
        System.out.printf("%-35s%-35s%n", "Vzdálenost zbraně: " + this.weapon.range, "Vzdálenost zbraně: " + enemy.weapon.range);
    }



    public void attack(Character enemy, boolean whichCharacter) {

        int damage;
        int defense;
        int effectiveDamage;
        int lifeSteal;
        boolean atkSpdPotionWasUsedOnce = false;

        int numberOfAttacks = findingNumberOfAttacks(enemy, true);

        for (int i = 0; i < numberOfAttacks; i++) {

            int willDodge = chanceToDodge(enemy);

            if (willDodge != 0) {
                damage = this.getWeapon().randDmg(this.getWeapon().getDispersion());
                defense = enemy.randDef();
                enemy.takeDamage(damage, defense);
                effectiveDamage = damage - defense;

                if (this.whatDifficulty == 1) {
                    lifeSteal = (damage / 8);
                } else if (this.whatDifficulty == 2) {
                    lifeSteal = (damage / 7);
                } else {
                    lifeSteal = (damage / 6);
                }

                if (effectiveDamage < 0) effectiveDamage = 0;

                if (whichCharacter) {
                    System.out.println("\nZaútočil jsi za: " + damage + " damage");
                    System.out.println("Nepřítel zablokoval: " + defense + " damage");
                    System.out.println("Způsobil jsi: " + effectiveDamage + " damage");

                    if (abilityUsed && getCharacterClass() == 2) Burning(enemy);

                    if(getCharacterClass() == 4){
                        if((this.getHealth() + lifeSteal) >= this.getMaxHealth()){
                            int realHeal = (int)(this.getMaxHealth() - this.getHealth());
                            System.out.println("Vyléčil jsi se o: " + realHeal + " životů");
                            setHealth((int)this.getMaxHealth()); }else{ System.out.println("Vyléčil jsi se o: " + lifeSteal + " životů");
                            setHealth(this.getHealth() + lifeSteal);
                        }
                    }

                    System.out.println("Současné životy nepřítele: " + enemy.getHealth());

                } else {
                    System.out.println("\nNepřítel zaútočil za: " + damage + " damage");
                    System.out.println("Zablokoval jsi: " + defense + " damage");
                    System.out.println("Nepřítel způsobil: " + effectiveDamage + " damage");
                    System.out.println("Tvé současné životy: " + enemy.getHealth());
                }

            } else {
                if (whichCharacter) {
                    System.out.println("\nNepřítel uhnul");
                } else {
                    System.out.println("\nUhnul jsi");
                }
            }

            if (enemy.abilityUsed && enemy.getCharacterClass() == 1) {
                enemy.howManyAbilityUsed++;
                if (enemy.howManyAbilityUsed == 3) {
                    System.out.println("\nAbilita Zocelení ty právě skončila!\nTvá defense se vrátí na původní hodnotu!");
                    enemy.warriorAbility(false);
                }
            }

            switch (getCharacterClass()){
                case 2: if(this.abilityUsed){
                    this.howManyAbilityUsed++;
                    if(this.howManyAbilityUsed == 3){
                        System.out.println("\nNepřítel už není zapálen!");
                    }
                } break;
                case 3: if(this.abilityUsed){
                    this.howManyAbilityUsed++;
                    if(this.howManyAbilityUsed == this.howManyAbilitiesCanBeUsed){
                        System.out.println("\nNepřítel už si tě všiml!");
                        this.getWeapon().setDamage((weapon.damage/2));
                    }
                } break;
                case 6: if(this.abilityUsed){
                    this.howManyAbilityUsed++;
                    if(this.howManyAbilityUsed == 3){
                        System.out.println("\nAbilita Rage ty právě skončila!\nTvůj damage a defense se vrátí na původní hodnotu!");
                        this.berserkAbility(false); }
                } break;
            }

            if (potionIsUsed) {

                switch (whatPotion) {
                        case "Attack Speed Potion":

                            if(!atkSpdPotionWasUsedOnce){
                                atkSpdPotionCounter++;
                                atkSpdPotionWasUsedOnce = true;
                            }

                            if (atkSpdPotionCounter >= 3) {
                                this.getWeapon().setAttackspeed(this.getWeapon().getAttackspeed() - 10);

                                int position = getPosition();

                                this.Potions[position].setAmount(this.Potions[position].getAmount() - 1);

                                atkSpdPotionCounter = 0;
                                potionIsUsed = false;
                                potionUsed = true;

                            }
                            break;

                        case "Strength Potion":
                            strengthPotionCounter++;

                            if (strengthPotionCounter >= 3) {
                                this.getWeapon().setDamage(this.getWeapon().getDamage() - 10);

                                int position = getPosition();

                                this.Potions[position].setAmount(this.Potions[position].getAmount() - 1);
                                strengthPotionCounter = 0;
                                potionIsUsed = false;
                                potionUsed = true;

                                System.out.println("\nVypršel ti Strength Potion!");
                                System.out.println("Současný damage tvé zbraně: " + this.getWeapon().getDamage());
                            }
                            break;
                    }

            }
        }

        if(potionUsed){
            if(whatPotion.equals("Attack Speed Potion")){
                System.out.println("\nVypršel ti Attack Speed Potion!");
                System.out.println("Současný attack speed tvé zbraně: " + this.getWeapon().getAttackspeed());
            }
        }

    }



    private int getPosition(){

        int position = - 1;

        for (int z = 0; z < this.Potions.length; z++) {
            Potion potion = this.Potions[z];
            if (potion != null && potion.getName().equals(whatPotion)) {
                position = z;
                break;
            }
        }

        return position;
    }



    public void ability(Character enemy) {

        switch (this.getCharacterClass()) {

            case 1: System.out.println("\nPoužil jsi abilitu Zocelení!\nTvá defense zvedne o 10!");
                    warriorAbility(true);
                    break;
            case 2: System.out.println("\nPoužil jsi abilitu Fireball!\nStříliš ohnivou kouli na nepřitele!");
                    mageAbility(enemy);
                    break;
            case 3: System.out.println("\nPoužil jsi abilitu BackStab!\nTvůj další útok/y bude mít 2x damage!");
                    assassinAbility(enemy);
                    break;
            case 5: System.out.println("\nPoužil jsi abilitu Quick Shot!\nVystřelíš dva rychlé a přesné šípy!");
                    scoutAbility(enemy);
                    break;
            case 6: System.out.println("\nPoužil jsi abilitu Rage!\nZvýší se ti damage o 50%, ale defense se zmenší o 50% !");
                    berserkAbility(true);
                    break;
        }


    }



    void warriorAbility(boolean upOrDown){

        if(upOrDown){
            setDefense(getDefense() + 10);
            System.out.println("Tvá defense: " + (int)getDefense());
            abilityUsed = true;
            canUseAbility = false;
            howManyAbilityUsed = 0;
        }else{
            setDefense(getDefense() - 10);
            System.out.println("Tvá defense: " + (int)getDefense());
        }

    }



    private void mageAbility(Character enemy){

        int damage = this.getWeapon().randDmg(0);
        enemy.takeDamage(damage,0);
        System.out.println("\nZpůsobil jsi ohnivou koulí: " + damage + " damage");
        Random rand = new Random();
        int chanceToBurn = rand.nextInt(3);
        if(chanceToBurn == 0){
            System.out.println("Zapálil jsi nepřítele!");
            abilityUsed = true;
            howManyAbilityUsed = 0;
        }
        canUseAbility = false;
        System.out.println("Současné životy nepřítele: " + enemy.getHealth());
    }



    private void assassinAbility(Character enemy){

        int damage = this.getWeapon().randDmg(this.getWeapon().getDispersion());
        howManyAbilitiesCanBeUsed = findingNumberOfAttacks(enemy,false);
        this.getWeapon().setDamage((damage * 2));
        abilityUsed = true;
        canUseAbility = false;
        howManyAbilityUsed = 0;
    }



    private void scoutAbility(Character enemy){

        for(int i = 0; i < 2; i++){
            int damage = (this.getWeapon().getDamage());
            enemy.takeDamage(damage,0);
            System.out.println("\n" + (i + 1) + ". šípem jsi způsobil: " + damage + " damage");
            System.out.println("Současné životy nepřítele: " + enemy.getHealth());
        }
        abilityUsed = true;
        canUseAbility = false;
    }



    void berserkAbility(boolean upOrDown){

        if(upOrDown){
            this.getWeapon().setDamage(this.getWeapon().getDamage() * 1.5);
            setDefense(getDefense() * 0.75);
            System.out.println("Tvůj damage: " + this.getWeapon().getDamage());
            System.out.println("Tvá defense: " + (int)getDefense());
            abilityUsed = true;
            canUseAbility = false;
            howManyAbilityUsed = 0;
        }else{
            this.getWeapon().setDamage(this.getWeapon().getDamage() / 1.5);
            setDefense(getDefense() / 0.75);
            System.out.println("Tvůj damage: " + this.getWeapon().getDamage());
            System.out.println("Tvá defense: " + (int)(getDefense()));
        }

    }



    private int chanceToDodge(Character enemy){

        Random rand = new Random();
        int dodgeChance;

        double chanceCalculator = this.level - enemy.level;

        if(enemy.getCharacterClass() == 3){
            dodgeChance = rand.nextInt(4);
            if(dodgeChance == 0){
                return 0;
            }else{
                return 1;
            }
        }

        if(chanceCalculator < 0){
            dodgeChance = rand.nextInt(10);
        }else if(chanceCalculator > 0){
            dodgeChance = rand.nextInt(5);
        } else{
            dodgeChance = rand.nextInt(7);
        }

        return dodgeChance;
    }



    private int findingNumberOfAttacks(Character enemy, boolean WantToKnowWhoStarts){

        int mySpeed = this.getWeapon().getAttackspeed();
        int enemySpeed = enemy.getWeapon().getAttackspeed();

        int numberOfAttacks = 1;
        int i = 1;

        while (mySpeed >= enemySpeed * (i + 1)) {
            numberOfAttacks++;
            i++;
        }

        if(numberOfAttacks != 1) {
            if (whichCharacter && WantToKnowWhoStarts) {
                System.out.println("\nMáš zbraň " + numberOfAttacks + "x rychlejší než tvůj nepřítel, útočíš " + numberOfAttacks + "x !");
            } else if (!whichCharacter && WantToKnowWhoStarts) {
                System.out.println("\nNepřítel má " + numberOfAttacks + "x rychlejší zbraň než ty, útočí " + numberOfAttacks + "x !");
            }
        }



        return numberOfAttacks;
    }



    private void Burning(Character enemy){
        int burnDamage = (int)(enemy.getMaxHealth() * 0.1);
        enemy.takeDamage(burnDamage, 0);
        System.out.println("Zapálením jsi způsobil: " + burnDamage + " damage");
    }

}
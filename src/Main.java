import java.util.Random;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        Scanner moznost = new Scanner(System.in);
        boolean newGame = true;

        System.out.print("Vyber si své jméno >>>");
        String pName = moznost.next();

        while (newGame) {

            int playerClass = 0;

            do {
                try {
                    System.out.print("\nVítej ve výborné RPG hře! " + pName + "!\nVyber si svoji classu:\n1. Warrior\n2. Mage\n3. Assassin\n4. Demon hunter\n5. Scout\n6. Berserk\n>>>");
                    playerClass = moznost.nextInt();
                    if (playerClass < 1 || playerClass > 6) {
                        System.out.print("\nNeplatná classa, vyber znovu");
                    }
                } catch (Exception e) {
                    System.out.print("\nNeplatná classa, vyber znovu");
                    moznost.next();
                }
            } while (playerClass < 1 || playerClass > 6);


            Character player;
            player = switch (playerClass) {
                case 2 -> new Mage(pName);
                case 3 -> new Assassin(pName);
                case 4 -> new DemonHunter(pName);
                case 5 -> new Scout(pName);
                case 6 -> new Berserk(pName);
                default -> new Warrior(pName);
            };


            player.setMaxHealth(player.getHealth());

            player.setPotion(new HealingPotion(1));

            player.Introduce();


            int difficulty = 0;

            do {
                try {
                    System.out.print("\nVyber si obtížnost hry:\n1. Easy\n2. Normal\n3. Hard\n>>>");
                    difficulty = moznost.nextInt();
                    if (difficulty < 1 || difficulty > 3) {
                        System.out.println("\nNeplatná obtížnost!");
                    }
                } catch (Exception e) {
                    System.out.println("\nNeplatná obtížnost!");
                    moznost.next();
                }
            } while (difficulty < 1 || difficulty > 3);

            player.whatDifficulty = difficulty;

            double difficultyStats;

            difficultyStats = switch (difficulty) {
                case 1 -> 0.8;
                case 2 -> 1;
                case 3 -> 1.25;
                default -> 0;
            };

            game(player, difficultyStats);

            int wantNewGame = 0;

            do {
                try {
                    System.out.print("\nChceš začít novou hru?\n1. Ano\n2. Ne\n>>>");
                    wantNewGame = moznost.nextInt();
                    if (wantNewGame < 1 || wantNewGame > 2) {
                        System.out.println("\nNeplatná odpověď");
                        wantNewGame = 0;
                    }
                } catch (Exception e) {
                    System.out.println("\nNeplatná odpověď");
                    moznost.next();
                }
            } while (wantNewGame < 1 || wantNewGame > 2);

            if (wantNewGame == 1) {
                System.out.println("\nNová hra začíná za:");
                Thread.sleep(1000);
                System.out.println("3...");
                Thread.sleep(1000);
                System.out.println("2...");
                Thread.sleep(1000);
                System.out.println("1...");
                Thread.sleep(1000);
            } else {
                System.out.println("\nNashledanou příště!!!");
                newGame = false;
            }
        }
    }


    public static void game(Character player, double difficultyStats) {

        Character[] enemies = new Character[5];
        enemies[0] = new Orc(difficultyStats, 1);
        enemies[1] = new Skeleton(difficultyStats, 1);
        enemies[2] = new ShadowAssassin(difficultyStats, 1);
        enemies[3] = new Vampire(difficultyStats, 1);
        enemies[4] = new DarkMage(difficultyStats, 1);

        int enemyNumber = 0;

        while (enemyNumber < enemies.length && player.getHealth() > 0) {

            Character enemy = enemies[enemyNumber];
            enemy.setMaxHealth(enemy.getHealth());

            System.out.println("\nPotkáváš svého " + (enemyNumber + 1) + ". nepřítele a je to " + enemy.name + "!");
            player.IntroduceCharacters(enemy);

            boolean playerTurn = decideWhoStarts(player, enemy);

            while (player.getHealth() > 0 && enemy.getHealth() > 0) {
                if (playerTurn) {
                    playerAction(player, enemy);
                } else {
                    enemyAction(enemy, player);
                }

                if (enemy.getHealth() <= 0) {
                    System.out.println("\nZabil jsi " + (enemyNumber + 1) + ". nepřítele!");
                    enemyNumber++;
                    if(player.howManyAbilityUsed < 3 && player.getCharacterClass() == 1) {
                        System.out.println("\nAbilita Zocelení ti právě skončila!\nTvá defense se vrátí na původní hodnotu!");
                        player.warriorAbility(false);
                        player.howManyAbilityUsed = 0;
                    }
                    if(player.howManyAbilityUsed < 3 && player.getCharacterClass() == 6) {
                        System.out.println("\nAbilita Rage ti právě skončila!\nTvůj damage a defense se vrátí na původní hodnotu!");
                        player.berserkAbility(false);
                        player.howManyAbilityUsed = 0;
                    }
                    if (!player.canUseAbility && player.getCharacterClass() != 4 && enemyNumber < enemies.length) {
                        player.canUseAbility = true;
                        System.out.println("\nMůžeš znovu použít ability!");
                    }else if(player.getCharacterClass() != 4 && enemyNumber < enemies.length){
                        System.out.println("\nNa tohoto nepřítele jsi nepoužil svou ability!");
                    }
                }

                if (player.getHealth() <= 0) {
                    System.out.println("\nNepřítel tě zabil!");
                    break;
                }

                playerTurn = !playerTurn;

            }
        }

        if (player.getHealth() > 0) {
            System.out.println("\nVyhrál jsi!");
        } else {
            System.out.println("\nZemřel jsi!");
        }
    }





    public static void playerAction(Character player, Character enemy){

        Scanner mySc = new Scanner(System.in);

        int pAction = 0;


        do{
            try{
                System.out.println("\nCo budeš dělat?\n1. Útok");
                if(player.canUseAbility && player.getCharacterClass() != 4) {
                    System.out.println("2. Ability");
                }
                if(player.getPotion().getAmount() > 0) {
                    System.out.println("3. Potion");
                }
                System.out.print(">>>");
                pAction = mySc.nextInt();
                if(pAction == 2 && !player.canUseAbility){
                    pAction = 0;
                }
                if (pAction < 1 || pAction > 6) {
                    System.out.println("\nNeplatná odpověď");
                    pAction = 0;
                }
            }
            catch(Exception e) {
                System.out.print("\nNeplatná akce ");
                mySc.next();
            }

        }while(pAction < 1 || pAction > 6);

        if(player.getHealth() > 0) {

                switch (pAction) {
                    case 1:
                        player.attack(enemy, player.getwhichCharacter());
                        break;
                    case 2:
                        player.ability(enemy);
                        break;
                    case 3:
                        player.getPotion().usePotion(player);
                        break;
                }
        }

    }


    public static void enemyAction(Character enemy,Character player){

        enemy.attack(player, enemy.whichCharacter);

    }


    public static boolean decideWhoStarts(Character player, Character enemy){
        boolean playerTurn;
        double playerRange = player.getWeapon().getRange();
        double enemyRange = enemy.getWeapon().getRange();
        String startingCharacter;

        if (playerRange > enemyRange) {
            System.out.println("\nMáš větší range zbraně, takže začínáš první!");
            playerTurn = true;
        } else if (playerRange < enemyRange) {
            System.out.println("\nNepřítel má větší range zbraně, takže začíná první!");
            playerTurn = false;
        } else {
            Random rand = new Random();
            playerTurn = rand.nextBoolean();
            if (playerTurn) {
                startingCharacter = "Hráč";
            }else{
                startingCharacter = "Nepřítel";
            }
            System.out.println("\nMáte stejný range zbraně, náhodně se rozhodlo, že začne " + startingCharacter + "!");
        }
        return playerTurn;
    }
}





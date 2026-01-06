import java.util.Random;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {

    public static boolean endGame = false;
    public static int enemyNumber;
    public static boolean keyFound = false;
    public static String mapName;
    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String MAGENTA = "\u001B[35m";
    public static final String GRAY = "\u001B[37m";
    public static final String BROWN = "\u001B[33m";
    public static final String BLUE = "\u001B[36m";
    public static final String BLACK = "\u001B[30m";
    public static String[] fileName = { "map3.txt", "map2.txt", "map3.txt"};;
    public static int whatFileName = 0;
    public static char[][] map;
    public static boolean hasPotion =  false;
    public static int howManyObjectivesCollected = 0;
    public static boolean bossDefeated = false;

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

            player.Introduce();

            mapName = fileName[whatFileName];
            map = LoadMap(fileName[whatFileName]);
            if(map == null) {
                break;
            }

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

            player.setPotions(new Potion[3]);

            Game(player, difficultyStats);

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

    public static void Game(Character player, double difficultyStats) {

        Scanner mySc = new Scanner(System.in);

        Character[] enemies = new Character[12];
        enemies[0] = new Orc(difficultyStats, 1);
        enemies[1] = new Skeleton(difficultyStats, 1);
        enemies[2] = new ShadowAssassin(difficultyStats, 1);
        enemies[3] = new Vampire(difficultyStats, 1);
        enemies[4] = new DarkMage(difficultyStats, 2);
        enemies[5] = new ZombieKnight(difficultyStats, 2);
        enemies[6] = new Orc(difficultyStats, 1);
        enemies[7] = new Skeleton(difficultyStats, 1);
        enemies[8] = new ShadowAssassin(difficultyStats, 1);
        enemies[9] = new Vampire(difficultyStats, 1);
        enemies[10] = new DarkMage(difficultyStats, 2);
        enemies[11] = new ZombieKnight(difficultyStats, 2);

        for (int i = enemies.length - 1; i > 0; i--) {
            int j = (int)(Math.random() * (i + 1));
            Character temp = enemies[i];
            enemies[i] = enemies[j];
            enemies[j] = temp;
        }

        enemyNumber = 0;

        int pX = 1;
        int pY = 1;

        System.out.println();

        while (!endGame) {
                if(player.getHealth() > 0) {
                    ShowMap();

                    System.out.println("\n----------------------------------------------------------------------");
                    System.out.println("\nKam se chceš pohnout?");
                    System.out.println("\n8: Nahoru , 4: Doleva , 6: Doprava , 2: Dolu");

                    int volba = 0;
                    boolean isNumber = false;
                    while (!isNumber) {
                        System.out.print(">>>");

                        if (mySc.hasNextInt()) {
                            volba = mySc.nextInt();
                            if (volba == 2 || volba == 4 || volba == 6 || volba == 8) {
                                isNumber = true;
                            } else {
                                System.out.println("\nNeplatná volba\n");
                            }
                        } else {
                            System.out.println("\nTo není číslo\n");
                            mySc.next();
                        }
                    }

                    switch (volba) {
                        case 2:
                            if (CheckBorders(pX, pY, 2, player, enemies)) {
                                map[pY][pX] = '0';
                                pY++;
                                map[pY][pX] = 'P';
                            }
                            break;
                        case 4:
                            if (CheckBorders(pX, pY, 4, player, enemies)) {
                                map[pY][pX] = '0';
                                pX--;
                                map[pY][pX] = 'P';
                            }
                            break;
                        case 6:
                            if (CheckBorders(pX, pY, 6, player, enemies)) {
                                map[pY][pX] = '0';
                                pX++;
                                map[pY][pX] = 'P';
                            }
                            break;
                        case 8:
                            if (CheckBorders(pX, pY, 8, player, enemies)) {
                                map[pY][pX] = '0';
                                pY--;
                                map[pY][pX] = 'P';
                            }
                            break;
                    }

            }else{
                    endGame = true;
                }
        }

        if(player.getHealth() == 0) {
            System.out.println(RED + "\nNeskláněj hlavu dolu!\nPříště určitě vyhraješ!\nZkus to znovu a uvidíš!" + RESET);
        }else if (bossDefeated){
            System.out.println(GREEN + "\nSuper!\nDohrál jsi tuto výbornou RPG hru!\nGratuluji!!!" + RESET);
        }else{
            System.out.println(RED + "\nNevadí!\nBoss je vždycky nejtěžší ne?\nPříště určitě vyhraješ!\nZkus to znovu a uvidíš!" + RESET);
        }


    }



    public static void Fight(Character player, Character[] enemies) {

        Character enemy = enemies[enemyNumber];
        enemy.setMaxHealth(enemy.getHealth());

        System.out.println("\nPotkáváš svého " + (enemyNumber + 1) + ". nepřítele a je to " + enemy.name + "!");
        player.IntroduceCharacters(enemy);

        boolean playerTurn = DecideWhoStarts(player, enemy);

        while (player.getHealth() > 0 && enemy.getHealth() > 0) {
            if (playerTurn) {
                PlayerAction(player, enemy);
            } else {
                EnemyAction(enemy, player);
            }

            if (enemy.getHealth() <= 0) {
                System.out.println("\nZabil jsi " + (enemyNumber + 1) + ". nepřítele!");

                if((mapName.equals("map1.txt") || mapName.equals("map2.txt")) && howManyObjectivesCollected == 6 && !keyFound){
                    keyFound = true;
                    System.out.println(GREEN + "\nNašel jsi klíč u nepřítele!" + RESET);
                }

                enemyNumber++;

                if(player.howManyAbilityUsed < 3 && player.howManyAbilityUsed != 0 && player.getCharacterClass() == 1) {
                    System.out.println("\nAbilita Zocelení ti právě skončila!\nTvá defense se vrátí na původní hodnotu!");
                    player.warriorAbility(false);
                    player.howManyAbilityUsed = 0;
                }
                if(player.howManyAbilityUsed < 3 && player.howManyAbilityUsed != 0 && player.getCharacterClass() == 6) {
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
            }

            playerTurn = !playerTurn;

        }

    }



    public static void PlayerAction(Character player, Character enemy) {

        Scanner mySc = new Scanner(System.in);
        int pAction = 0;

        do {
            try {
                System.out.println("\n----------------------------------------------------------------------");
                System.out.println("\nCo budeš dělat?\n1. Útok");

                if (player.canUseAbility && player.getCharacterClass() != 4) {
                    System.out.println("2. Ability");
                }

                for (Potion p : player.Potions) {
                    if (p != null && p.getAmount() > 0) {
                        hasPotion = true;
                        break;
                    }else{
                        hasPotion = false;
                    }
                }

                if (hasPotion && player.getCharacterClass() != 4) {
                    System.out.println("3. Potion");
                } else if (hasPotion) {
                    System.out.println("2. Potion");
                }

                System.out.print(">>>");
                pAction = mySc.nextInt();

                if ((pAction == 2 && !player.canUseAbility) || (pAction == 3 && !hasPotion)) {
                    pAction = 0;
                }

                if (player.getCharacterClass() == 4 && pAction == 3) {
                    pAction = 0;
                }

                if (player.getCharacterClass() == 4 && pAction == 2) {
                    if (hasPotion) pAction = 3;
                    else pAction = 0;
                }

                if (pAction < 1 || pAction > 3) {
                    System.out.println("\nNeplatná odpověď");
                    pAction = 0;
                }

            } catch (Exception e) {
                System.out.print("\nNeplatná akce ");
                mySc.next();
            }

        } while (pAction < 1 || pAction > 3);

        if (player.getHealth() > 0) {
            switch (pAction) {
                case 1:
                    player.attack(enemy, player.getwhichCharacter());
                    break;
                case 2:
                    player.ability(enemy);
                    break;
                case 3:
                    DrinkPotion(player);
                    break;
            }
        }
    }


    public static void DrinkPotion(Character player){

        Scanner mySc = new Scanner(System.in);

        System.out.println("\nVyber potion, který chceš použít:");
        for (int i = 0; i < player.Potions.length; i++) {
            Potion p = player.Potions[i];
            if (p != null && p.getAmount() > 0) {
                System.out.println((i + 1) + ". " + p.getName() + " " + p.getAmount() + "x");
            }
        }

        int chosenPotion;
        boolean validChoice = false;

        while (!validChoice) {
            System.out.print(">>>");
            chosenPotion = mySc.nextInt();

            if (chosenPotion >= 1 && chosenPotion <= player.Potions.length) {
                Potion p = player.Potions[chosenPotion - 1];
                player.setwhatPotion(p.getName());
                if (p.getAmount() > 0) {
                    if (p.getName().equals("Healing Potion") && player.getHealth() == (int) player.getMaxHealth()) {
                        System.out.println(RED + "\nMáš plné životy, nemůžeš se healnout!\n" + RESET);
                        break;
                    } else {
                        p.usePotion(player);
                        validChoice = true;
                    }
                } else {
                    System.out.println("Slot je prázdný, zvol jiný potion.");
                }
            } else {
                System.out.println("Neplatná volba, zadej číslo z nabídky.");
            }
        }
    }




    public static void EnemyAction(Character enemy, Character player){

        enemy.attack(player, enemy.whichCharacter);

    }



    public static boolean DecideWhoStarts(Character player, Character enemy){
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



    public static void ChoosePotion(Character player) {

        Scanner moznost = new Scanner(System.in);
        int whatPotion = 0;

        do {
            try {
                System.out.print("\nVyber si potion:\n1. Healing\n2. Strength\n3. Attack speed\n>>>");
                whatPotion = moznost.nextInt();
                if (whatPotion < 1 || whatPotion > 3) {
                    System.out.println("\nNeplatný potion!");
                }
            } catch (Exception e) {
                System.out.println("\nNeplatný potion!");
                moznost.next();
            }
        } while (whatPotion < 1 || whatPotion > 3);

        String potionName = switch (whatPotion) {
            case 1 -> "Healing Potion";
            case 2 -> "Strength Potion";
            default -> "Attack Speed Potion";
        };

        int potionI = -1;
        for (int i = 0; i < player.Potions.length; i++) {
            Potion potion = player.Potions[i];
            if (potion != null && potion.getName().equals(potionName)) {
                potionI = i;
                break;
            }
        }

        if (potionI != -1) {
            player.Potions[potionI].setAmount(
                    player.Potions[potionI].getAmount() + 1
            );
            return;
        }

        for (int i = 0; i < player.Potions.length; i++) {
            if (player.Potions[i] == null) {
                switch (whatPotion) {
                    case 1 -> player.Potions[i] = new HealingPotion(1);
                    case 2 -> player.Potions[i] = new StrengthPotion(1);
                    case 3 -> player.Potions[i] = new AttackSpeedPotion(1);
                }
                return;
            }
        }

    }



    public static char[][] LoadMap(String fileName) {
        try {

            int size = 17;

            char[][] map = new char[size][size];

            Scanner sc = new Scanner(new File(fileName));
            int row = 0;

            while (sc.hasNextLine() && row < size) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\s+");

                for (int col = 0; col < size && col < parts.length; col++) {
                    map[row][col] = parts[col].charAt(0);
                }

                row++;
            }

            sc.close();
            return map;

        } catch (FileNotFoundException e) {
            System.out.println("Soubor nenalezen: " + fileName);
            return null;
        }
    }



    public static void ShowMap() {

        for (int i = 0; i < map.length; i++) {
            for (int j = 0; j < map[i].length; j++) {

                if (map[i][j] == 'C' && keyFound) {
                    map[i][j] = '0';
                }

                char c = map[i][j];

                String color = switch (c) {
                    case 'P' -> GREEN;
                    case 'E', 'B' -> RED;
                    case '?' -> BLUE;
                    case '#' -> BROWN;
                    case '0' -> GRAY;
                    case 'S' -> MAGENTA;
                    case '!' -> BLACK;
                    default -> RESET;
                };

                System.out.print(color + c + RESET + " ");
            }
            System.out.println();
        }
    }



    public static boolean CheckBorders(int pX, int pY, int volba, Character player, Character[] enemies) {

        Scanner moznost = new Scanner(System.in);

        boolean canMove = true;

        Random rand = new Random();

        if(volba == 2) pY++;
        if(volba == 8) pY--;
        if(volba == 4) pX--;
        if(volba == 6) pX++;

        if (map[pY][pX] == '!') {
            System.out.println(RED + "\nNemůžeš jít za mapu!\n" + RESET);
            canMove = false;
        }
        if (map[pY][pX] == '#') {
            System.out.println(RED + "\nNemůžeš jít do překážky!\n" + RESET);
            canMove = false;
        }
        if (map[pY][pX] == 'C') {
            System.out.println(RED + "\nNemůžeš jít do mříží!\n" + RESET);
            canMove = false;
        }
        if (map[pY][pX] == 'E') {
            howManyObjectivesCollected++;
            Fight(player, enemies);
        }
        if (map[pY][pX] == 'B') {
            System.out.print("\nVypočítej determinant matice:\n" +
                    "|  7  -2   5 |\n" +
                    "|  3   0  -4 |\n" +
                    "| -1   6   2 |\n" +
                    "= ?\n" +
                    ">>>");
            try {
                int answer = moznost.nextInt();
                endGame = true;
                if (answer == 262) {
                    bossDefeated = true;
                }
            }catch (Exception e){
                moznost.next();
                endGame = true;
            }
        }

        if (map[pY][pX] == '?') {
            howManyObjectivesCollected++;
            int randomNumber = rand.nextInt(10) + 1;

            if(!keyFound){
                if(randomNumber <= 5){
                    keyFound = true;
                    System.out.println(GREEN + "\nNašel jsi klíč!" + RESET);
                } else if (randomNumber <= 8){
                    System.out.println(GREEN + "\nNašel jsi bednu s lektvary!" + RESET);
                    ChoosePotion(player);
                } else {
                    Fight(player, enemies);
                }
            } else if(randomNumber <= 5){
                System.out.println(GREEN + "\nNašel jsi bednu s lektvary!" + RESET);
                ChoosePotion(player);
            } else {
                Fight(player, enemies);
            }
        }

        if (map[pY][pX] == 'S') {
            whatFileName++;
            mapName = fileName[whatFileName];
            map = LoadMap(fileName[whatFileName]);
            System.out.println(GREEN + "\n>>> Objevil jsi " + (whatFileName + 1) + ". patro! <<<\n" + RESET);
            keyFound = false;
            howManyObjectivesCollected = 0;
        }


        return canMove;
    }

}






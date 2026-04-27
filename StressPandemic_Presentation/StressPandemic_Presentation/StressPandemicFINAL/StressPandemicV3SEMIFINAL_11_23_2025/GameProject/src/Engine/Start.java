package Engine;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import Characters.Character;
import Characters.Miguel;
import Enemies.Enemy;
import Enemies.Minion;
public class Start {
    private Scanner sc = new Scanner(System.in);
    private Random rand = new Random();
    private DecimalFormat df = new DecimalFormat("##,##0.00");


    private ArrayList<Character> party;
    protected boolean exitGame = false;
    private int currentFighterIndex = 0; // << Added this to keep track of who's active in battle

    public Start() {
        party = new ArrayList<>();
        party.add(new Miguel());
        // Later unlockable characters:
        // party.add(new Miles());
        // party.add(new Paul());
    
    }

    public ArrayList<Character> getParty() {
        return party;
    }

    public Character getCurrentCharacter() {
        return party.get(currentFighterIndex);
    }

    // -------------------
    // Main Exploration Menu
    // -------------------
    
    // -------------------
    // Exploration
    // -------------------
    public void explore() {
        System.out.println("\nYou venture into the area...");

        int chance = rand.nextInt(100);
        if (chance < 60) { // 60% chance encounter
            Enemy enemy = new Minion();
            System.out.println("A wild " + enemy.getName() + " appeared!");
            boolean won = Battle(enemy);

            if (won) {
                System.out.println("You survived this encounter.");
            } else {
                System.out.println("You were defeated...");
                exitGame = true;
            }
        } else {
            System.out.println("You found nothing interesting. It’s peaceful here...");
        }

        System.out.println("\n");
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║                     WORLD                            ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("║  [1] Continue Exploring                              ║");
            System.out.println("║  [2] Return to Main Menu                             ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
        
            int next = -1;
            boolean validNext = false;

            while(!validNext){
                try{
                    System.out.print(" > Choose an option: ");
                    next = sc.nextInt();

                    if(next != 1 && next != 2){
                        System.out.println("Invalid Option! Try again!");
                        validNext = false;
                    }else {
                        validNext = true;
                    }
                }catch(Exception e){
                    System.out.println("Invalid Option! Try again!");
                    sc.next();
                }
            }

            if(next == 1){
                explore();;
            }


            /* 
            int next = -1;
        try {
            next = Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            next = 2;
        }
        if (next == 1) explore();
        */
    }

    // -------------------
    // Battle System
    // -------------------
    public boolean Battle(Enemy enemy) {
        System.out.println("\n");
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║                    BATTLE START                      ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("   Enemy: " + enemy.getName() + "                             ");
            System.out.println("╚══════════════════════════════════════════════════════╝");

        boolean battleOngoing = true;

        while (battleOngoing) {
            Character activeChar = party.get(currentFighterIndex);

            // Skip dead character automatically
            if (!activeChar.isAlive()) {
                System.out.println(activeChar.getName() + " is down! Switching to next alive member...");
                boolean switched = false;
                for (int i = 0; i < party.size(); i++) {
                    if (party.get(i).isAlive()) {
                        currentFighterIndex = i;
                        switched = true;
                        break;
                    }
                }
                if (!switched) {
                    System.out.println("All party members defeated!");
                    return false;
                }
                activeChar = party.get(currentFighterIndex);
            }

            // --- Player Turn ---
            if (enemy.isAlive()) {
                showCharacterMenu(activeChar, enemy);
            }

            // If enemy dies after player's turn, break immediately
            if (!enemy.isAlive()) {
                double reward = rand.nextDouble() * (50 - 30) + 30;
                activeChar.addMoney(reward);
                int exp  = rand.nextInt(21) + 30;
                activeChar.addExp(exp);
                System.out.println("\nEnemy defeated! Gained " + exp + " EXP and PHP " + df.format(reward));
                activeChar.addEnergy(activeChar.getMaxEnergy()); // everytime maka daog kay mo reset ang energy
                
                activeChar.heal(activeChar.getMaxHp()); // everytime maka daog kay mo reset ang hp
                if(activeChar.getExp() >= 50){
                    activeChar.levelUp();
                }
                activeChar.setSKill1CD(0);
                activeChar.setSKill2CD(0);
                activeChar.setSKill3CD(0);
                battleOngoing = false;
                continue; // skip enemy's turn
            }

            // --- Enemy Turn ---
            if (enemy.isAlive()) {
                System.out.println("╔══════════════════════════════════════════════════════╗");
                System.out.println("   " + enemy.getName() + "'s Turn                             ");

                //prints line for name boundary something something
                String name = enemy.getName();
                System.out.print("   ");
                for(int i = 0; i < name.length(); i++){
                    System.out.print("═");
                }
                System.out.println(); //para mo ubos lolz

                System.out.println("   HP: " + enemy.getHp() + "                                              ");
                System.out.println("╠══════════════════════════════════════════════════════╣");

                int dmg = enemy.attack();
                activeChar.takeDamage(dmg);
                System.out.println("   " + activeChar.getName() + " took " + dmg + " damage!                               ");
                System.out.println("╚══════════════════════════════════════════════════════╝");
            }

            // Check if all players are dead
            boolean anyAlive = false;
            for (Character c : party) {
                if (c.isAlive()) {
                    anyAlive = true;
                    break;
                }
            }
            if (!anyAlive) {
                System.out.println("All party members defeated!");
                //return false;
                System.exit(0);
            }
        }
        return true;
    }

    // -------------------
    // Character Menu (During Battle)
    // -------------------
    private void showCharacterMenu(Character c, Enemy enemy) {
        boolean turnComplete = false;
        while (!turnComplete) {
            
            //  PUT WORLD IDENTIFIER HERE PSJRFPWJPFGRWEJPOFJRWEPGFERPOGKEROG
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("   " + c.getName() + "'s Turn                                      ");

            //prints line for name boundary something something
                String name = c.getName();
                System.out.print("   ");
                for(int i = 0; i < name.length(); i++){
                    System.out.print("═");
                }
                System.out.println(); //para mo ubos lolz

            System.out.println("   HP: " + c.getHp() + "/" + c.getMaxHp() + "                                            ");
            System.out.println("   Energy: " + c.getCurrentEnergy() + "/" + c.getMaxEnergy() + "                 ");
            System.out.println("   Money: PHP " + df.format(c.getMoney()) + " ");
            System.out.println("╚══════════════════════════════════════════════════════╝");
            c.displaySkills();

            System.out.println("4. Check Stats");
            System.out.println("5. Check Inventory");
            System.out.println("6. Switch Character");
            System.out.print("Choose action (0-6): ");

            int choice = -1;
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input.");
                continue;
            }
            
            // paras cooldown
            int beforeSkill1CD = c.getSkill1CD();
            int beforeSkill2CD = c.getSkill2CD();
            int beforeSkill3CD = c.getSkill3CD();

            switch (choice) {
                case 0:
                    c.useBasic(enemy);
                    turnComplete = true;
                    break;
                case 1:
                    if (c.getCurrentEnergy() < 30) System.out.println("Not enough energy!");
                    else { 
                        c.useSkill1(enemy); 
                        if(c.getSkill1CD() > beforeSkill1CD){
                            turnComplete = true;
                        }
                    }
                    break;
                case 2:
                    if (c.getCurrentEnergy() < 20) System.out.println("Not enough energy!");
                    else { 
                        c.useSkill2(enemy);
                        if(c.getSkill2CD() > beforeSkill2CD){
                            turnComplete = true;    
                        }
                    }
                    break;
                case 3:
                    if (c.getCurrentEnergy() < 20) System.out.println("Not enough energy!");
                    else { 
                        c.useSkill3(enemy); 
                        if(c.getSkill3CD() > beforeSkill3CD){
                            turnComplete = true;
                        }
                    }
                    break;
                case 4:
                    c.showStats();
                    break;
                case 5:
                    showInventory(c);
                    break;
                case 6:
                    switchCharacter();
                    turnComplete = false; // costs a turn
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
            //mo reduce og 1 ang cooldown after every turn nga ma complete 
            if(turnComplete){
                c.reduceCooldowns(); 
            }
        }
    }

    // -------------------
    // Switch Character
    // -------------------
    private void switchCharacter() {
        System.out.println("\n═══ Switch Character ═══");
        for (int i = 0; i < party.size(); i++) {
            Character c = party.get(i);
            System.out.println("["+ i + "] " + c.getName() + (c.isAlive() ? "" : " (DEAD)"));
        }

        int choice = -1;
        while (choice < 0 || choice >= party.size()) {
            try {
                System.out.print(" > Choose an option: ");
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
            }
        }

        Character chosen = party.get(choice);
        if (!chosen.isAlive()) {
            System.out.println(chosen.getName() + " is defeated! Choose another.");
        } else if (choice == currentFighterIndex) {
            System.out.println(chosen.getName() + " is already active.");
        } else {
            currentFighterIndex = choice;
            System.out.println("You switched to " + chosen.getName() + "! (Turn used)");
        }
    }

    // -------------------
    // Inventory System
    // -------------------
    public void showInventory(Character c) {
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("                       Inventory ");
        System.out.println("  Money: PHP" + df.format(c.getMoney()));
        System.out.println("  [1] Hot Dog - " + c.getHotDog());
        System.out.println("  [2] Rice Toppings - " + c.getRiceToppings());
        System.out.println("  [3] Water - " + c.getWater());
        System.out.println("  [4] Mountain Dew - " + c.getMountainDew());
        System.out.println("  [U] Use Item");
        System.out.println("  [E] Exit");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.print(" > Choose an option: ");
        String input = sc.nextLine().toUpperCase();
        if (input.equals("U")) useItemMenu();
    }

    public void useItemMenu() {
        Character c = getCurrentCharacter();
        System.out.println("\n╔══════════════════════════════════════════════════════╗");
        System.out.println("                       Choose item to use: ");
        System.out.println("  [1] HotDog (+20 HP)");
        System.out.println("  [2] Rice Toppings (+30 HP)");
        System.out.println("  [3] Water (+15 Energy)");
        System.out.println("  [4] Mountain Dew (+30 Energy)");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.print(" > Choose an option: ");

        int choice = -1;
        try { choice = Integer.parseInt(sc.nextLine()); } catch (Exception e) { return; }

        if (choice == 1 && c.getHotDog() > 0) c.useHotDog();
        else if (choice == 2 && c.getRiceToppings() > 0) c.useRiceTopping();
        else if (choice == 3 && c.getWater() > 0) c.useWater();
        else if (choice == 4 && c.getMountainDew() > 0) c.useMountainDew();
        else System.out.println("Not enough of that item!");
    }

    // -------------------
    // Canteen / Shop
    // -------------------
    public void canteen() {
        Character c = getCurrentCharacter();

        int hotdogPrice = 50;
        int riceToppingsPrice = 75;
        int waterPrice = 30;
        int mountainDewPrice = 50;

        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                       CANTEEN                        ║");
        System.out.println("╠══════════════════════════════════════════════════════╣");
        System.out.println("  Money: PHP " + df.format(c.getMoney()));
        System.out.println("  [1] Hot Dog - PHP " + hotdogPrice);
        System.out.println("  [2] Rice Toppings - PHP " + riceToppingsPrice);
        System.out.println("  [3] Water - PHP " + waterPrice);
        System.out.println("  [4] Mountain Dew - PHP " + mountainDewPrice);
        System.out.println("  [0] Exit Canteen");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        
        int choice = -1;
        System.out.print(" > Choose an option: ");
        try { choice = Integer.parseInt(sc.nextLine()); } catch (Exception e) { return; }
        if (choice == 0) return;

        System.out.print(" > Enter quantity: ");
        int quantity = -1;
        try { quantity = Integer.parseInt(sc.nextLine()); } catch (Exception e) { return; }

        int price = 0;
        if (choice == 1) price = hotdogPrice * quantity;
        else if (choice == 2) price = riceToppingsPrice * quantity;
        else if (choice == 3) price = waterPrice * quantity;
        else if (choice == 4) price = mountainDewPrice * quantity;

        if (c.getMoney() >= price) {
            if (choice == 1) c.addHotDog(quantity);
            else if (choice == 2) c.addRiceToppings(quantity);
            else if (choice == 3) c.addWater(quantity);
            else if (choice == 4) c.addMountainDew(quantity);
            c.useMoney(price);
            System.out.println("Purchase successful!");
        } else {
            System.out.println("Not enough money!");
        }
    }

    //---------
    // rest
    //---------
    public void rest(){
        Character c = getCurrentCharacter();
        c.heal(50);
        c.addEnergy(50);

        System.out.println("Hp and Energy restored...");
    }

}



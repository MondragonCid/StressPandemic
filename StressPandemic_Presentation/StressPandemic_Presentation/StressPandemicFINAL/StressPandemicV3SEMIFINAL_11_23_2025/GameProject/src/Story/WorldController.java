package Story;
import java.util.*;

import Engine.Start;
import Enemies.Enemy;
import Enemies.Minion;
import Characters.Miguel;
import Characters.Miles;
import Characters.Paul;
import System.printWorld;

// World Controller guys is the important Class where everything tanan nag travel ang game ari, Start is the Backend, WorldController is the Frontend

public class WorldController {
    Scanner scanner = new Scanner(System.in);
    private Start start;
    protected BackGround bg;

    protected int currentWorld = 1; 
    protected printWorld pw = new printWorld(); 

    private int textDelay = 30;

    public WorldController(Start start) {
        this.start = start;
         this.bg = new BackGround(this);
    }

    private void mainMenu() {

        boolean running = true;

        while (running) {
            System.out.println("\n");
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║                     MAIN  MENU                       ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("║  A. Start Adventure                                  ║");
            System.out.println("║  B. View Character Backgrounds                       ║");
            System.out.println("║  C. Exit Game                                        ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
            System.out.print(" > Choose an option: ");

            String input = scanner.next().trim().toUpperCase();

            if (input.length() != 1) {
                System.out.println("Invalid input. Type A, B, or C only.");
                continue;
            }

            char choice = input.charAt(0);

            switch (choice) {
                case 'A':
                    System.out.println("\nStarting adventure...");
                    running = false; // break the menu loop
                    break;

                case 'B':
                    openCharacterLore();
                    break;

                case 'C':
                    System.out.println("\nThank you for playing Stress Pandemic!");
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid choice. Try again!");
            }
        }
    }

    private void openCharacterLore() {

        boolean reading = true;

        while (reading) {
            System.out.println("\n");
            System.out.println("╔══════════════════════════════════════════════════════╗");
            System.out.println("║                 CHARACTER BACKGROUNDS                ║");
            System.out.println("╠══════════════════════════════════════════════════════╣");
            System.out.println("║  [A] Miguel                                          ║");
            System.out.println("║  [B] Miles                                           ║");               
            System.out.println("║  [C] Paul                                            ║");               
            System.out.println("║  [D] Return to Main Menu                             ║");
            System.out.println("╚══════════════════════════════════════════════════════╝");
            System.out.print(" > Pick a character: ");

            String in = scanner.next().trim().toUpperCase();

            if (in.length() != 1) {
                System.out.println("Invalid input.");
                continue;
            }

            char pick = in.charAt(0);

            switch (pick) {
                case 'A':
                    bg.Miguel();
                    break;

                case 'B':
                    bg.Miles();
                    break;

                case 'C':
                    bg.Paul();
                    break;

                case 'D':
                    reading = false;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
    
    public void startAdventure() {
    bg.gameDisplay();
    mainMenu(); // NEW MAIN MENU BEFORE WORLDS

    boolean playAgain = true;


    while (playAgain) {
        start.getParty().clear();
        start.getParty().add(new Miguel());
        world1();
        world2();
        world3();

        System.out.println("\n");
        System.out.println("╔══════════════════════════════════════════════════════╗");
        System.out.println("║                    GAME COMPLETE                     ║");
        System.out.println("╚══════════════════════════════════════════════════════╝");
        System.out.println("Miguel, Miles, and Paul stand victorious over CIT-U's fallen shadows!");

        while (true) {
            try {
                System.out.println("\nDo you want to play again? (Y/N): ");
                System.out.print(" > Choose option: ");
                String choice = scanner.nextLine().trim();

                if (choice.equalsIgnoreCase("Y")) {
                    dialogueWriter("Restarting the adventure, conquer CIT again, hero.", textDelay);
                    this.start = new Start(); 
                    this.bg = new BackGround(this); 
                    this.currentWorld = 1; 
                    start.getParty().clear();
                    if (scanner.hasNextLine()) scanner.nextLine();
                    break; 
                } else if (choice.equalsIgnoreCase("N")) {
                    dialogueWriter("You have done well, students, I am Mondragon Cid, your Dean, meet me at the office.", textDelay);
                    playAgain = false; 
                    break;
                } else {
                    dialogueWriter("Choose the correct options..", textDelay);
                }
            } catch (Exception e) {
                dialogueWriter("I will obliterate you..", textDelay);
                scanner.nextLine(); 
            }
        }
    }
}

    // -------------------
    // World 1 Control
    // -------------------

    private void world1() {

        currentWorld = 1;

        dialogueWriter("THE BEGINNING... THE BEGINNING.. Of Miguel..", textDelay);                                                                                                                                
        dialogueWriter("Miguel wakes up, stretches, and prepares for another tiring, coffee-dependent day at CIT-U.", textDelay);
        dialogueWriter("But something feels oddly heavy today. Like the world is warning him...", textDelay);

        // Random side track 1 — Lost student
        dialogueWriter("On his way, Miguel sees a student crouched on the sidewalk, holding their ankle.", textDelay);
        dialogueWriter("STUDENT: \"Kuya... naglisod ko ug lakaw...\"", textDelay);
        dialogueWriter("VOICE : What do you do?\nA. Help the student\nB. Ignore and continue walking", textDelay);

        boolean side1 = false;
        while (!side1) {
            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("Miguel helps the student up. The student smiles weakly.", textDelay);
                dialogueWriter("STUDENT: \"Thank you kuya... careful inside ha? Murag lahi kaayo karon...\"", textDelay);
                side1 = true;
            } else if (s.equals("B")) {
                dialogueWriter("Miguel walks past. Something about ignoring the student bothers him...", textDelay);
                side1 = true;
            } else {
                dialogueWriter("You made a mistake.. go on..", textDelay);
                dialogueWriter("The student fades from agony..", textDelay);
            }
        }

        // Main scene
        dialogueWriter("Miguel continues walking... until he notices a man staring at him from the shadows.", textDelay);
        dialogueWriter("VOICE: \"You. Young one... a storm brews inside that red gate.\"", textDelay);
        dialogueWriter("What do you do?\nA. Approach him\nB. Keep walking quickly", textDelay);

        boolean isValid = false;
        char choice = ' ';

        while (!isValid) {
            try {
                String input = scanner.next().trim().toUpperCase();
                if (input.length() != 1) {
                    dialogueWriter("Please, follow the voice.", textDelay);
                    continue;
                }

                choice = input.charAt(0);

                switch (choice) {
                    case 'A':
                        dialogueWriter("Miguel approaches slowly...", textDelay);
                        dialogueWriter("MAN: \"Darkness now walks your campus. Today is not normal...\"", textDelay);
                        dialogueWriter("His voice shakes Miguel's chest.", textDelay);
                        isValid = true;
                        break;

                    case 'B':
                        dialogueWriter("Miguel speeds up, heart pounding.", textDelay);
                        dialogueWriter("MAN: \"...May fate still protect you.\"", textDelay);
                        isValid = true;
                        break;

                    default:
                        dialogueWriter("Invalid feeling, listen to your heart.", textDelay);
                        break;
                }

            } catch (Exception e) {
                dialogueWriter("The voice cannot hear you well..", textDelay);
                scanner.nextLine(); 
            }
        }

        // Side track 2 — mysterious glint
        dialogueWriter("Near the red gate, Miguel spots something shiny on the ground.", textDelay);
        dialogueWriter("What do you do?\nA. Pick it up\nB. Ignore it", textDelay);

        boolean side2 = false;
        while (!side2) {
            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("He picks it up... it's a school ID, but the face is scratched out.", textDelay);
                dialogueWriter("Miguel shivers a bit.", textDelay);
                dialogueWriter("\"What must this be? Why can't I see anything? Somethings happening, I need to investigate\" Said by Miguel.", textDelay);
                side2 = true;
            } else if (s.equals("B")) {
                dialogueWriter("He leaves it. Something tells him it's better that way.", textDelay);
                side2 = true;
            } else {
                dialogueWriter("Only A or B, bro.", textDelay);
            }
        }

        dialogueWriter("Miguel steps through the red gate... and suddenly—", textDelay);
        dialogueWriter("A guard blocks his path with glowing red eyes.", textDelay);

        // Optional random enemy encounter
        if (Math.random() < 0.4) {
            dialogueWriter("But before the guard attacks—another shadow rushes Miguel!", textDelay);
            Enemy shadow = new Minion("Wandering Shadow", 50, 8, 10);
            start.Battle(shadow);
        }

        dialogueWriter("Miguel encountered... the Aggressive Guard!", textDelay);

        Enemy guard = new Minion("Aggressive Guard", 80, 10, 15);
        start.Battle(guard);

        dialogueWriter("Exhausted, Miguel moves inside... and sees Miles waiting.", textDelay);
        dialogueWriter("═══ Miles joins your party! ═══",textDelay);

        start.getParty().add(new Miles());
    }

    // -------------------
    // World 2 Control
    // -------------------

    private void world2() { 

        currentWorld = 2;

        dialogueWriter("\n═══ WORLD 2: RTL BUILDING ═══", textDelay);
        dialogueWriter("The moment Miguel and Miles step into RTL, a heavy air pressure hits them.", textDelay);
        dialogueWriter("Lights flicker. Doors rattle. Something is absolutely wrong.", textDelay);


        // Side track 1 — Investigate random roomss
        boolean r = false;
        do {
        dialogueWriter("They pass by Room 205 and hear whispering inside.", textDelay);
        dialogueWriter("What do you do?\nA. Check the room\nB. Ignore it and go upstairs\nC. Explore The Area\nD. Rest\nE. Canteen", textDelay);

            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("They open the door—", textDelay);
                dialogueWriter("A corrupted CNAH student lunges out!", textDelay);
                Enemy mini = new Minion("Deranged CNAH", 50, 9, 11);
                start.Battle(mini);
                r = true;
            } else if (s.equals("B")) {
                dialogueWriter("They ignore the eerie room and continue forward.", textDelay);
                r = true;
            } else if(s.equals("C")){
                start.explore();
                r = false;
            } else if(s.equals("D")){
                start.rest();
                r = false;  
            } else if(s.equals("E")){
                start.canteen();
                r = false;
            }
            else {
                dialogueWriter("Invalid Choice! Please Try again.", textDelay);
            }
        } while(r == false);

        dialogueWriter("Reaching second floor, they hear synchronized footsteps...", textDelay);
        dialogueWriter("The CNAH hoard appears!", textDelay);

        // random extra enemy haha
        if (Math.random() < 0.5) {
            dialogueWriter("A stray CNAH student breaks formation and charges first!", textDelay);
            Enemy stray = new Minion("Stray CNAH Mutant", 45, 7, 9);
            start.Battle(stray);
        }

        int count = 0;
        while (count < 1) {
            Enemy nurse = new Minion("Corrupted Nurse " + (count + 1), 60, 10, 12);
            start.Battle(nurse);
            count++;
        }

        dialogueWriter("After defeating the hoard, they hear screaming from Room 302.", textDelay);

        dialogueWriter("Inside, Paul is trapped behind a barrier, banging for help.", textDelay);
        dialogueWriter("Paul: \"MIGUEL?! MILES?! TABANG!\"", textDelay);

        boolean st = false;
        do{
            // Side Track 2 — Charge or Strategize
            dialogueWriter("What do you do?\nA. Charge in\nB. Analyze the room first\nC. Explore The Area\nD. Rest\nE. Canteen", textDelay);

            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("Miguel rushes in recklessly—", textDelay);
                dialogueWriter("Lord Uganggar smirks at his eagerness.", textDelay);
                st = true;
            } else if (s.equals("B")) {
                dialogueWriter("Miles: \"Bro... that's a taekwondo stance. Be careful.\"", textDelay);
                st = true;
            } else if(s.equals("C")){
                start.explore();
                r = false;
            } else if(s.equals("D")){
                start.rest();
                r = false;  
            } else if(s.equals("E")){
                start.canteen();
                r = false;
            }
            else {
                dialogueWriter("Invalid Choice! Please Try again.", textDelay);
            }
        } while(!st);

        dialogueWriter("A tall muscular figure steps forward...", textDelay);
        dialogueWriter("Lord Uganggar.", textDelay);

        Enemy uganggar = new Minion("Lord Uganggar", 200, 20, 35);
        start.Battle(uganggar);

        dialogueWriter("The barrier around Paul shatters.", textDelay);
        dialogueWriter("Paul: \"FINALLY! What took you guys so long?!\"", textDelay);
        dialogueWriter("=== Paul joins your party! ===", textDelay);

        start.getParty().add(new Paul());
    }

    // -------------------
    // World 3 Control
    // -------------------

    private void world3() {

        currentWorld = 3;

        dialogueWriter("\n═══ WORLD 3: GLE BUILDING ═══", textDelay);
        dialogueWriter("The trio enters GLE, the most silent building of CIT-U.", textDelay);
        dialogueWriter("Their footsteps echo like thunder.", textDelay);

        // Side encounter
        dialogueWriter("A mysterious janitor appears sweeping the dark hallway.", textDelay);
        dialogueWriter("JANITOR: \"Kids... you don't know what waits above.\"", textDelay);
        dialogueWriter("What do you do?\nA. Ask him for advice\nB. Ignore him and continue", textDelay);

        boolean jan = false;
        while (!jan) {
            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("JANITOR: \"Respect goes a long way. Remember that.\"", textDelay);
                jan = true;
            } else if (s.equals("B")) {
                dialogueWriter("You walk past him. His broom suddenly stops... as if disappointed.", textDelay);
                jan = true;
            } else {
                dialogueWriter("A or B only.", textDelay);
            }
        }

        // Boss 1: Sir Gemota
        dialogueWriter("Reaching 3rd floor, the lights shut off.", textDelay);
        dialogueWriter("A booming voice fills the hallway—", textDelay);

        boolean r = false;
        do {
        dialogueWriter("What do you do?\nA. Check the room\nB. Ignore it and go upstairs\nC. Explore The Area\nD. Rest\nE. Canteen", textDelay);

            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("Out of curiosity, they follow the voice..", textDelay);
                dialogueWriter("A corrupted IT Student appears!", textDelay);
                dialogueWriter(("Sir Khai.. all these OOP Concepts.. I cant do this anymore.."), textDelay);
                dialogueWriter("Murmured by the IT Students...", textDelay);
                Enemy mini = new Minion("Depressed IT Students", 130, 15, 25);
                start.Battle(mini);
                r = true;
            } else if (s.equals("B")) {
                dialogueWriter("They ignore the eerie room and continue forward.", textDelay);
                r = true;
            } else if(s.equals("C")){
                start.explore();
                r = false;
            } else if(s.equals("D")){
                start.rest();
                r = false;  
            } else if(s.equals("E")){
                start.canteen();
                r = false;
            }
            else {
                dialogueWriter("Invalid Choice! Please Try again.", textDelay);
            }
        } while(r == false);

        dialogueWriter("Finally, said by the Trio's..", textDelay);
        dialogueWriter("As soon as they walk through the hall way, entered GLE 302, they were welcomed with a scream...", textDelay);
        dialogueWriter("\"AKO SI... GEMORTIS! Protector of the Motherland!\"", textDelay);
        dialogueWriter("He emerges wrapped in patriotic aura.", textDelay);

        // Patrioticsm ni sir gems gwapo
        dialogueWriter("GEMORTIS: \"Before we fight... answer me this.\"", textDelay);
        dialogueWriter("\"What do you value most as a Filipino?\"\nA. Freedom\nB. Unity", textDelay);

        boolean pat = false;
        while (!pat) {
            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("GEMORTIS smiles proudly.", textDelay);
                dialogueWriter("\"A spirited answer. Worthy.\"", textDelay);
                pat = true;
            } else if (s.equals("B")) {
                dialogueWriter("GEMORTIS nods slowly.", textDelay);
                dialogueWriter("\"Unity strengthens nations. Good.\"", textDelay);
                pat = true;
            } else {
                dialogueWriter("Choose A or B.", textDelay);
            }
        }

        Enemy gemortis = new Minion("Sir Gemortis", 250, 30, 40);
        start.Battle(gemortis);

        dialogueWriter("GEMORTIS kneels and taps Miguel's shoulder.", textDelay);
        dialogueWriter("\"Fight well, anak... the last professor will test your soul.\"", textDelay);

        // Mini random enemy before final boss
        if (Math.random() < 0.5) {
            dialogueWriter("A Java Entity attempts to corrupt your code!", textDelay);
            Enemy bug = new Minion("Wild Runtime Error", 70, 12, 14);
            start.Battle(bug);
        }

        // Final Boss: Sir Khai
        dialogueWriter("The final room glows with white light. A mixture of darkness atmosphere", textDelay);
        dialogueWriter("Khairos stands calmly, holding a laptop like a holy artifact. With stress engraving his mind", textDelay);

        dialogueWriter("Khairos: \"Before we begin... answer my question. Said with intimidation.\"", textDelay);
        dialogueWriter("\"What is OOP truly about?\"\nA. Code organization\nB. Modeling real-world concepts", textDelay);

        boolean oop = false;
        while (!oop) {
            String s = scanner.next().trim().toUpperCase();
            if (s.equals("A")) {
                dialogueWriter("Khairos: \"Not incorrect... but shallow.\"", textDelay);
                oop = true;
            } else if (s.equals("B")) {
                dialogueWriter("Khairos: \"Correct. You understand the essence.\"", textDelay);
                oop = true;
            } else {
                dialogueWriter("Just A or B bro.", textDelay);
            }
        }

        dialogueWriter("Khairos cracks his knuckles and whispers:", textDelay);
        dialogueWriter("\"Let's test your runtime.\"", textDelay);

        Enemy khairos = new Minion("Sir Khairos", 300, 35, 50);
        start.Battle(khairos);

        dialogueWriter("Khairos closes his laptop gently.", textDelay);
        dialogueWriter("\"You have passed... you are now OBJECT-ORIENTED.\"", 80);

        dialogueWriter("The campus is safe again...", textDelay);
}

public void sideQuest1(){

    dialogueWriter("null", textDelay);

}

    // -------------------
    // Dialogue Controller Methods
    // -------------------

   

    public void dialogueWriter(String text, int delay) {

    for (int i = 0; i < text.length(); i++) {
        System.out.print(text.charAt(i));
        try {
            Thread.sleep(delay);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    System.out.println(); // new line after finishing

}

}
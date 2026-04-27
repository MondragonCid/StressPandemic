package Story;

public class BackGround {

    private WorldController control;

    public BackGround(WorldController control) {
        this.control = control;
    }

    public void gameDisplay() {

        System.out.println(".dP\"Y8 888888 88\"\"Yb 888888 .dP\"Y8 .dP\"Y8 88\"\"Yb    db    88b 88 8888b.  888888 8b    d8 88  dP\"\"b8");
        System.out.println("`Ybo.\"   88   88__dP 88__   `Ybo.\" `Ybo.\" 88__dP   dPYb   88Yb88  8I  Yb 88__   88b  d88 88 dP   `\"");
        System.out.println("o.`Y8b   88   88\"Yb  88\"\"   o.`Y8b o.`Y8b 88\"\"\"   dP__Yb  88 Y88  8I  dY 88\"\"   88YbdP88 88 Yb     ");
        System.out.println("8bodP'   88   88  Yb 888888 8bodP' 8bodP' 88     dP\"\"\"\"\"Yb 88  Y8 8888Y\"  888888 88 YY 88 88  YboodP");
    }

    public void gameDisplay2(){
        System.out.println("_____/\\\\\\\\\\\\\\\\\\\\\\____/\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\____/\\\\\\\\\\\\\\\\\\______/\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\_____/\\\\\\\\\\\\\\\\\\\\\\_______/\\\\\\\\\\\\\\\\\\\\\\______________/\\\\\\\\\\\\\\\\\\\\\\\\\\_______/\\\\\\\\\\\\\\\\\\_____/\\\\\\\\\\_____/\\\\\\__/\\\\\\\\\\\\\\\\\\\\\\\\_____/\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\__/\\\\\\\\____________/\\\\\\\\__/\\\\\\\\\\\\\\\\\\\\\\________/\\\\\\\\\\\\\\\\\\_      ");
        System.out.println(" ___/\\\\\\/////////\\\\\\_\\///////\\\\\\/////___/\\\\\\///////\\\\\\___\\/\\\\\\///////////____/\\\\\\/////////\\\\\\___/\\\\\\/////////\\\\\\___________\\/\\\\\\/////////\\\\\\___/\\\\\\\\\\\\\\\\\\\\\\\\\\__\\/\\\\\\\\\\\\___\\/\\\\\\_\\/\\\\\\////////\\\\\\__\\/\\\\\\///////////__\\/\\\\\\\\\\\\________/\\\\\\\\\\\\_\\/////\\\\\\///______/\\\\\\////////__  ");
        System.out.println("  __\\//\\\\\\______\\///________\\/\\\\\\_______\\/\\\\\\_____\\/\\\\\\___\\/\\\\\\______________\\//\\\\\\______\\///___\\//\\\\\\______\\///____________\\/\\\\\\_______\\/\\\\\\__/\\\\\\/////////\\\\\\_\\/\\\\\\/\\\\\\__\\/\\\\\\_\\/\\\\\\______\\//\\\\\\_\\/\\\\\\_____________\\/\\\\\\//\\\\\\____/\\\\\\//\\\\\\_____\\/\\\\\\_______/\\\\\\/___________ ");
        System.out.println(" ___/ / / / / _, _/ _, _/___/ / /_/ / / ____/ ___ |/ /|  / /_/ / /___/ /  / // // /___   ");
        System.out.println("/____/ /_/ /_/ |_/_/ |_/____/\\____/ /_/   /_/  |_/_/ |_/_____/_____/_/  /_/___/\\____/   ");
    }


    // Miguel – main protagonist (val player sheesh)
    public void Miguel() {
        control.dialogueWriter("Miguel, a heavy gamer, night-owl, caffeine-powered warrior.", 40);
        control.dialogueWriter("He enters CIT-U every day with 2 hours of sleep and pure heart damage.", 40);
        control.dialogueWriter("But deep inside, Miguel has something others don't, the ability to endure.", 40);
    }

    // Miles – hardworking & chill stori (pro mo java)
    public void Miles() {
        control.dialogueWriter("Miles is the definition of chill and hardworking fused together.", 40);
        control.dialogueWriter("You'll always see him either studying, vibing with music, or helping someone out.", 40);
        control.dialogueWriter("Quiet, but deadly when things get serious.", 40);
    }

    // Paul – supportive & kind stori (lesgo)
    public void Paul() {
        control.dialogueWriter("Paul is the sunshine of the group.", 40);
        control.dialogueWriter("A naturally kind person, always lifting others during tough moments.", 40);
        control.dialogueWriter("But make no mistake, when it's time to fight, he won't hesitate.", 40);
    }
    
}
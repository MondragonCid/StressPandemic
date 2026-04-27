package Enemies;

public class Minion extends Enemy {

    // Default Minion
    public Minion() {
        super("Minion", 50, 7, 15);
    }

    // Custom Minion (for specific enemies like Guard or Nurse)
    public Minion(String name, int hp, int minDamage, int maxDamage) {
        super(name, hp, minDamage, maxDamage);
    }
}


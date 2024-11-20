import java.util.List;
import java.util.ArrayList;

public abstract class Character {
    private final int maxHealth;
    private final String name;
    private int currentHealth;

    private static List<Character> allCharacters = new ArrayList<>();

    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        allCharacters.add(this);
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int getCurrentHealth() {
        return currentHealth;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        if (getCurrentHealth() == 0)
            return name + " : KO";
        return String.format("%s : %d/%d", getName(), getCurrentHealth(), getMaxHealth());
    }

    public abstract void takeDamage(int damage);
    // {
    //     currentHealth -= damage;
    //     if (currentHealth < 0)
    //         currentHealth = 0;
    // }

    public abstract void attack(Character c);
    // {
    //     c.takeDamage(9);
    // }

    public static String printStatus() {
        StringBuilder status = new StringBuilder("------------------------------------------\n");
        if (allCharacters.isEmpty()) {
            status.append("Nobody's fighting right now !\n");
        } else {
            status.append("Characters currently fighting :\n");
            for (Character character : allCharacters) {
                status.append(" - ").append(character.toString()).append("\n");
            }
        }
        status.append("------------------------------------------\n");
        return status.toString();
    }

    public static Character fight(Character c1, Character c2) {
        while (c1.currentHealth != 0 && c2.currentHealth != 0) {
            c1.attack(c2);
            if (c2.currentHealth != 0) {
                c2.attack(c1);
            }
        }
        return c1.currentHealth != 0 ? c1 : c2;
    }

    public void heal(int amount) {
        currentHealth = Math.min(maxHealth, currentHealth + amount);
    }

    protected void setCurrentHealth(int health) {
        this.currentHealth = health;
    }
}

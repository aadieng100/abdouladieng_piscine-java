public class Character {
    private final int maxHealth;
    private final String name;

    private int currentHealth;

    public Character(String name, int maxHealth) {
        this.name = name;
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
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
        if (getCurrentHealth() == 0) return name + " : KO";
        return String.format("%s : %d/%d", getName(), getCurrentHealth(), getMaxHealth());
    }

    public void takeDamage(int damage) {
        currentHealth -= damage;
        if (currentHealth < 0) currentHealth = 0;
    }

    public void attack(Character c) {
        c.takeDamage(9);
    }

}

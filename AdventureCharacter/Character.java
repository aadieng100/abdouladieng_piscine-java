public class Character {
    public final int maxHealth;
    public final String name;

    public int currentHealth;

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

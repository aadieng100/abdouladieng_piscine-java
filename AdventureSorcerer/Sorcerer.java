// package AdventureSorcerer;

public class Sorcerer extends Character implements Healer {
    private final int healCapacity;

    public Sorcerer(String name, int maxHealth, int healCapacity) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
    }

    public int getHealCapacity() {
        return this.healCapacity;
    }

    public void heal(Character character) {
        int healAmount = Math.min(healCapacity, character.getMaxHealth() - character.getCurrentHealth());
        // character.heal(healAmount);
        character.currentHealth = Math.min(maxHealth, currentHealth + healAmount);

    }

    public String toString() {
        if (this.getCurrentHealth() == 0)
            return this.getName() + " is a dead sorcerer. So bad, it could heal " + this.getHealCapacity() + " HP.";
        return String.format("%s is a sorcerer with %d HP. It can heal %d HP.", this.getName(), this.getCurrentHealth(),
                this.getHealCapacity());
    }

}

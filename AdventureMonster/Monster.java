public class Monster extends Character {
    public Monster(String name, int currentHealth) {
        super(name, currentHealth);
    }

    public String toString() {
        if (this.getCurrentHealth() == 0) return this.getCurrentHealth() + " is a monster and is dead";
        return String.format("%s is a monster with %d HP", this.getName(), this.getCurrentHealth());
    }
}

public class Monster extends Character {

    public Monster(String name, int currentHealth) {
        super(name, currentHealth);
    }

    public String toString() {
        if (this.getCurrentHealth() == 0)
            return this.getName() + " is a monster and is dead";
        return String.format("%s is a monster with %d HP", this.getName(), this.getCurrentHealth());
    }

    public void attack(Character c) {
        c.takeDamage(7);
    }

    public void takeDamage(int damage){
        int newDamage = (int) Math.floor(damage * 0.8);

        setCurrentHealth(getCurrentHealth() - newDamage);
        if (getCurrentHealth() < 0) {
            setCurrentHealth(0);
        }
    }

}

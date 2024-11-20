public class Templar extends Character implements Healer, Tank {
    private final int healCapacity;
    private final int shield;

    public Templar(String name, int maxHealth, int healCapacity, int shield) {
        super(name, maxHealth);
        this.healCapacity = healCapacity;
        this.shield = shield;
    }

    public int getHealCapacity() {
        return healCapacity;
    }

    public void heal(Character c) {
        int curHealth = c.getCurrentHealth() + healCapacity;
        if (curHealth > c.getMaxHealth()) {
            curHealth = c.getMaxHealth();
        }
        c.setCurrentHealth(curHealth);
    }

    public void attack(Character c) {
        // c.takeDamage(7);
        heal(this);
        c.takeDamage(6);
    }

    public void takeDamage(int damage){
        int reducedDamage = damage - shield;
        if (reducedDamage < 0) {
            reducedDamage = 0;
        }
        setCurrentHealth(getCurrentHealth() - reducedDamage);
        if (getCurrentHealth() < 0) {
            setCurrentHealth(0);
        }
    }

    public int getShield() {
        return shield;
    }

    public String toString() {
        if (this.getCurrentHealth() == 0) return String.format("%s has been beaten, even with its %d shield. So bad, it could heal %d HP.", getName(), getShield(), getHealCapacity());
        return String.format("%s is a strong Templar with %d HP. It can heal %d HP and has a shield of %d.", getName(), getCurrentHealth(), getHealCapacity(), getShield());
    }

}

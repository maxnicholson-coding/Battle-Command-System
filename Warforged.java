public class Warforged {
    private int id;
    private String name;
    private int health;
    private int maxHealth;
    private int attackPower;
    public Warforged() {} //dummy constructor
    public Warforged (int id, String name, int health, int attack) {
        this.id = id;
        this.name = name;
        this.health = (health > 0) ? health : 1;
        maxHealth = this.health;
        attackPower = (attack > 0) ? health : 1;
    }
    public int getID() { //returns the robot's id
        return id;
    }
    public String getName() { //returns the robot's name
        return name;
    }
    public int getHealth() { //returns the robot's current health
        return health;
    }
    public int getMaxHealth() { //returns the robot's maximum health
        return maxHealth;
    }
    public int getPower() { //returns the robot's attack power
        return attackPower;
    }
    public void takeDamage(int damage) { //damages the robot
        if (damage > health) {
            health = 0;
        } else {
            health -= damage;
        }
    }
    public void getRepairs(int heal) { //heals the robot
        if (heal + health > maxHealth) {
            health = maxHealth;
        } else {
            health += heal;
        }
    }
    public boolean isDestroyed() { //returns true if the robot has no health and false otherwise
        return health <= 0;
    }
    public String toString() {
        return ("ID: " + id + "\nName: " + name + "\nHealth: " 
        + health + "/" + maxHealth + "\nAttack Power: " + attackPower);
    }
}

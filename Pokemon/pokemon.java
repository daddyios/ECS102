import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Class representing a Pokemon entity in Greenfoot.
 */
public class pokemon extends Actor
{
    private int hp;
    private int maxHp;
    private int ap;
    private String name;
    private GreenfootImage img;
    private boolean outStatus;
    private attack attackObj;
    private String type;

    /**
     * Main constructor for creating a Pokemon instance.
     */
    public pokemon(int hp, int ap, String name, String attackName, int attackPower, String type) {
    this.hp = hp;
    this.maxHp = hp;
    this.ap = ap;
    this.name = name;
    this.attackObj = new attack(attackName, attackPower);
    this.type = type;
    this.outStatus = false;
    
    try {
        this.img = new GreenfootImage(name.toLowerCase() + ".png");
        
        // Resize image to width 80px and height 80px (adjust values as needed)
        this.img.scale(80, 80); 
        
        setImage(this.img);
    } catch (Exception e) {
        System.out.println("Image not found for " + name + ". Using default image.");
    }
}

    /**
     * Attacks a target user or opponent Pokemon.
     */
    public void attack(user target) {
        if (isOut()) {
            System.out.println(this.name + " is fainted and cannot attack!");
            return;
        }

        if (this.attackObj != null) {
            int totalDamage = this.attackObj.getPower() + this.ap;
            System.out.println(this.name + " uses " + this.attackObj.getName() + " dealing " + totalDamage + " damage!");
            
            if (target != null) {
                target.takeDamage(totalDamage);
            }
        }
    }

    /**
     * Heals the Pokemon by a specified amount without exceeding max HP.
     */
    public void heal(int amount) {
        if (isOut()) {
            System.out.println(this.name + " is fainted and cannot be healed!");
            return;
        }

        this.hp += amount;
        if (this.hp > this.maxHp) {
            this.hp = this.maxHp;
        }

        System.out.println(this.name + " healed for " + amount + " HP. Current HP: " + this.hp + "/" + this.maxHp);
    }

    /**
     * Reduces HP when taking damage and sets outStatus if HP hits 0.
     */
    public void takeDamage(int amount) {
        this.hp -= amount;
        System.out.println(this.name + " took " + amount + " damage!");
        
        if (this.hp <= 0) {
            this.hp = 0;
            this.outStatus = true;
            System.out.println(this.name + " has fainted!");
        }
    }

    /**
     * Prints information about the active attack.
     */
    public void printAttack() {
        if (this.attackObj != null) {
            System.out.println("Attack Name: " + this.attackObj.getName() + " | Power: " + this.attackObj.getPower());
        }
    }

    // --- Getters ---

    public String getType() {
        return this.type;
    }

    public int getAttackPower() {
        return this.attackObj != null ? this.attackObj.getPower() : 0;
    }

    public int getHp() {
        return this.hp;
    }

    public int getMaxHp() {
        return this.maxHp;
    }

    public int getAp() {
        return this.ap;
    }

    public String getName() {
        return this.name;
    }

    public boolean isOut() {
        return this.outStatus;
    }

    public attack getAttack() {
        return this.attackObj;
    }

    public void act() {
        // Add step-by-step frame logic here if needed
    }
}
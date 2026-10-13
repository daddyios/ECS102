import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Class representing an Attack assigned to a Pokemon.
 */
public class attack extends Actor
{
    private String name;
    private int power;

    public attack(String name) {
        this.name = name;
        this.power = 10; // Default power if none specified
    }

    public attack(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public String getName() {
        return this.name;
    }

    public int getPower() {
        return this.power;
    }

    public void act() {
        // Add visual animation code here if attacks are rendered on screen
    }
}
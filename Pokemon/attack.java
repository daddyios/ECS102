import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class attack here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class attack extends Actor
{
    /**
     * Act - do whatever the attack wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private String name;
    private int power;
    public attack(String name){
        this.name = name;
    }
    public attack(String name, int power){
        this.name= name;
        this.power = power;
    }
    public String getName(){
        return this.name;
    }
    public int getPower(){
        return this.power;
    }
    public void act()
    {
        
    }
}

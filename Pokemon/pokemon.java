import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class pokemon here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class pokemon extends Actor
{
    /**
     * Act - do whatever the pokemon wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int hp;
    private int ap;
    private String name;
    private GreenfootImage img;
    private boolean outStatus;
    private attack Attack;
    private String type;
    
    public pokemon(int hp, int ap, String name, String attack, String type){
        this.hp = hp;a
        this.ap = ap;
        this.name = name;
        this.Attack = new Attack(attack);
        this.img = new GreenFootImage(name = "");
        this.type = type;
        this.outstatus = false;
    }
    public String getType(){
        return this.type;
    }    
    public void attack (String attackName, user enemy){
        
    }
    public void takeDamage(int amount){
        this.hp = this.hp - amount;
    }
    public void heal(){
        
    }
    public void printAttack(){
    
    }
    public getAttackPower(String attackName, user enemy){
        return this.attack = new attack(attack);
    }
    public int getHp(){
        return this.hp;
    }
    public int getAp(){
        return this.ap;
    }
    public String getName(){
        return this.name;
    }
    public boolean isOut(){
        return this.outstatus;
    }
    public attack getAttack(){
        return this.attack
    }
    public void act()
    {
        // Add your action code here.
    }
}

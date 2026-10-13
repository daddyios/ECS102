import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Class representing a User/Trainer that commands Pokemon or receives attacks.
 */
public class user extends Actor
{
    private pokemon activePokemon;
    private int playerHp = 100;

    public user() {
        // Constructor initialization
    }

    public user(pokemon activePokemon) {
        this.activePokemon = activePokemon;
    }

    public void setActivePokemon(pokemon p) {
        this.activePokemon = p;
    }

    public pokemon getActivePokemon() {
        return this.activePokemon;
    }

    public void takeDamage(int amount) {
        this.playerHp -= amount;
        if (this.playerHp < 0) {
            this.playerHp = 0;
        }
        System.out.println("User took " + amount + " damage! Remaining User HP: " + this.playerHp);
    }

    public int getPlayerHp() {
        return this.playerHp;
    }

    public void act() {
        // Add player controls or turn management here
    }
}
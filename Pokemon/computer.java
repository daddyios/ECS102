import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Class representing an AI opponent that controls a Pokemon and automatically decides actions.
 */
public class computer extends user
{
    private int turnDelay = 60; // Delay frames between AI turns
    private int timer = 0;

    public computer() {
        super();
    }

    public computer(pokemon activePokemon) {
        super(activePokemon);
    }

    /**
     * Executes the AI's turn automatically.
     */
    public void takeTurn(user opponent) {
        pokemon myPokemon = getActivePokemon();

        if (myPokemon == null || myPokemon.isOut()) {
            System.out.println("Computer has no active Pokemon ready!");
            return;
        }

        // Simple AI strategy: Heal if HP is low (under 30%), otherwise attack
        if (myPokemon.getHp() <= (myPokemon.getMaxHp() * 0.30)) {
            System.out.println("Computer decides to heal!");
            myPokemon.heal(25);
        } else {
            System.out.println("Computer decides to attack!");
            myPokemon.attack(opponent);
        }
    }

    public void act()
    {
        // Add automated turn timing or visual updates here if needed
    }
}
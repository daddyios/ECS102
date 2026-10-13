import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Main World class for initializing and running the Pokemon battle scenario.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
    private user player;
    private computer aiOpponent;
    private boolean isPlayerTurn = true;
    private int turnTimer = 0;
    private final int DELAY_FRAMES = 60; // Delay (~1 second) before computer takes action

    /**
     * Constructor for objects of class MyWorld.
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        
        setupBattle();
    }

    /**
     * Instantiates Pokemon, Trainers, HealthBars, and places them in the World.
     */
    private void setupBattle()
    {
        // 1. Create Pokemon (HP, AP, Name, Attack Name, Attack Power, Type)
        pokemon playerPokemon = new pokemon(100, 15, "Pikachu", "Thunderbolt", 25, "Electric");
        pokemon aiPokemon = new pokemon(120, 10, "Charmander", "Flamethrower", 20, "Fire");

        // 2. Create Trainer/User controllers
        player = new user(playerPokemon);
        aiOpponent = new computer(aiPokemon);

        // 3. Add actors to the world
        addObject(playerPokemon, 150, 250);
        addObject(aiPokemon, 450, 150);

        // 4. Attach floating health bars
        addObject(new HealthBar(playerPokemon), playerPokemon.getX(), playerPokemon.getY() - 40);
        addObject(new HealthBar(aiPokemon), aiPokemon.getX(), aiPokemon.getY() - 40);

        // Instructions overlay
        showText("Player Turn: Press [A] to Attack, [H] to Heal", 300, 30);
    }

    /**
     * Game loop executing turn actions continuously.
     */
    public void act()
    {
        if (isPlayerTurn) {
            handlePlayerTurn();
        } else {
            handleComputerTurn();
        }
    }

    /**
     * Reads player input for attacking or healing.
     */
    private void handlePlayerTurn()
    {
        pokemon playerMon = player.getActivePokemon();

        if (playerMon.isOut()) {
            showText("Your Pokemon fainted! Game Over!", 300, 30);
            Greenfoot.stop();
            return;
        }

        if (Greenfoot.isKeyDown("a")) {
            playerMon.attack(aiOpponent);
            endPlayerTurn();
        } 
        else if (Greenfoot.isKeyDown("h")) {
            playerMon.heal(30);
            endPlayerTurn();
        }
    }

    /**
     * Transitions control from player turn to computer turn.
     */
    private void endPlayerTurn()
    {
        isPlayerTurn = false;
        turnTimer = 0;
        showText("Computer's Turn...", 300, 30);
        Greenfoot.delay(20);
    }

    /**
     * Controls computer AI decision-making.
     */
    private void handleComputerTurn()
    {
        pokemon aiMon = aiOpponent.getActivePokemon();

        if (aiMon.isOut()) {
            showText("Computer's Pokemon fainted! You Win!", 300, 30);
            Greenfoot.stop();
            return;
        }

        turnTimer++;
        if (turnTimer >= DELAY_FRAMES) {
            aiOpponent.takeTurn(player);
            isPlayerTurn = true;
            showText("Player Turn: Press [A] to Attack, [H] to Heal", 300, 30);
        }
    }
}
import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Visual HealthBar actor that tracks and displays a Pokemon's HP.
 */
public class HealthBar extends Actor
{
    private pokemon targetPokemon;
    private int width = 100;
    private int height = 12;

    public HealthBar(pokemon target) {
        this.targetPokemon = target;
        updateBar();
    }

    public void act()
    {
        if (targetPokemon != null) {
            // Keep the health bar floating directly above the Pokemon
            setLocation(targetPokemon.getX(), targetPokemon.getY() - 40);
            updateBar();
        }
    }

    /**
     * Redraws the health bar image based on target Pokemon's current HP.
     */
    private void updateBar() {
        GreenfootImage img = new GreenfootImage(width + 2, height + 2);

        // Draw border
        img.setColor(Color.BLACK);
        img.drawRect(0, 0, width + 1, height + 1);

        // Calculate fill percentage
        double hpRatio = (double) targetPokemon.getHp() / targetPokemon.getMaxHp();
        int fillWidth = (int) (width * hpRatio);

        // Choose health bar color based on percentage
        if (hpRatio > 0.5) {
            img.setColor(Color.GREEN);
        } else if (hpRatio > 0.2) {
            img.setColor(Color.YELLOW);
        } else {
            img.setColor(Color.RED);
        }

        // Draw filled health rectangle
        if (fillWidth > 0) {
            img.fillRect(1, 1, fillWidth, height);
        }

        setImage(img);
    }
}
import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class HealthBar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class HealthBar extends Actor
{
    /**
     * Act - do whatever the HealthBar wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int maxHealth;
    private int currentHealth;

    public HealthBar(int maxHealth) {
        this.maxHealth = maxHealth;
        this.currentHealth = maxHealth;
        updateImage();
    }

    public void update(int newHealth) {
        this.currentHealth = newHealth;
        updateImage();
    }

    private void updateImage() {
        int barWidth = 200;
        int barHeight = 12;
        int healthWidth = (int)((double)currentHealth / maxHealth * barWidth);

        GreenfootImage image = new GreenfootImage(barWidth + 2, barHeight + 2);
        image.setColor(Color.BLACK);
        image.fillRect(0, 0, barWidth + 2, barHeight + 2);
        image.setColor(Color.RED);
        image.fillRect(1, 1, healthWidth, barHeight);
        setImage(image);
    }
}
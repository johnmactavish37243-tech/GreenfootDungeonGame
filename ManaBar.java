import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ManaBar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ManaBar extends Actor
{
    private int maxMana;
    private int currentMana;

    /**
     * Act - do whatever the ManaBar wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public ManaBar(int maxMana) {
        this.maxMana = maxMana;
        this.currentMana = maxMana;
        update(currentMana);
    }

    public void update(int mana) {
        this.currentMana = mana;

        GreenfootImage img = new GreenfootImage(200, 10);
        img.setColor(Color.GRAY);
        img.fillRect(0, 0, 100, 10);

        img.setColor(Color.BLUE);
        int width = (int)((double)mana / maxMana * 100);
        img.fillRect(0, 0, width, 10);

        setImage(img);
    }

    public void setMaxMana(int newMax) {
        this.maxMana = newMax;
    }
}
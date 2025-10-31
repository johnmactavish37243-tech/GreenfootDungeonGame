import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class LevelDisplay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LevelDisplay extends Actor
{
    private int level;

    /**
     * Act - do whatever the LevelDisplay wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public LevelDisplay(int level) {
        this.level = level;
        update(level);
    }

    public void update(int newLevel) {
        this.level = newLevel;
        GreenfootImage img = new GreenfootImage("Level: " + level, 20, Color.YELLOW, new Color(0, 0, 0, 160));
        setImage(img);
    }
}
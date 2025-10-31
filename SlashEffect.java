import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SlashEffect here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SlashEffect extends Actor
{
    private int timer = 20;
    /**
     * Act - do whatever the SlashEffect wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public SlashEffect() {
        GreenfootImage img = new GreenfootImage(100, 100);
        img.setColor(Color.RED);
        img.drawOval(0, 0, 100, 100);
        setImage(img);
    }

    public void act() {
        timer--;
        if (timer <= 0) getWorld().removeObject(this);
    }
}
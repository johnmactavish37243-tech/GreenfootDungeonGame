import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class DashTrail here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class DashTrail extends Actor
{
    /**
     * Act - do whatever the DashTrail wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public DashTrail() {
        GreenfootImage img = new GreenfootImage(40, 40);
        img.setColor(new Color(255, 255, 255, 100)); // translucent white
        img.fillOval(0, 0, 40, 40);
        setImage(img);
    }

    public void act() {
        int currentAlpha = getImage().getTransparency();
        int newAlpha = Math.max(0, currentAlpha - 10); // Clamp to 0

        getImage().setTransparency(newAlpha);

        if (newAlpha == 0) {
        getWorld().removeObject(this);
        }
    }
}
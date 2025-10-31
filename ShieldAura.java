import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ShieldAura here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ShieldAura extends Actor
{
    private knight owner;
    /**
     * Act - do whatever the ShieldAura wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public ShieldAura(knight k) {
        owner = k;
        GreenfootImage img = new GreenfootImage(60, 60);
        img.setColor(new Color(0, 255, 255, 100)); // cyan glow
        img.fillOval(0, 0, 60, 60);
        setImage(img);
    }

    public void act() {
        if (owner.getWorld() == null || !owner.isShieldActive()) {
            getWorld().removeObject(this);
            return;
        }
        setLocation(owner.getX(), owner.getY());
    }
}
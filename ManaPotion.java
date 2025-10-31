import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ManaPotion here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ManaPotion extends Actor
{
    /**
     * Act - do whatever the ManaPotion wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public ManaPotion() {
        GreenfootImage img = new GreenfootImage(20, 20);
        img.setColor(Color.BLUE);
        img.fillOval(0, 0, 20, 20);
        setImage(img);
    }

    public void act() {
        if (isTouching(knight.class)) {
            knight k = (knight)getOneIntersectingObject(knight.class);
            k.restoreMana(30); // or however much you want
            getWorld().removeObject(this);
        }
    }
}

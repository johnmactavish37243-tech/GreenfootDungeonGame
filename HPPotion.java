import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class HPPotion here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class HPPotion extends Actor
{
    /**
     * Act - do whatever the HPPotion wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public HPPotion() {
        setImage("hp_potion.png"); // Use a red vial or glowing orb
    }

    public void act() {
        if (isTouching(knight.class)) {
            knight knight = (knight)getWorld().getObjects(knight.class).get(0);
            knight.heal(25); // Heal amount
            getWorld().removeObject(this);
        }
    }

}

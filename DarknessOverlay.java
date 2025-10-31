import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class DarknessOverlay here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class DarknessOverlay extends Actor
{
    private knight knight;

    /**
     * Act - do whatever the DarknessOverlay wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public DarknessOverlay(knight knight) {
        this.knight = knight;
        setImage("darkness_overlay.png"); // Make sure this image is in your images folder
    }

    public void act() {
    List<knight> knights = getWorld().getObjects(knight.class);
    if (knights.isEmpty()) return; // Knight is gone—do nothing

    knight k = knights.get(0);
    if (k.getWorld() == null) return; // Knight was removed—avoid crash

    setLocation(k.getX(), k.getY());
    }

}

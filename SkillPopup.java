import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import greenfoot.Font;
/**
 * Write a description of class SkillPopup here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SkillPopup extends Actor
{
    private int timer = 0;
    private knight knight;

    /**
     * Act - do whatever the SkillPopup wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public SkillPopup(String message, knight knight) {
        this.knight = knight;
        GreenfootImage img = new GreenfootImage(300, 50);
        img.setColor(new Color(0, 0, 0, 180));
        img.fillRect(0, 0, 300, 50);
        img.setColor(Color.YELLOW);
        img.setFont(new greenfoot.Font("Arial", 18));
        img.drawString(message, 20, 30);
        setImage(img);
    }

    public void act() {
        timer++;
        if (knight != null) {
            setLocation(knight.getX(), knight.getY() - 60); // float above Knight
        }
        if (timer > 100) {
            getWorld().removeObject(this);
        }
    }

}
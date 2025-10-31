import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class DemonProjectile here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class DemonProjectile extends Actor
{
    /**
     * Act - do whatever the DemonProjectile wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private double angle;
    private int speed = 4;
    private GreenfootImage[] frames = new GreenfootImage[4];
    private int frameIndex = 0;
    private int frameTimer = 0;

    public DemonProjectile(double angle) {
    this.angle = angle;

    for (int i = 0; i < frames.length; i++) {
        frames[i] = new GreenfootImage("FB00" + i + ".png");
    }

    setImage(frames[0]);
}

    public void act() {
        int dx = (int)(Math.cos(angle) * speed);
        int dy = (int)(Math.sin(angle) * speed);
        setLocation(getX() + dx, getY() + dy);

        if (isAtEdge()) {
            getWorld().removeObject(this);
        } else if (isTouching(knight.class)) {
            knight knight = (knight)getOneIntersectingObject(knight.class);
            if (knight != null) knight.takeDamage(10);
            getWorld().removeObject(this);
        }
        frameTimer++;
        if (frameTimer >= 5) { // change every 5 ticks
        frameIndex = (frameIndex + 1) % frames.length;
        setImage(frames[frameIndex]);
        frameTimer = 0;
        }
    }
}

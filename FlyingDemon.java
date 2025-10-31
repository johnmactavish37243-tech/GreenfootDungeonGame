import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class FlyingDemon here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class FlyingDemon extends Enemy
{
    private int shootCooldown = 0;
    private int speed;
    private int health;
    private GreenfootImage[] frames = new GreenfootImage[4];
    private int frameIndex = 0;
    private int frameTimer = 0;
    /**
     * Act - do whatever the FlyingDemon wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public FlyingDemon(int level) {
    super(level);
    speed = 2;
    health = 5 + level * 2;

    for (int i = 0; i < frames.length; i++) {
        frames[i] = new GreenfootImage("FlyingDemon" + i + ".png");
    }

    setImage(frames[0]);
}
private void animate() {
    frameTimer++;
    if (frameTimer >= 5) { // change every 5 ticks
        frameIndex = (frameIndex + 1) % frames.length;
        setImage(frames[frameIndex]);
        frameTimer = 0;
    }
}
    public void act() {
    animate();

    if (getWorld() instanceof MyWorld) {
        knight knight = ((MyWorld)getWorld()).getKnight();
        if (knight != null) {
            int dx = knight.getX() - getX();
            int dy = knight.getY() - getY();
            double distance = Math.sqrt(dx * dx + dy * dy);

            if (distance > 200) {
                turnTowards(knight.getX(), knight.getY());
                move(speed); // approach slowly
            } else if (distance < 150) {
                turnTowards(knight.getX(), knight.getY());
                move(-speed); // back away
            }

            shootCooldown++;
            if (shootCooldown >= 100) {
                shootAtKnight();
                shootCooldown = 0;
            }
        }
    }
}
    
    private void shootAtKnight() {
        if (getWorld() instanceof MyWorld) {
            knight knight = ((MyWorld)getWorld()).getKnight();
            if (knight != null) {
                int dx = knight.getX() - getX();
                int dy = knight.getY() - getY();
                double angle = Math.atan2(dy, dx);
                getWorld().addObject(new DemonProjectile(angle), getX(), getY());
            }
        }
    }
}


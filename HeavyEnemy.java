import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class HeavyEnemy here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class HeavyEnemy extends Actor
{
    /**
     * Act - do whatever the HeavyEnemy wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int health = 10;
    private int speed;
    private boolean isDying = false;
    private int deathFrameIndex = 0;
    private int deathCounter = 0;
    private GreenfootImage[] runFrames = new GreenfootImage[6];
    private GreenfootImage[] deathFrames = new GreenfootImage[6];
    private int frameIndex = 0;
    private int animationCounter = 0;
    private int attackCooldown = 0;
    private boolean isAttacking = false;
    private int attackFrameIndex = 0;
    private GreenfootImage[] attackFrames = new GreenfootImage[4];
    private GreenfootImage flashImage;
    private int flashCounter = -1;
    
    public HeavyEnemy(int level) {
        this.health = 20 + level * 5;
        this.speed = 1; // Slow movement
        for (int i = 0; i < 6; i++) {
            runFrames[i] = new GreenfootImage("heavy_run_" + i + ".png");
            deathFrames[i] = new GreenfootImage("heavy_death_" + i + ".png");
        }
        for (int i = 0; i < 4; i++) {
        attackFrames[i] = new GreenfootImage("heavy_attack_" + i + ".png");
        }

        setImage(runFrames[0]);
        
        flashImage = new GreenfootImage(getImage());
        flashImage.setColor(Color.RED);
        flashImage.fillRect(0, 0, flashImage.getWidth(), flashImage.getHeight());
    }

    public void act() {
    if (isDying) {
        flashCounter++;
        if (flashCounter > 10) {
            // Safely get Knight
            List<knight> knights = getWorld().getObjects(knight.class);
            if (!knights.isEmpty()) {
                knight k = knights.get(0);
                k.gainExperience(5);
            }

            // Potion drop
            if (Greenfoot.getRandomNumber(100) < 25) {
                getWorld().addObject(new HPPotion(), getX(), getY());
            }

            // Kill count
            ((MyWorld)getWorld()).incrementKillCount();

            // Remove enemy
            getWorld().removeObject(this);
        }
        return;
    }

    // Normal behavior
    chaseKnight();
    animateRun();
    maybeAttack();
    }



    private void chaseKnight() {
    List<knight> knights = getWorld().getObjects(knight.class);
    if (knights.isEmpty()) return;

    knight k = knights.get(0);
    turnTowards(k.getX(), k.getY());
    // Save current position
    int oldX = getX();
    int oldY = getY();

    // Try to move
    move(speed);

    // Check for obstacle collision
    if (isTouching(Obstacle.class)) {
        setLocation(oldX, oldY); // Undo move
    }

    }

    private void animateRun() {
        animationCounter++;
        if (animationCounter % 8 == 0) {
            frameIndex = (frameIndex + 1) % runFrames.length;
            setImage(runFrames[frameIndex]);
        }
            }

    private void maybeAttack() {
    List<knight> knights = getWorld().getObjects(knight.class);
    if (knights.isEmpty()) return;

    knight k = knights.get(0);
    if (getObjectsInRange(40, knight.class).contains(k) && attackCooldown > 90) {
        k.takeDamage(3);
        isAttacking = true;
        attackFrameIndex = 0;
        attackCooldown = 0;
    }
    }


    public void takeDamage(int dmg) {
        health -= dmg;

        if (health <= 0 && !isDying) {
        isDying = true;

        setImage(flashImage);
        flashCounter = 0;

        List<knight> knights = getWorld().getObjects(knight.class);
        if (!knights.isEmpty()) {
            knight k = knights.get(0);
            k.gainExperience(10);
        }

        if (Greenfoot.getRandomNumber(100) < 25) {
            getWorld().addObject(new HPPotion(), getX(), getY());
        }

        ((MyWorld)getWorld()).incrementKillCount();
        getWorld().removeObject(this);
        }
    }

    private void animateAttack() {
        setImage(attackFrames[attackFrameIndex]);
        attackFrameIndex++;

        if (attackFrameIndex == 2) {
            List<knight> knights = getWorld().getObjects(knight.class);
            if (!knights.isEmpty()) {
                knight k = knights.get(0);
                if (getObjectsInRange(40, knight.class).contains(k)) {
                k.takeDamage(10);
                }
            }
        }

        if (attackFrameIndex >= attackFrames.length) {
        isAttacking = false;
        attackFrameIndex = 0;
        }
    }
    
    private void animateDeath() {
        deathCounter++;
        if (deathCounter % 6 == 0) {
            setImage(deathFrames[deathFrameIndex]);
            deathFrameIndex++;
            if (deathFrameIndex >= deathFrames.length) {
                getWorld().removeObject(this);
            }
        }
        }
}
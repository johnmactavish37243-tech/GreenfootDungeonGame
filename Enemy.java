import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.List;

/**
 * Write a description of class Enemy here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Enemy extends Actor
{
    private GreenfootImage[] runFrames = new GreenfootImage[6];
    private GreenfootImage[] attackFrames = new GreenfootImage[8];
    private int frameIndex = 0;
    private int animationCounter = 0;

    private int attackCooldown = 0;
    private boolean isAttacking = false;
    private int attackFrameIndex = 0;
    private int attackCounter = 0;

    private GreenfootImage[] deathFrames = new GreenfootImage[12];
    private boolean isDying = false;
    private int deathFrameIndex = 0;
    private int deathCounter = 0;
    private int speed;
    private int health;
    /**
     * Act - do whatever the Enemy wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public Enemy(int level) {
    this.speed = Math.max(2,1 + level / 2);
    this.health = 3 + level * 2;

    for (int i = 0; i < 6; i++) {
        runFrames[i] = new GreenfootImage("enemy_run_" + i + ".png");
    }
    for (int i = 0; i < 7; i++) {
    attackFrames[i] = new GreenfootImage("enemy_attack_" + i + ".png");
    }

    for (int i = 0; i < 8; i++) {
    deathFrames[i] = new GreenfootImage("enemy_death_" + i + ".png");
    }
    setImage(runFrames[0]);
    }


    public void act() {
    if (isDying) {
        animateDeath();
        return;
    }
    
    attackCooldown++;

    if (isAttacking) {
        animateAttack(); // Only animate attack
    } else {
        chaseKnight();   // Move toward Knight
        animateRun();    // Show run animation
        maybeAttack();   // Check if it's time to attack
    }
    }


    private void animateRun() {
    animationCounter++;
    if (animationCounter % 6 == 0) {
        frameIndex = (frameIndex + 1) % runFrames.length;
        setImage(runFrames[frameIndex]);
    }
    }

    private void maybeAttack() {
        List<knight> knights = getWorld().getObjects(knight.class);
        if (knights.isEmpty()) return;

        knight k = knights.get(0);

        if (getObjectsInRange(40, knight.class).contains(k) && attackCooldown > 90) {
        k.takeDamage(30); // Deal damage
        isAttacking = true; // Trigger attack animation
        attackFrameIndex = 0;
        attackCooldown = 0; // Reset cooldown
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
    
    private boolean isBlocked(int dx, int dy) {
    int checkX = (int)(Math.cos(Math.toRadians(getRotation())) * 10);
    int checkY = (int)(Math.sin(Math.toRadians(getRotation())) * 10);

    return getOneObjectAtOffset(checkX, checkY, Obstacle.class) != null ||
           getOneObjectAtOffset(checkX, checkY, Rock.class) != null;
    }

    private void chaseKnight() {
    List<knight> knights = getWorld().getObjects(knight.class);
    if (knights.isEmpty()) return;

    knight k = knights.get(0);
    turnTowards(k.getX(), k.getY());

    // Predict movement direction
    int dx = (int)Math.round(Math.cos(Math.toRadians(getRotation())) * speed);
    int dy = (int)Math.round(Math.sin(Math.toRadians(getRotation())) * speed);

    // Check ahead before moving
    if (!isBlocked(dx, dy)) {
        setLocation(getX() + dx, getY() + dy);
    } else {
        turn(Greenfoot.getRandomNumber(90) + 45); // bounce off
    }
        }

    public void takeDamage(int dmg) {
    health -= dmg;
    if (health <= 0 && !isDying) {
        isDying = true;
        deathFrameIndex = 0;
        deathCounter = 0;

        List<knight> knights = getWorld().getObjects(knight.class);
        if (!knights.isEmpty()) {
            knight k = knights.get(0);
            k.gainExperience(25);
        }

        if (Greenfoot.getRandomNumber(100) < 25) {
            getWorld().addObject(new HPPotion(), getX(), getY());
        }

        ((MyWorld)getWorld()).incrementKillCount();
    }
    
    if (health <= 0) {
        if (Greenfoot.getRandomNumber(100) < 30) { // 30% chance
        getWorld().addObject(new ManaPotion(), getX(), getY());
        }
        getWorld().removeObject(this);
    }
        }


    private void checkIfDead() {
    if (health <= 0 && !isDying) {
        isDying = true;
        deathFrameIndex = 0;
        deathCounter = 0;
        ((MyWorld)getWorld()).incrementKillCount();
    }

    if (isDying) {
        animateDeath();
    }
    }
    private void animateDeath() {
    deathCounter++;
    if (deathCounter % 5 == 0) {
        setImage(deathFrames[deathFrameIndex]);
        deathFrameIndex++;
        if (deathFrameIndex >= deathFrames.length) {
            getWorld().removeObject(this);
        }
    }
    }
}

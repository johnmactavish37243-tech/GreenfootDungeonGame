import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class knight here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class knight extends Actor
{
    private GreenfootImage[] runRightFrames = new GreenfootImage[8];
    private GreenfootImage[] runLeftFrames = new GreenfootImage[8];
    private boolean facingRight = true;
    private int frameIndex = 0;
    private int animationCounter = 0;
    private GreenfootImage[] hurtFrames = new GreenfootImage[4];
    private HealthBar healthBar;
    
    private boolean hasDash = false;
    private boolean hasAreaSlash = false;
    private boolean hasShield = false;
    
    private boolean isHurt = false;
    private int hurtFrameIndex = 0;
    private int hurtCounter = 0;
    private int health = 200;
    private int invincibilityCounter = 0;

    private int level = 1;
    private int experience = 0;
    private int expToNextLevel = 10;
    private int baseDamage = 15 + level * 2;
    
    private int shieldTimer = 0;
    private boolean shieldActive = false;
    private int dashCooldown = 0;
    
    private int mana = 200;
    private int maxMana = 200;
    private ManaBar manaBar;
    private int manaRegenRate = 1 + (level / 5); // amount regenerated per tick
    private int manaRegenCooldown = 0;

    
    private LevelDisplay levelDisplay;

    private GreenfootImage[] attackRightFrames = new GreenfootImage[6];
    private GreenfootImage[] attackLeftFrames = new GreenfootImage[6];
    private boolean isAttacking = false;
    private int attackFrameIndex = 0;
    private int attackCounter = 0;

    public knight() {
        for (int i = 0; i < 8; i++) {
        runRightFrames[i] = new GreenfootImage("0" + i + "_RUN.png");
        runLeftFrames[i] = new GreenfootImage("0" + i + "_RUN_LEFT.png");
    }
    setImage(runRightFrames[0]);
    
    for (int i = 0; i < 6; i++) {
    attackRightFrames[i] = new GreenfootImage("attack_" + i + "_RIGHT.png");
    attackLeftFrames[i] = new GreenfootImage("attack_" + i + "_LEFT.png");
    }
    for (int i = 0; i < 4; i++) {
        hurtFrames[i] = new GreenfootImage("knight_hurt_" + i + ".png");
    }
    }

    public void setHealthBar(HealthBar hb) {
    this.healthBar = hb;
        }

    private void dash() {
    if (mana < 5) return; // Not enough mana

    int dashDistance = 25;
    int newX = facingRight ? getX() + dashDistance : getX() - dashDistance;
    newX = Math.max(0, Math.min(getWorld().getWidth() - 1, newX));
    setLocation(newX, getY());

    mana -= 5;
    if (manaBar != null) manaBar.update(mana);

    getWorld().addObject(new DashTrail(), getX(), getY());
    //Greenfoot.playSound("dash.wav");
    }

    private void areaSlash() {
    if (mana < 2) return;

    for (Object obj : getObjectsInRange(100, Enemy.class)) {
        ((Enemy)obj).takeDamage(baseDamage * 2);
    }
    for (Object obj : getObjectsInRange(100, HeavyEnemy.class)) {
        ((HeavyEnemy)obj).takeDamage(baseDamage * 2);
    }

    mana -= 2;
    if (manaBar != null) manaBar.update(mana);

    getWorld().addObject(new SlashEffect(), getX(), getY());
    //Greenfoot.playSound("slash.wav");
    }

    private void activateShield() {
    if (mana < 15 || shieldActive) return;

    shieldActive = true;
    shieldTimer = 100;

    mana -= 15;
    if (manaBar != null) manaBar.update(mana);

    getWorld().addObject(new ShieldAura(this), getX(), getY());
    //Greenfoot.playSound("shield.wav");
    }

    private void updateShield() {
    if (shieldActive) {
        shieldTimer--;
        if (shieldTimer <= 0) shieldActive = false;
    }
        }
    
    public void takeDamage(int dmg) {
        if (invincibilityCounter > 0) return; // Ignore damage during invincibility

        health -= dmg;
        invincibilityCounter = 30; // ~0.5 seconds of invincibility

        if (healthBar != null) healthBar.update(health);
        
        isHurt = true;
        hurtFrameIndex = 0;
        hurtCounter = 0;

        if (health <= 0) {
            getWorld().removeObject(this);
        }
        if (health <= 0 && getWorld() != null) {
        World world = getWorld(); 
        world.removeObject(this);// cache it before removal
        world.addObject(new GameOver(), world.getWidth()/2, world.getHeight()/2);
        }


    }

    private void levelUp() {
    level++;
    
    maxMana += 20; // or scale however you like
    mana = maxMana; // refill on level up
    
    manaBar.setMaxMana(maxMana);
    manaBar.update(mana);
    
    experience = experience - expToNextLevel;
    expToNextLevel += 10; // Optional: make next level harder
    baseDamage += 1; // Boost attack power
    System.out.println("Level up! Knight is now level " + level);
    }

    public void gainExperience(int xp) {
    experience += xp;
    if (levelDisplay != null) levelDisplay.update(level);
    
    if (experience >= level * 30) {
        level++;
        experience = 0;

        // Unlock skills at specific levels
        if (level == 2) hasDash = true;
        if (level == 5) hasAreaSlash = true;
        if (level == 10) hasShield = true;

        System.out.println("Level up! Now level " + level);
        
        if (level == 2) {
            hasDash = true;
            ((MyWorld)getWorld()).showSkillPopup("Dash Unlocked!");
        }
        if (level == 5) {
            hasAreaSlash = true;
            ((MyWorld)getWorld()).showSkillPopup("Area Slash Unlocked!");
        }
        if (level == 10) {
            hasShield = true;
            ((MyWorld)getWorld()).showSkillPopup("Shield Unlocked!");
        }

    }
    }

    /**
     * Act - do whatever the knight wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act() {
    if (dashCooldown > 0) dashCooldown--;
    
    updateShield(); 
    
    manaRegenCooldown++;
    if (manaRegenCooldown >= 30) { // every 30 ticks (~0.5 sec)
    mana = Math.min(mana + manaRegenRate, maxMana);
    manaRegenCooldown = 0;
    }
    
    if (hasDash && Greenfoot.isKeyDown("shift") && dashCooldown == 0) {
    dash();
    dashCooldown = 200; // ~3 second cooldown
    }
    updateShield();
    if (isHurt) {
        animateHurt();
        return;
    }
    if (invincibilityCounter > 0) invincibilityCounter--;
    if (!isAttacking) {
        moveControl();
        if (isMoving()) animateRun();
    }

    if (Greenfoot.isKeyDown("j") && !isAttacking) {
        isAttacking = true;
        attackFrameIndex = 0;
        attackCounter = 0;
    }
    if (hasDash && Greenfoot.isKeyDown("shift")) {
    dash();
    }

    if (hasAreaSlash && Greenfoot.isKeyDown("k")) {
    areaSlash();
    }

    if (hasShield && Greenfoot.isKeyDown("l")) {
    activateShield();
    }

    if (isAttacking) animateAttack();
    }

    private void moveControl() {
    int dx = 0;
    int dy = 0;

    if (Greenfoot.isKeyDown("a")) {
        dx = -4;
        facingRight = false;
    }
    if (Greenfoot.isKeyDown("d")) {
        dx = 4;
        facingRight = true;
    }
    if (Greenfoot.isKeyDown("w")) dy = -4;
    if (Greenfoot.isKeyDown("s")) dy = 4;
    
    int newX = getX() + dx;
    int newY = getY() + dy;
    setLocation(getX() + dx, getY() + dy);
    if (isTouching(Rock.class) || isTouching(Obstacle.class)) {
        setLocation(getX() - dx, getY() - dy); // Undo move
        }
        }

    private void animateRun() {
    animationCounter++;
    if (animationCounter % 5 == 0) {
        frameIndex = (frameIndex + 1) % runRightFrames.length;
        if (facingRight) {
            setImage(runRightFrames[frameIndex]);
        } else {
            setImage(runLeftFrames[frameIndex]);
        }
        }
    }

    private void animateHurt() {
    hurtCounter++;
    if (hurtCounter % 5 == 0) {
        setImage(hurtFrames[hurtFrameIndex]);
        hurtFrameIndex++;
        if (hurtFrameIndex >= hurtFrames.length) {
            isHurt = false;
            frameIndex = 0;
            setImage(facingRight ? runRightFrames[frameIndex] : runLeftFrames[frameIndex]);
        }
        }
    }

    private void animateAttack() {
        attackCounter++;
        if (attackCounter % 4 == 0) {
        GreenfootImage[] currentFrames = facingRight ? attackRightFrames : attackLeftFrames;
        setImage(currentFrames[attackFrameIndex]);

        // Damage enemies at impact frame
        if (attackFrameIndex == 2) {
            for (Object obj : getObjectsInRange(80, Enemy.class)) {
                ((Enemy)obj).takeDamage(baseDamage);
            }
            for (Object obj : getObjectsInRange(80, HeavyEnemy.class)) {
                ((HeavyEnemy)obj).takeDamage(baseDamage);
            }
            }

        attackFrameIndex++;

        if (attackFrameIndex >= currentFrames.length) {
            isAttacking = false;
            frameIndex = 0;
            setImage(facingRight ? runRightFrames[frameIndex] : runLeftFrames[frameIndex]);
        }
        }
    }

    public boolean isShieldActive() {
    return shieldActive;
    }   
    
    public void restoreMana(int amount) {
    mana = Math.min(maxMana, mana + amount);
    if (manaBar != null) manaBar.update(mana);
    }
    
    public void setManaBar(ManaBar bar) {
    this.manaBar = bar; 
    }

    public void setLevelDisplay(LevelDisplay display) {
    this.levelDisplay = display;
    }
    
    public void heal(int amount) {
    health += amount;
    if (health > 200) health = 200; // Cap at max
    System.out.println("Knight healed! Current HP: " + health);
    }

    public int getLevel() {
    return level; // assuming you have a field called 'level'
    }

    private boolean isMoving() {
        return Greenfoot.isKeyDown("w") || Greenfoot.isKeyDown("a") ||
               Greenfoot.isKeyDown("s") || Greenfoot.isKeyDown("d");
    }
}
import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */

public class MyWorld extends World
{
    private knight knight;
    private int killCount = 0;
    private int spawnTimer = 0;
    private int difficultyLevel = 1;
    private HealthBar healthBar;
    private GreenfootSound bgMusic;
    private int currentMusicLevel = 1;
    private int instructionTimer = 0;
    private int enemySpawnTimer = 0;
    private int spawnDelay = 200; // initial delay in ticks
    private final int MIN_SPAWN_DELAY = 60; // cap: ~1 second

     /**
     * Constructor for objects of class MyWorld.
     * 
     */
     public MyWorld()
        {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(1020, 800, 1);
        knight = new knight();
        addObject(knight, 400, 300);
        
        healthBar = new HealthBar(100);
        addObject(healthBar, 110, 30);
        
        ManaBar manaBar = new ManaBar(100);
        addObject(manaBar, 110, 50); // Adjust Y to sit under health bar
        
        LevelDisplay levelDisplay = new LevelDisplay(1);
        addObject(levelDisplay, 40, 70); // Adjust Y to sit under mana bar
        
        knight.setManaBar(manaBar);
        knight.setHealthBar(healthBar); // Your usual setup (Knight, UI, etc.)
        knight.setLevelDisplay(levelDisplay);
        
        spawnInitialRocks();
        addObject(new DarknessOverlay(knight), 400, 300);
        setPaintOrder(GameOver.class, LevelDisplay.class, ManaBar.class, HealthBar.class,DarknessOverlay.class, knight.class);
        
        bgMusic = new GreenfootSound("bg_music_1.mp3");
        bgMusic.setVolume(60); // optional
        bgMusic.playLoop();

        int rockCount = Greenfoot.getRandomNumber(2) + 4; // 4–5 rocks
        for (int i = 0; i < rockCount; i++) {
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());

        // Optional: avoid center spawn zone
        if (Math.abs(x - getWidth()/2) < 100 && Math.abs(y - getHeight()/2) < 100) {
            i--; // Retry this rock
            continue;
        }
        }
        for (int i = 0; i < 3; i++) { // spawn 3 HeavyEnemies at start
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());

        if (Math.abs(x - getWidth()/2) < 100 && Math.abs(y - getHeight()/2) < 100) {
        i--;
        continue;
        }
        addObject(new HeavyEnemy(difficultyLevel), x, y);
        }
        
        int obstacleCount = Greenfoot.getRandomNumber(4) + 5; // 5–9 obstacles
        for (int i = 0; i < obstacleCount; i++) {
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());

        // Avoid center spawn zone
        if (Math.abs(x - getWidth()/2) < 100 && Math.abs(y - getHeight()/2) < 100) {
        i--;
        continue;
        }

        int type = Greenfoot.getRandomNumber(4); // 1 to 4
        addObject(new Obstacle(type), x, y);
        
        }
        showInstructions();
        } 
    public int getKnightLevel() {
        return knight.getLevel(); // assuming knight has getLevel()
        }
    public knight getKnight() {
    return knight;
    }
    private void showInstructions() {
        showText("WASD to move", 150, 110);
        showText("J to attack", 150, 130);
        showText("Defeat enemies to level up", 150, 150);
        showText("Pick up potions to heal", 150, 170);
        showText("Game ends when health reaches 0", 150, 190);
        showText("Shift to dash", 150, 210);
        showText("K to use Shockwave", 150, 230);
        showText("L to use Shield", 150, 250);
    }
    private void clearInstructions() {
    for (int y = 110; y <= 250; y += 20) {
        showText("", 150, y);
    }
    }

    public void act() {
    instructionTimer++;
    if (instructionTimer == 1000) { // after ~5 seconds
        clearInstructions();
        }
    int knightLevel = getKnightLevel();

    // Dynamically adjust spawn delay based on level
    spawnDelay = Math.max(MIN_SPAWN_DELAY, 200 - (knightLevel * 10));

    enemySpawnTimer++;
    if (knightLevel >= 2 && getObjects(Enemy.class).size() < 3 && enemySpawnTimer >= spawnDelay) {
        spawnEnemy();
        enemySpawnTimer = 0;
    }

    // Music switch logic
        if (knightLevel >= 15 && currentMusicLevel == 1) {
        bgMusic.stop();
        bgMusic = new GreenfootSound("bg_music_2.mp3");
        bgMusic.setVolume(70);
        bgMusic.playLoop();
        currentMusicLevel = 2;
        }
        }
    
    private void spawnEnemy() {
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());
        addObject(new Enemy(difficultyLevel), x, y);
        int roll = Greenfoot.getRandomNumber(100);
    int type = Greenfoot.getRandomNumber(3); // 0 = Enemy, 1 = FastEnemy, 2 = FlyingDemon
    if (type == 0) {
    addObject(new Enemy(getKnightLevel()), x, y);
    } else if (type == 1) {
    addObject(new FlyingDemon(getKnightLevel()), x, y);
    } else {
    addObject(new HeavyEnemy(getKnightLevel()), x, y);
    }
    
    System.out.println("Spawning enemy at level " + getKnightLevel());
        }
    private void spawnInitialRocks() {
    int rockCount = Greenfoot.getRandomNumber(2) + 4; // Random between 4–5

    for (int i = 0; i < rockCount; i++) {
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());

        // Optional: avoid center spawn zone
        if (Math.abs(x - getWidth()/2) < 100 && Math.abs(y - getHeight()/2) < 100) {
            i--; // Retry this rock
            continue;
        }

        addObject(new Rock(), x, y);
    }
    }
    
    public void showSkillPopup(String message) {
    addObject(new SkillPopup(message, knight), knight.getX(), knight.getY() - 60);
    }

    public void incrementKillCount() {
        killCount++;
    }
} 

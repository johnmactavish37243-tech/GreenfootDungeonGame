import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class SplashScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class SplashScreen extends World
{

    /**
     * Constructor for objects of class SplashScreen.
     * 
     */
    public SplashScreen() {
        super(1020, 800, 1);

        GreenfootImage bg = new GreenfootImage("splash_bg.png"); // Optional background
        setBackground(bg);

        showText("⚔️ KNIGHT'S ASCENT ⚔️", getWidth()/2, 100);
        showText("Instructions:", getWidth()/2, 180);
        showText("- Use WASD to move", getWidth()/2, 210);
        showText("- Defeat enemies to level up", getWidth()/2, 240);
        showText("- Unlock skills and survive", getWidth()/2, 270);
        showText("- Game ends when your health reaches 0", getWidth()/2, 300);

        showText("Created by Ysmaýyl", getWidth()/2, 360);
        showText("Assets: Original + Open source", getWidth()/2, 390);
        showText("Press [SPACE] to begin", getWidth()/2, 450);
    }

    public void act() {
        if (Greenfoot.isKeyDown("space")) {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}
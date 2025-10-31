import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StarterWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StarterWorld extends World
{

    /**
     * Constructor for objects of class StarterWorld.
     * 
     */
    public StarterWorld() {
        super(1020, 800, 1);
        Greenfoot.setWorld(new SplashScreen()); // instantly switch to splash
    }

}
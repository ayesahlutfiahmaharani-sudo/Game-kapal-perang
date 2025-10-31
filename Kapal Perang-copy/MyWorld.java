import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.*;

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
     private int spawnTimer = 0; // untuk atur kemunculan musuh
     private Kapal_Hijau player;
    /**
     * Constructor for objects of class MyWorld.
     * 
     */
    public MyWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 400, 1); 
        
        player = new Kapal_Hijau();
        addObject(player, 100, getHeight() / 2);
        

    }
    
     public void act() {
        spawnTimer++;
        if (spawnTimer % 100 == 0) { // musuh muncul setiap 100 frame
            int y = Greenfoot.getRandomNumber(getHeight());
            addObject(new Musuh_1(), getWidth() - 20, y);
        }
    }
}

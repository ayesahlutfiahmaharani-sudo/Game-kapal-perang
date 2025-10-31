import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class WinScreen here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class winScreen extends World
{

    /**
     * Constructor for objects of class WinScreen.
     * 
     */
    public winScreen()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
        
            // Tambahkan indikator play di layar (
        addObject(new EXIT(),295,281);

    }
}

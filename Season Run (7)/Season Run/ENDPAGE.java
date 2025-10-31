import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class ENDPAGE here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class ENDPAGE extends World
{

    /**
     * Constructor for objects of class ENDPAGE.
     * 
     */
    public ENDPAGE()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1); 
    
           // Tambahkan indikator play di layar (
        addObject(new EXIT(),295,281);
    }
}
import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru_Musuh1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Peluru_Musuh1 extends Peluru_Musuh
{
    private static final int DAMAGE = 10;
    private static final int SPEED = 5;
    public Peluru_Musuh1(int rotation) {
        
        super(DAMAGE, SPEED, rotation); 
        int newWidth = 50; 
        int newHeight = 50; 
        
        if (getImage() != null) {
            getImage().scale(newWidth, newHeight); 
        }
    }
}

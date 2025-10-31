import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluruh_Musuh2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Peluruh_Musuh2 extends Peluru_Musuh
{
   private static final int DAMAGE = 15; 
    private static final int SPEED = 7;
    private static final String IMAGE_FILE = "shot4_3.png"; 
    public Peluruh_Musuh2(int rotation) {
        super(DAMAGE, SPEED, rotation); 
        setImage(IMAGE_FILE); 
        int newWidth = 50; 
        int newHeight = 50;  
        
        if (getImage() != null) {
            getImage().scale(newWidth, newHeight); 
        }
    }
}

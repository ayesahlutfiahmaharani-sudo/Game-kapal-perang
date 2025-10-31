import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru_MusuhBos here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Peluru_MusuhBos extends Peluru_Musuh
{
   private static final int DAMAGE = 25; 
    private static final int SPEED = 8;   
    private static final String IMAGE_FILE = "shot6_2.png";  

    public Peluru_MusuhBos(int rotation) {
        super(DAMAGE, SPEED, rotation); 
        setImage(IMAGE_FILE); 
        int newWidth = 125; 
        int newHeight = 125; 
        
        if (getImage() != null) {
            getImage().scale(newWidth, newHeight); 
        }
    }
}

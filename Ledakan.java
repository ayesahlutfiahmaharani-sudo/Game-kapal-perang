import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ledakan here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ledakan extends Actor
{
    protected int timer;

    public Ledakan(String imageFile) {
        // Inisialisasi gambar di sini jika diperlukan oleh Ledakan
        setImage(imageFile); 
    }
    
    public void act() 
    {
        timer--;
        if (timer <= 0) {
             if (getWorld() != null) {
                 getWorld().removeObject(this);
             }
        }
    }
}

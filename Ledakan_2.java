import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ledakan_2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ledakan_2 extends Ledakan
{
    private int timer = 30; 
    private static final String IMAGE_FILE = "Ship2_Explosion_013.png"; 
    public Ledakan_2() {
        super(IMAGE_FILE); 
    }
    
    public void act() {
        timer--;
        if (timer <= 0) {
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
}

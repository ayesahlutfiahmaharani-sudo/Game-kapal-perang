import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ledakan_3 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ledakan_3 extends Ledakan
{
    private int timer = 40; 
    private static final String IMAGE_FILE = "shot6_exp6.png"; 

    public Ledakan_3() {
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

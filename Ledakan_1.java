import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ledakan_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ledakan_1 extends Ledakan
{
    private int timer = 25;
    private static final String IMAGE_FILE = "Ship1_Explosion_008.png"; 

    public Ledakan_1() {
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

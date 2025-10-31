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

    public Ledakan_1() {
        getImage().scale(70, 70); // ukuran lebih besar untuk kapal player
    }
    
    public void act()
    {
        timer--;
        getImage().setTransparency(timer * 10); // efek memudar perlahan
        if (timer <= 0) {
            getWorld().removeObject(this);
        }
    }
}

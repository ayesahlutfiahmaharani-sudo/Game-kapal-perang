import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Ledakan_2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Ledakan_2 extends Ledakan
{
    private int timer = 20;

    public Ledakan_2() {
        getImage().scale(40, 40); // ukuran lebih kecil untuk musuh
    }
    public void act()
    {
         timer--;
        getImage().setTransparency(timer * 12); // cepat memudar
        if (timer <= 0) {
            getWorld().removeObject(this);
        }
    
    }
}

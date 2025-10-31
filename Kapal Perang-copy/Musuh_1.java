import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Musuh_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Musuh_1 extends Musuh
{
    private int shootTimer = 0;
    private int shootDelay = 70; // jeda antar tembakan
    
    public void act()
    {
        setLocation(getX() - 2, getY()); // bergerak ke kiri
        shootTimer++;
        if (shootTimer % 60 == 0) { // menembak tiap 60 frame
            getWorld().addObject(new Peluru_Musuh1(), getX() - 25, getY());
        }

        if (isAtEdge()) {
            getWorld().removeObject(this);
        }

        // jika kena peluru player
        if (isTouching(Peluru_Hijau.class)) {
        getWorld().addObject(new Ledakan_2(), getX(), getY()); // ledakan musuh
        removeTouching(Peluru_Hijau.class);
        getWorld().removeObject(this);
        }
    }
}

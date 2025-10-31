import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru_Hijau here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Peluru_Hijau extends Peluru
{
    /**
     * Act - do whatever the Peluru_Hijau wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
     move(5);
        if (isAtEdge()) getWorld().removeObject(this);
    }
}

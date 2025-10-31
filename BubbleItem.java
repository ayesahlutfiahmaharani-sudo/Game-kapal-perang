import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class BubbleItem here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class BubbleItem extends Actor
{
 public abstract void applyEffect(Kapal kapal);
    
    public void act() {
        move(-2);
        if (isAtEdge() && getX() < 10) {
            getWorld().removeObject(this);
        }
    }
}

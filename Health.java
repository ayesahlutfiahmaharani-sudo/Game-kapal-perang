import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Health here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Health extends BubbleItem
{
    public Health() {
        setImage("HP_Bonus.png");
        GreenfootImage img = getImage();
        img.scale(35, 35); 
        setImage(img);
    }
    
    public void act() {
        move(-2);
        if (isAtEdge() && getX() < 5) {
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
    
    
    public void applyEffect(Kapal kapal) {
        kapal.tambahHealth(20); 
    }
}

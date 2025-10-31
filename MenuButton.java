import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class MenuButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MenuButton extends Actor
{
   public MenuButton()
    {
        GreenfootImage img = new GreenfootImage("KEMBALI KE MENU", 24, Color.WHITE, new Color(0, 0, 0, 150));
        setImage(img);
    }
    
    public void act()
    {
        if (Greenfoot.mouseClicked(this))
        {
            Greenfoot.setWorld(new StartWorld());
        }
    }
}

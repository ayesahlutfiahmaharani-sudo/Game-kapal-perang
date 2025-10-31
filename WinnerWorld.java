import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class WinnerWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class WinnerWorld extends World
{
public WinnerWorld()
    {    
        super(800, 400, 1); 
        setBackground("2.png");
        GreenfootImage bg = new GreenfootImage("2.png");
    bg.scale(getWidth(), getHeight());
    setBackground(bg);

        
        MenuButton menuButton = new MenuButton();
        addObject(menuButton, 800 / 2, 400 - 30);
    }
}

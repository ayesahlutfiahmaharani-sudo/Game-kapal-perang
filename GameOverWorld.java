import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameOverWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameOverWorld extends World
{
public GameOverWorld()
    {    
        super(800, 400, 1);
        setBackground("3.png"); 
        GreenfootImage bg = new GreenfootImage("3.png");
    bg.scale(getWidth(), getHeight());
    setBackground(bg);

        
        MenuButton menuButton = new MenuButton();
        addObject(menuButton, 800 / 2, 400 - 30);
    }
}

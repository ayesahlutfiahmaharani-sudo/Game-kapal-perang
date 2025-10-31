import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartWorld extends World
{
    private final int WORLD_WIDTH = 800;
    private final int WORLD_HEIGHT = 400; 
    
    public StartWorld()
    {    
        super(800, 400, 1);
        setBackground("1.png");
        GreenfootImage bg = new GreenfootImage("1.png");
    bg.scale(getWidth(), getHeight());
    setBackground(bg);
        
        prepare();
    }
    
    private void prepare()
    {
        StartButton tombol = new StartButton(); 
        addObject(tombol, WORLD_WIDTH / 2, 300); 
    }
}



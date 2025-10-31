import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartButton here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartButton extends Actor
{
  private final int BUTTON_WIDTH = 150;
    private final int BUTTON_HEIGHT = 50;
    
    public StartButton() {
        GreenfootImage img = new GreenfootImage(BUTTON_WIDTH, BUTTON_HEIGHT);
        img.setColor(new Color(255, 100, 150)); 
        img.fillRect(0, 0, BUTTON_WIDTH, BUTTON_HEIGHT); 
        img.setColor(new Color(50, 50, 50, 255)); 
        int margin = 5; 
        img.fillRect(margin, margin, BUTTON_WIDTH - (margin * 2), BUTTON_HEIGHT - (margin * 2));
        
        img.setColor(new Color(255, 170, 0)); 
        img.setFont(new Font("Arial", true, false, 28)); 
        img.drawString("START", 40, 35);
        
        setImage(img);
    }
    
    public void act() {
        if (Greenfoot.mouseClicked(this)) {
            Greenfoot.setWorld(new MyWorld());
        }
    }
}

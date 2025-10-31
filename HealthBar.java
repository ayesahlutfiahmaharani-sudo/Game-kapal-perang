import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class HealthBar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class HealthBar extends Actor
{
    private int maxHealth;
    private int currentHealth;
    private int width;
    private int height;
    private String type; 

    public HealthBar(int maxHealth, int currentHealth, int width, int height, String type) {
        this.maxHealth = maxHealth;
        this.currentHealth = currentHealth;
        this.width = width;
        this.height = height;
        this.type = type;
        update(currentHealth);
    }
    
    public void update(int health) {
        this.currentHealth = health;
        GreenfootImage bar = new GreenfootImage(width + 2, height + 2); 
        
        bar.setColor(Color.GRAY);
        bar.drawRect(0, 0, width + 1, height + 1);
        
        double ratio = (double)currentHealth / maxHealth;
        int barWidth = (int)(width * ratio);
        
        if (type.equals("player")) {
            bar.setColor(new Color(50, 200, 50)); 
        } else {
            bar.setColor(new Color(200, 50, 50)); 
        }
        
        bar.fillRect(1, 1, barWidth, height);
        setImage(bar);
    }
}

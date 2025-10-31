import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Musuh_Bos here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Musuh_Bos extends Musuh
{
  private int health = 300; 
    private final int MAX_HEALTH = 300;
    private HealthBar healthBar; 
    private int gerakTimer = 0; 
    private long lastShotTime = 0;
    private final long BOSS_FIRE_RATE_MS = 500; 

    public Musuh_Bos() {
        setImage("Ship6.png"); 
        setRotation(180);
        GreenfootImage img = getImage();
        img.scale(100, 100); 
        setImage(img);
    }

    protected void addedToWorld(World world) {
        healthBar = new HealthBar(MAX_HEALTH, health, 150, 10, "boss");
        world.addObject(healthBar, getX(), getY() - getImage().getHeight() / 2 - 10); 
    }
    
    public void act() {
        gerakBos(); 
        tembakBos(); 
        if (healthBar != null && healthBar.getWorld() != null) {
            healthBar.setLocation(getX(), getY() - getImage().getHeight() / 2 - 10);
        }
        if (getX() < 10) {
             if (getWorld() != null) {
                 if (healthBar != null && healthBar.getWorld() != null) {
                     getWorld().removeObject(healthBar);
                 }
                 getWorld().removeObject(this); 
             }
             return; 
        }
    }

    public void ambilKerusakan(int damage) {
        health -= damage;
        if (healthBar != null) {
            healthBar.update(health);
        }
        
        if (health <= 0) {
            MyWorld world = (MyWorld) getWorld();
            if (world != null) {
                world.tambahSkor(100); 
                world.addObject(new Ledakan_3(), getX(), getY());
                
                if (healthBar != null && healthBar.getWorld() != null) {
                    world.removeObject(healthBar);
                }
                world.removeObject(this);
            }
        }
    }
    
    private void gerakBos() {
        gerakTimer++;
        if (gerakTimer <= 100) {
            setLocation(getX(), getY() + 1);
        } else if (gerakTimer <= 200) {
            setLocation(getX(), getY() - 1);
        } else {
            gerakTimer = 0;
        }
    }
    private void tembakBos() {
         long currentTime = System.currentTimeMillis();
         
    if (currentTime - lastShotTime >= BOSS_FIRE_RATE_MS) {
        if (getWorld() != null) {
            getWorld().addObject(
                new Peluru_MusuhBos (getRotation()), 
                getX() - getImage().getWidth() / 2 - 10, 
                getY()
            );
        }
        lastShotTime = currentTime;
    }
    }
}

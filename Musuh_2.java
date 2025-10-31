import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Musuh_2 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Musuh_2 extends Musuh
{
    private int health = 35; 
    private long lastShotTime = 0;
    private final long FIRE_RATE_MS = 1000; 

    public Musuh_2() {
        setImage("Ship3.png"); 
        setRotation(180); 
        GreenfootImage img = getImage();
        img.scale(100, 100);
        setImage(img);
    }

    public void act() {
        move(3); 
        tembak();
        if (getX() < 5) { 
            if (getWorld() != null) {
                getWorld().removeObject(this); 
            }
        }
    }

    public void ambilKerusakan(int damage) {
        health -= damage;
        if (health <= 0) {
            MyWorld world = (MyWorld) getWorld();
            if (world != null) {
                world.tambahSkor(15);
                world.musuhMati(); 
                world.addObject(new Ledakan_2(), getX(), getY());
                world.removeObject(this);
            }
        }
    }
    
    private void tembak() {
        long currentTime = System.currentTimeMillis();
    
    if (currentTime - lastShotTime >= FIRE_RATE_MS) {
        if (getWorld() != null) {
            getWorld().addObject(
                new Peluruh_Musuh2 (getRotation()), 
                getX() - getImage().getWidth() / 2 - 10, 
                getY()
            );
        }
        lastShotTime = currentTime; 
    }
    }
    
    
}

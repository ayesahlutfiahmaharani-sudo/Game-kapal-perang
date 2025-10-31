import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Musuh_1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Musuh_1 extends Musuh
{
  private int health = 30; 
    private long lastShotTime = 0;
    private final long FIRE_RATE_MS = 1500;

    public Musuh_1() {
        setImage("Ship2.png"); 
        setRotation(180);
        GreenfootImage img = getImage();
        img.scale(80, 80); 
        setImage(img);
    }

    public void act() {
        move(2); 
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
                world.tambahSkor(10);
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
                new Peluru_Musuh1(getRotation()), 
                getX() - getImage().getWidth() / 2 - 10, 
                getY()
            );
        }
        lastShotTime = currentTime; 
        }
    }

}

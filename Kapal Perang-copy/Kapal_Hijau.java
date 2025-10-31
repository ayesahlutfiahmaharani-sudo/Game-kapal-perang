import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Kapal_Hijau here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Kapal_Hijau extends Kapal
{
    private int shootTimer = 0;
    private int health = 3;

    public void act()
    {
        moveControl();
        autoShoot();
        checkHit();
    }

    
     private void moveControl() {
        if (Greenfoot.isKeyDown("up")) setLocation(getX(), getY() - 3);
        if (Greenfoot.isKeyDown("down")) setLocation(getX(), getY() + 3);
        if (Greenfoot.isKeyDown("left")) setLocation(getX() - 3, getY());
        if (Greenfoot.isKeyDown("right")) setLocation(getX() + 3, getY());
    }

    private void autoShoot() {
        shootTimer++;
        if (shootTimer % 25 == 0) { // peluru otomatis tiap 25 frame
            getWorld().addObject(new Peluru_Hijau(), getX() + 30, getY());
        }
    }

    private void checkHit() {
    if (isTouching(Peluru_Musuh1.class)) {
        getWorld().addObject(new Ledakan_1(), getX(), getY()); // ledakan player
        removeTouching(Peluru_Musuh1.class);
        health--;
        System.out.println("Kapal terkena! Sisa nyawa: " + health);

        if (health <= 0) {
            getWorld().addObject(new Ledakan_1(), getX(), getY());
            getWorld().addObject(new GameOverText(), getWorld().getWidth()/2, getWorld().getHeight()/2);
            getWorld().removeObject(this);
            Greenfoot.stop();
            }
        }
    }
    
    public void kenaTembak() {
    health--;
    System.out.println("Kapal terkena! Sisa nyawa: " + health);
    getWorld().addObject(new Ledakan_1(), getX(), getY());

    if (health <= 0) {
        getWorld().addObject(new GameOverText(), getWorld().getWidth()/2, getWorld().getHeight()/2);
        getWorld().removeObject(this);
        Greenfoot.stop();
    }
}
}

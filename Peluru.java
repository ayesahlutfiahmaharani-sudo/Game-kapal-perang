import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public abstract class Peluru extends Actor
{
   protected int damage; 
    protected int speed;

    public Peluru(int damage, int speed, int rotation) {
        this.damage = damage;
        this.speed = speed;
        setRotation(rotation); 
    }

    public void act() {
        move(speed);
        if (isAtEdge()) {
            getWorld().removeObject(this);
            return;
        }
        cekTabrakan();
    }
    public abstract void cekTabrakan();
}


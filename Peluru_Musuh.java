import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru_Musuh here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public  abstract class Peluru_Musuh extends Peluru
{
    public Peluru_Musuh(int damage, int speed) {
        super(damage, speed, 180); 
    }

    public Peluru_Musuh(int damage, int speed, int rotation) {
        super(damage, speed, rotation); 
    }

    public void cekTabrakan() {
        Kapal kapal = (Kapal) getOneIntersectingObject(Kapal.class);
        if (kapal != null && !kapal.isInvulnerable()) {
            kapal.ambilKerusakan(damage);
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
}

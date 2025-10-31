import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru_Hijau here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public  class Peluru_Hijau extends Peluru
{
    private static final int DAMAGE = 15;
    private static final int SPEED = 10;
   public Peluru_Hijau() {
        super(15, 10, 0); 
        setImage("shot1_3.png");
    }
    
    public void cekTabrakan() {
        Musuh musuh = (Musuh) getOneIntersectingObject(Musuh.class);
        if (musuh != null) {
            musuh.ambilKerusakan(damage);
            getWorld().removeObject(this);
        }
    }
}

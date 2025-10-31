import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class PeluruKapalUp here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class PeluruUpgrade extends Peluru
{
   private static final int DAMAGE = 20; 
    private static final int SPEED = 12; 
    
    public PeluruUpgrade(int rotationOffset) {
         super(15, 9, rotationOffset);
        setImage("shot5_exp2.png"); 
        GreenfootImage img = getImage();
        img.scale(125, 50);
        setImage(img);
    }

    public void cekTabrakan() {
        Musuh musuh = (Musuh) getOneIntersectingObject(Musuh.class);
        if (musuh != null) {
            musuh.ambilKerusakan(damage);
            getWorld().addObject(new Ledakan_2(), getX(), getY());
            if (getWorld() != null) {
                getWorld().removeObject(this);
            }
        }
    }
}

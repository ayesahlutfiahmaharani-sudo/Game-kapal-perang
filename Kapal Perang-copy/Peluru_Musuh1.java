import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Peluru_Musuh1 here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Peluru_Musuh1 extends Peluru
{
    private int speed = 5;

    public void act()
    {
      setLocation(getX() - 5, getY()); // bergerak ke kiri

        // Hapus kalau sudah keluar dari layar
        if (isAtEdge() || getX() <= 0)
        {
            getWorld().removeObject(this);
            return;
        }

        // Pastikan tidak menabrak apa pun setelah dihapus
        if (getWorld() != null && isTouching(Kapal_Hijau.class)) {
            Kapal_Hijau kapal = (Kapal_Hijau) getOneIntersectingObject(Kapal_Hijau.class);
            if (kapal != null) kapal.kenaTembak(); // panggil fungsi di Kapal_Hijau
            getWorld().removeObject(this);
        }
    }
}

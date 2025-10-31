import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class LedakanUp here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class LedakanUp extends Ledakan
{
   private Kapal newKapal;
    private int timer = 20; 
    private int spawnX;
    private int spawnY;
    private static final String IMAGE_FILE = "Ship5_Explosion_013"; 
    public LedakanUp(Kapal kapal, int x, int y) {
        super(IMAGE_FILE); 
        
        newKapal = kapal;
        spawnX = x;
        spawnY = y;
        setImage(IMAGE_FILE); 
    }
    
    public void act() {
        timer--;
        if (timer <= 0) {
            World world = getWorld();
            if (world != null) {
                world.addObject(newKapal, spawnX, spawnY);
                world.removeObject(this); 
            }
        }
    }
}

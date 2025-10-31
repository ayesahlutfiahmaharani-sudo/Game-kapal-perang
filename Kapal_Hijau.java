import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Kapal_Hijau here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Kapal_Hijau extends Kapal
{
  private int health = 150; 
    private final int MAX_HEALTH = 150;
    private HealthBar healthBar; 
    
    private long lastShotTime = 0;
    private final long FIRE_RATE_MS = 200; 
    private final int KECEPATAN_GERAK = 5; 
    
    private boolean invulnerable = false; 
    private int invulTimer = 0; 
    private final int INVUL_DURATION = 100;
    
    private boolean upgraded = false;   
    private long upgradeStartTime = 0;      
    private final long upgradeDuration = 10000; 

    public Kapal_Hijau() { 
        setImage("Ship1.png"); 
    }
    
    public Kapal_Hijau(int currentHealth, HealthBar bar) { 
        this(); 
        this.health = currentHealth; 
        this.healthBar = bar; 
    }
    
    protected void addedToWorld(World world) {
        if (healthBar == null) { 
             healthBar = new HealthBar(MAX_HEALTH, health, 80, 8, "player"); 
        }
        world.addObject(healthBar, 80, world.getHeight() - 20); 
    }

    public void act() {
        kontrolPemain(); 
        tembak(); 
        cekAmbilItem(); 
        handleInvulnerability();
        cekUpgradeWaktu();
        
        if (healthBar != null && healthBar.getWorld() != null) { 
            healthBar.setLocation(80, getWorld().getHeight() - 20); 
        }
    }
    
    private void kontrolPemain() {
        if (Greenfoot.isKeyDown("up")) setLocation(getX(), getY() - KECEPATAN_GERAK);
        if (Greenfoot.isKeyDown("down")) setLocation(getX(), getY() + KECEPATAN_GERAK);
        if (Greenfoot.isKeyDown("left")) setLocation(getX() - KECEPATAN_GERAK, getY());
        if (Greenfoot.isKeyDown("right")) setLocation(getX() + KECEPATAN_GERAK, getY());
        cekBatasWorld();
    }
    
    private void cekBatasWorld() {
        if (getX() < 25) setLocation(25, getY());
        if (getX() > getWorld().getWidth() / 2) setLocation(getWorld().getWidth() / 2, getY());
        if (getY() < 25) setLocation(getX(), 25);
        if (getY() > getWorld().getHeight() - 25) setLocation(getX(), getWorld().getHeight() - 25);
    }
    
    private void tembak() {
    long currentTime = System.currentTimeMillis();

    if (currentTime - lastShotTime >= FIRE_RATE_MS) {
        if (getWorld() != null) {
            if (upgraded) {
                getWorld().addObject(new PeluruUpgrade(0), getX() + 25, getY());
                getWorld().addObject(new PeluruUpgrade(-10), getX() + 25, getY());
                getWorld().addObject(new PeluruUpgrade(10), getX() + 25, getY());
            } else {
                getWorld().addObject(new Peluru_Hijau(), getX() + 25, getY());
            }
        }
        lastShotTime = currentTime;
    }
}
    
    private void handleInvulnerability() { /* ... */
        if (invulnerable) {
            invulTimer--;
            if (invulTimer % 10 < 5) { getImage().setTransparency(150); } else { getImage().setTransparency(255); }
            if (invulTimer <= 0) { invulnerable = false; getImage().setTransparency(255); }
        }
    }
    
    private void cekAmbilItem() {
        BubbleItem item = (BubbleItem) getOneIntersectingObject(BubbleItem.class);
    if (item != null) {
        item.applyEffect(this); 
        if (getWorld() != null) { 
            if (item.getWorld() != null) { 
                getWorld().removeObject(item);
            }
        }
    }
    }
    
    public void upgrade() {
    upgraded = true;
    upgradeStartTime = System.currentTimeMillis();
    }
    
    public void ambilKerusakan(int damage) {
        if (!invulnerable) {
            health -= damage;
            healthBar.update(health);
            
            if (health <= 0) {
                if (getWorld() != null) {
                    getWorld().addObject(new Ledakan_1(), getX(), getY());
                    getWorld().removeObject(this);
                    Greenfoot.setWorld(new GameOverWorld()); 
                }
            } else {
                invulnerable = true;
                invulTimer = INVUL_DURATION;
            }
        }
    }

    public void tambahHealth(int amount) {
        health += amount;
        if (health > MAX_HEALTH) {
            health = MAX_HEALTH;
        }
        healthBar.update(health);
    }
    
    public boolean isInvulnerable() {
        return invulnerable;
    }
    private void cekUpgradeWaktu() {
    if (upgraded && System.currentTimeMillis() - upgradeStartTime >= upgradeDuration) {
        upgraded = false;
    }
    }
}
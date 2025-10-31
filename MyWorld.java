import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)
import java.util.*;

/**
 * Write a description of class MyWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class MyWorld extends World
{
  private final int WORLD_WIDTH = 800; 
    private final int WORLD_HEIGHT = 400; 
private int score = 0;
    private int actCounter = 0; 
    private int enemiesKilled = 0; 
    
    private final int BOS_SPAWN_THRESHOLD = 30; 
    private boolean bossSpawned = false; 
    
    private int spawnRateMusuh1 = 65;
    private int spawnRateMusuh2 = 50;
    
    public MyWorld()
    {    
        super(800, 400, 1); 
        Greenfoot.setSpeed(50); 
        setBackground("d3fb4e90-8e57-4aa8-84b6-2e5a80834161.jpeg"); 
        
        prepare();
    }
    
    /**
     * Metode untuk menyiapkan aktor awal di World (Kapal, Score).
     */
    private void prepare()
    {
        Kapal_Hijau kapal = new Kapal_Hijau(); 
        addObject(kapal, 50, WORLD_HEIGHT / 2); 
    
        showText("Score: " + score, 50, 20);
        

    }
    
    public void act() {
        actCounter++;
        spawnMusuh();
        spawnItem(); 
        cekKondisiBoss();
        showText("Score: " + score, 50, 20);
    }
    
    
    private void spawnMusuh() {
        if (Greenfoot.getRandomNumber(100) < 2) { 
        int randomMusuhType = Greenfoot.getRandomNumber(2);
        int y = Greenfoot.getRandomNumber(getHeight() - 50) + 25;
        int x = getWidth() + 50;
        
        if (randomMusuhType == 0) {
            addObject(new Musuh_1(), x, y);
        } else {
            addObject(new Musuh_2(), x, y);
        }
    }
    }

    /**
     * Mengatur logika spawning item Health dan Upgrade secara acak.
     */
    private void spawnItem() {
        if (actCounter % 500 == 0 && Greenfoot.getRandomNumber(100) < 80) { 
             int y = Greenfoot.getRandomNumber(getHeight() - 50) + 25;
             addObject(new Health(), getWidth(), y);
        }
        if (actCounter % 1000 == 0 && Greenfoot.getRandomNumber(100) < 80) { 
             int y = Greenfoot.getRandomNumber(getHeight() - 50) + 25;
             addObject(new Change(), getWidth(), y);
        }
    }
    
    /**
     * Menambahkan skor ke total. Dipanggil dari class Musuh setelah hancur.
     */
    public void tambahSkor(int points) { 
        score += points; 
    }
    
    /**
     * Menghitung musuh kecil yang telah dihancurkan. Dipanggil dari class Musuh setelah hancur.
     */
    public void musuhMati() { 
        if (!bossSpawned) {
            enemiesKilled++;
        }
    }
    
    /**
     * Cek apakah Boss harus di-spawn atau Boss sudah dikalahkan.
     */
    public void cekKondisiBoss() {
        if (!bossSpawned && enemiesKilled >= BOS_SPAWN_THRESHOLD) {
            spawnBoss();
        }
        
        if (bossSpawned) {
            List<Musuh_Bos> bossList = getObjects(Musuh_Bos.class);
            if (bossList.isEmpty()) {
                Greenfoot.setWorld(new WinnerWorld());
            }
        }
    }
    
    /**
     * Membuat dan menempatkan Musuh_Bos.
     */
    private void spawnBoss() {
        bossSpawned = true;
        Musuh_Bos boss = new Musuh_Bos();
        addObject(boss, getWidth() - 100, getHeight() / 2);
    }
}


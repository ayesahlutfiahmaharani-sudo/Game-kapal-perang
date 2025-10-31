import greenfoot.*;  // Import semua kelas Greenfoot

public class Enemy extends Actor {
    protected int speed;  // Kecepatan umum untuk semua musuh
    protected static ScoreBoard scoreBoard; // Referensi ke ScoreBoard

    public Enemy(int speed) {
        this.speed = speed;
    }

    public void moveEnemy() {
        setLocation(getX() - speed, getY());  // Gerakkan musuh ke kiri
    }

    public void checkOffScreen() {
        if (getX() < 10) {  // Jika musuh keluar dari layar
            getWorld().removeObject(this);  // Hapus musuh dari dunia
        }
    }

    // Metode untuk mengatur ScoreBoard
    public static void setScoreBoard(ScoreBoard sb) {
        scoreBoard = sb; // Simpan referensi ke ScoreBoard
    }
    
    public void act() {
        moveEnemy();  // Setiap musuh akan bergerak ke kiri secara default
        checkOffScreen();  // Cek jika musuh keluar dari layar
    }
}

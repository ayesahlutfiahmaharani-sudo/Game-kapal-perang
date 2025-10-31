
import greenfoot.*;  // Import semua kelas Greenfoot

public class ScoreBoard extends Actor {
    private int score = 0;  // Skor pemain
    private int timer = 0;  // Timer untuk menghitung setiap 5 detik

    public ScoreBoard() {
        updateImage();  // Menampilkan skor awal
    }

    public void act() {
        timer++;
        
        // Menambahkan skor setiap detik (300 ticks, karena 1 detik = 60 ticks di Greenfoot)
        if (timer >= 300) {
            addScore(1);  // Tambah skor sebesar 1
            timer = 0;  // Reset timer
        }
    }

    // Metode untuk menambah skor dan memperbarui tampilan
    public void addScore(int points) {
        score += points;
        updateImage();
    }

    // Memperbarui tampilan gambar dengan skor terbaru
    private void updateImage() {
        setImage(new GreenfootImage("Score: " + score, 24, Color.BLACK, Color.WHITE));
    }

    // Mendapatkan skor saat ini (bisa dipanggil dari kelas lain)
    public int getScore() {
        return score;
    }
}
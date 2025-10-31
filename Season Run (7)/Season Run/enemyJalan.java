import greenfoot.GreenfootImage;

public class enemyJalan extends Enemy {
    private ScoreBoard scoreBoard; // Variabel untuk ScoreBoard
    private GreenfootImage[] images; // Array untuk gambar animasi
    private int currentFrame = 0; // Frame saat ini untuk animasi
    private int frameCounter = 0; // Counter untuk frame animasi
    private int frameDelay = 10; // Delay antara frame animasi

    public enemyJalan(ScoreBoard scoreBoard) {
        super(2);  // Panggil konstruktor superclass dan kirimkan kecepatan 2
        this.scoreBoard = scoreBoard; // Simpan referensi ke ScoreBoard
        setImage("wombat.png"); // Gambar default
    }

    @Override
    public void act() {
        super.act();  // Panggil metode act() dari superclass Enemy untuk perilaku umum

        if (scoreBoard.getScore() >= 200) {
            animateEnemy(); // Panggil metode untuk animasi jika skor >= 200
        } else if (scoreBoard.getScore() >= 100) {
            setImage("kepiting.png"); // Ganti gambar jika skor >= 100
        }
    }
    
    
    @Override
    public void moveEnemy() {
        setLocation(getX() - speed, getY()); // Musuh bergerak lurus ke kiri
    }

    private void startAnimation() {
        // Inisialisasi gambar animasi jika belum diinisialisasi
        if (images == null) {
            images = new GreenfootImage[2]; // Misalnya 2 frame animasi
            images[0] = new GreenfootImage("beruang1.png"); // Gambar animasi frame 1
            images[1] = new GreenfootImage("beruang2.png"); // Gambar animasi frame 2
        }
    }

    private void animateEnemy() {
        startAnimation(); // Pastikan gambar animasi sudah diinisialisasi

        frameCounter++; // Increment counter setiap frame
        if (frameCounter >= frameDelay) {
            frameCounter = 0; // Reset counter
            currentFrame = (currentFrame + 1) % images.length; // Pindah ke frame berikutnya
            setImage(images[currentFrame]); // Set gambar sesuai frame saat ini
        }
    }
}

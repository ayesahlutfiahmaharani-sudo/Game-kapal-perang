import greenfoot.*;  // Import Greenfoot

public class EnemyTerbang extends Enemy implements Dive {
    private ScoreBoard scoreBoard; // Variabel untuk ScoreBoard
    private int diveSpeed = 8; // Kecepatan dive
    private boolean isDiving = false; // Status apakah enemy sedang dive

    // Variabel untuk animasi dua frame
    private GreenfootImage[] images; 
    private int currentFrame = 0;
    private int frameCounter = 0;
    private int frameDelay = 10; // Delay antar frame animasi

    // Constructor dari EnemyTerbang yang memanggil constructor Enemy
    public EnemyTerbang(int speed, ScoreBoard scoreBoard) {
        super(speed);  // Memanggil constructor dari superclass Enemy dengan parameter speed
        this.scoreBoard = scoreBoard; // Simpan referensi ke ScoreBoard

        // Inisialisasi gambar animasi untuk burung
        images = new GreenfootImage[2];
        images[0] = new GreenfootImage("burung1.png"); // Frame 1
        images[1] = new GreenfootImage("burung2.png"); // Frame 2

        setImage("Ikan.png"); // Gambar awal
    }

    @Override
    public void act() {
        super.act();  // Panggil metode act() dari superclass Enemy untuk perilaku umum

        // Setelah memanggil super.act(), cek apakah aktor masih ada di dunia
        if (getWorld() == null) {
            return;  // Jika objek sudah dihapus dari dunia, hentikan eksekusi lebih lanjut
        }

        // Cek skor dan jalankan animasi jika skor >= 200
        if (scoreBoard.getScore() >= 200) {
            animateEnemy(); // Ganti gambar dan jalankan animasi
        }

        // Panggil gerakan dive, misalnya ke player yang merupakan target
        Player target = (Player) getWorld().getObjects(Player.class).get(0); // Ambil referensi player
        diveTowardsTarget(target); // Gerakan dive
    }

    // Implementasi dari metode dive pada interface Dive
    @Override
    public void diveTowardsTarget(Player target) {
        if (target != null) {
            // Ambil posisi player
            int playerX = target.getX();
            int playerY = target.getY();

            // Jika enemy belum dalam status dive, mulai gerakan dive
            if (!isDiving && Math.abs(getX() - playerX) < 50) {
                isDiving = true; // Tandai bahwa enemy mulai dive
            }

            // Jika sedang dive, arahkan langsung ke posisi player
            if (isDiving) {
                // Hitung arah x dan y menuju player
                int deltaX = playerX - getX();
                int deltaY = playerY - getY();

                // Hitung jarak ke player
                double distance = Math.sqrt(deltaX * deltaX + deltaY * deltaY);

                // Tentukan kecepatan untuk gerakan berdasarkan jarak
                int moveX = (int) (deltaX / distance * diveSpeed);
                int moveY = (int) (deltaY / distance * diveSpeed);

                // Pindahkan enemy ke arah player
                setLocation(getX() + moveX, getY() + moveY);

                // Jika enemy sudah mencapai posisi player, hentikan dive
                if (Math.abs(getX() - playerX) <= diveSpeed && Math.abs(getY() - playerY) <= diveSpeed) {
                    isDiving = false; // Dive selesai
                }
            } else {
                // Jika belum dive, gerakkan ke kiri (gerakan horizontal normal)
                setLocation(getX() - speed, getY());
            }
        }
    }

    private void animateEnemy() {
        frameCounter++; // Tambahkan counter setiap frame
        if (frameCounter >= frameDelay) {
            frameCounter = 0; // Reset counter
            currentFrame = (currentFrame + 1) % images.length; // Pindah ke frame berikutnya
            setImage(images[currentFrame]); // Set gambar sesuai frame saat ini
        }
    }
}

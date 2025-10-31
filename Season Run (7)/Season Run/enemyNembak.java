import greenfoot.*;  // Import semua kelas Greenfoot

public class enemyNembak extends Enemy {
    private int shootTimer = 0;  // Timer untuk menembak
    private int shootInterval = 100;  // Interval menembak
    private boolean canShoot = true; // Kontrol untuk menembak

    // Variabel untuk animasi dua frame
    private GreenfootImage[] images; 
    private int currentFrame = 0;
    private int frameCounter = 0;
    private int frameDelay = 10; // Delay antar frame animasi

    public enemyNembak() {
        super(2);  // Set kecepatan musuh menembak (bisa diubah sesuai kebutuhan)
        
        // Inisialisasi gambar untuk animasi
        images = new GreenfootImage[2];
        images[0] = new GreenfootImage("salju1.png"); // Frame 1
        images[1] = new GreenfootImage("salju2.png"); // Frame 2
        setImage(images[currentFrame]); // Set gambar pertama
    }

    public void act() {
        super.act();  // Panggil metode act() dari superclass Enemy untuk bergerak
        animateNembak(); // Jalankan animasi

        if (canShoot) {
            shootTimer++;
            // Menembak secara acak
            if (Greenfoot.getRandomNumber(200) < 1) { // 1% kemungkinan untuk menembak
                shoot();
            }
        } else {
            // Memeriksa apakah proyektil sudah hilang
            if (getWorld().getObjects(ProjectileEnemy.class).isEmpty()) {
                canShoot = true; // Jika tidak ada proyektil, izinkan menembak lagi
            }
        }
    }

    private void shoot() {
        ProjectileEnemy projectile = new ProjectileEnemy();  // Buat proyektil baru
        getWorld().addObject(projectile, getX(), getY());  // Tambahkan proyektil ke dunia
        projectile.setRotation(180); // Atur arah proyektil ke kiri (180 derajat)
        canShoot = false; // Set kontrol untuk tidak menembak lagi
    }

    // Metode untuk animasi musuh menembak
    private void animateNembak() {
        frameCounter++; // Increment counter setiap frame
        if (frameCounter >= frameDelay) { // Jika mencapai delay
            frameCounter = 0; // Reset counter
            currentFrame = (currentFrame + 1) % images.length; // Pindah ke frame berikutnya
            setImage(images[currentFrame]); // Set gambar baru
        }
    }
}

import greenfoot.*;  // Import semua kelas Greenfoot

public class Koin extends Actor {
    private GreenfootImage[] images; // Array untuk menyimpan gambar
    private int currentFrame = 0; // Frame saat ini
    private int frameDelay = 10; // Delay antara frame
    private int frameCounter = 0; // Counter untuk menghitung frame
    private int waveOffset; // Offset untuk gelombang
    private int speed; // Kecepatan gerakan

    public Koin() {
        // Inisialisasi variabel
        waveOffset = 0; // Offset gelombang
        speed = 2; // Kecepatan koin

        // Inisialisasi gambar
        images = new GreenfootImage[2]; // Hanya 2 frame
        images[0] = new GreenfootImage("koin1.png"); // Gambar koin frame 1
        images[1] = new GreenfootImage("koin2.png"); // Gambar koin frame 2
        setImage(images[currentFrame]); // Set gambar pertama
    }

    public void act() {
        moveLeft(); // Panggil metode untuk menggerakkan koin ke kiri
        waveMotion(); // Panggil metode untuk gerakan bergelombang
        animateKoin(); // Panggil metode untuk animasi koin
        checkRemove(); // Cek untuk menghapus koin
    }

    private void moveLeft() {
        setLocation(getX() - speed, getY()); // Gerakkan koin ke kiri
    }

    private void waveMotion() {
        // Hitung posisi y baru dengan gelombang sinus
        int newY = (int) (Math.sin(Math.toRadians(waveOffset)) * 30) + getWorld().getHeight() / 2; // Gelombang dengan amplitudo 30
        setLocation(getX(), newY); // Atur posisi baru
        waveOffset += 5; // Meningkatkan offset untuk gelombang di setiap frame
    }

    private void animateKoin() {
        frameCounter++; // Increment counter setiap frame
        if (frameCounter >= frameDelay) { // Jika mencapai delay
            frameCounter = 0; // Reset counter
            currentFrame = (currentFrame + 1) % images.length; // Pindah ke frame berikutnya
            setImage(images[currentFrame]); // Set gambar baru
        }
    }

    private void checkRemove() {
        // Hapus koin jika mencapai sisi kiri layar
        if (getX() <= 0) {
            getWorld().removeObject(this); // Hapus koin
        }
    }
}

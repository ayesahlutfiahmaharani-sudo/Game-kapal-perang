import greenfoot.*;  // Import semua kelas Greenfoot

public class ProjectilePlayer extends Projectile {
    private boolean isActive = true; // Flag untuk menentukan apakah peluru aktif

    // Konstruktor untuk mengatur kecepatan proyektil
    public ProjectilePlayer(int speed) {
        super(speed);  // Memanggil konstruktor superclass
    }

    public void act() {
        move();  // Gerakkan proyektil
        checkCollision(); // Mengecek apakah proyektil mengenai musuh
    }

    protected void move() {
        if (!isActive) return; // Jika tidak aktif, tidak perlu bergerak

        setLocation(getX() + speed, getY()); // Gerakkan proyektil ke kanan

        // Cek apakah peluru keluar dari layar
        if (isAtEdge()) {
            getWorld().removeObject(this); // Hapus peluru jika keluar dari layar
            isActive = false; // Tandai sebagai tidak aktif
        }
    }

    private void checkCollision() {
        if (!isActive) return; // Cek jika peluru sudah dihapus

        Actor enemy = getOneIntersectingObject(Enemy.class);
        if (enemy != null) {
            getWorld().removeObject(enemy); // Hapus musuh jika peluru mengenai
            getWorld().removeObject(this); // Hapus peluru setelah mengenai musuh
            isActive = false; // Tandai sebagai tidak aktif
        }
    }
}

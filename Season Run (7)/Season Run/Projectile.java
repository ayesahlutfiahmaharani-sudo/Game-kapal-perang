import greenfoot.*;  // Import semua kelas Greenfoot

public class Projectile extends Actor {
    protected int speed;  // Kecepatan proyektil

    // Konstruktor untuk mengatur kecepatan proyektil
    public Projectile(int speed) {
        this.speed = speed;
    }

    public void act() {
        move();  // Gerakkan proyektil
        checkOffScreen();  // Cek jika proyektil keluar dari layar

        // Pastikan objek masih ada di dunia sebelum cek tabrakan
        if (getWorld() != null) {  
            checkProjectileCollision();  // Cek apakah bertabrakan dengan proyektil lawan
        }
    }

    protected void move() {
        setLocation(getX() - speed, getY());  // Gerakkan proyektil ke kiri
    }

    void checkOffScreen() {
        // Cek jika proyektil keluar dari layar
        if (getX() <= 0 || getX() >= getWorld().getWidth()) {
            getWorld().removeObject(this);  // Hapus proyektil dari dunia
            return;  // Keluar dari method setelah objek dihapus
        }
    }

    // Cek tabrakan antar-proyektil
    protected void checkProjectileCollision() {
        if (this instanceof ProjectilePlayer) {
            ProjectileEnemy enemyProjectile = (ProjectileEnemy) getOneIntersectingObject(ProjectileEnemy.class);
            if (enemyProjectile != null) {
                getWorld().removeObject(enemyProjectile);  // Hapus proyektil musuh jika terjadi tabrakan
                getWorld().removeObject(this);  // Hapus proyektil player juga
            }
        } else if (this instanceof ProjectileEnemy) {
            ProjectilePlayer playerProjectile = (ProjectilePlayer) getOneIntersectingObject(ProjectilePlayer.class);
            if (playerProjectile != null) {
                getWorld().removeObject(playerProjectile);  // Hapus proyektil player jika terjadi tabrakan
                getWorld().removeObject(this);  // Hapus proyektil musuh juga
            }
        }
    }
}

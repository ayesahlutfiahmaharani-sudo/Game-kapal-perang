import greenfoot.*;  // Import semua kelas Greenfoot

public class ProjectileEnemy extends Projectile {
    
    // Konstruktor untuk mengatur kecepatan proyektil
    public ProjectileEnemy() {
        super(5);  // Mengatur kecepatan menjadi 5
    }

    @Override
    protected void move() {
        super.move();  // Panggil metode move dari superclass
        // Di sini bisa ditambahkan logika tambahan jika diperlukan
    }
    

}

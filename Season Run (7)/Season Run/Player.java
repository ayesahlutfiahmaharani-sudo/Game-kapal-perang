import greenfoot.*;  // Import library Greenfoot

public class Player extends Actor {
    private int jumpStrength = 15;
    private int gravity = 1;
    private int verticalSpeed = 0;
    private boolean isOnGround = true;
    private int groundLevel;
    private int moveSpeed = 5; // Kecepatan pemain
    private int bulletCooldown = 20;
    private int cooldownTimer = 0;

    private int nyawa = 5;  // Mulai dengan 3 nyawa
    private boolean isRespawning = false; // Menandai apakah pemain sedang respawn

    private boolean isInIframe = false; // Menandai apakah pemain dalam iframe
    private int iframeDuration = 60; // Durasi iframe dalam frame (1 detik)
    private int iframeCounter = 0; // Counter untuk iframe

    private int powerUpTimer = 0; // Timer untuk menghitung durasi power-up aktif
    
      // Variabel untuk animasi
    private GreenfootImage[] images; // Array untuk menyimpan gambar animasi
    private int currentFrame = 0; // Frame saat ini
    private int frameDelay = 10; // Delay antara frame
    private int frameCounter = 0; // Counter untuk menghitung frame

    public Player() {
        // Inisialisasi gambar animasi
        images = new GreenfootImage[2]; // Hanya 2 frame
        images[0] = new GreenfootImage("player1.png"); // Gambar player frame 1
        images[1] = new GreenfootImage("player2.png"); // Gambar player frame 2
        setImage(images[currentFrame]); // Set gambar pertama
    }

    public void act() {
        if (groundLevel == 0) {  
            groundLevel = getWorld().getHeight() - getImage().getHeight() / 2; 
        }
        
        if (!isRespawning) { // Hanya jika tidak dalam keadaan respawn
            animatePlayer(); 
            movePlayer();
            jump();
            applyGravity();
            checkGround();
            shoot();
            cooldownTimer--;
            
            checkForCoinCollision(); // Tambahkan pemanggilan ini


            // Mengecek apakah terkena musuh atau proyektil
            if (isHitByEnemy() || isHitByProjectile()) {
                if (!isInIframe) { // Hanya jika tidak dalam iframe
                    kurangiNyawa();  // Kurangi nyawa jika terkena
                    activateIframe(); // Mengaktifkan iframe
                    respawn(); // Memanggil metode respawn
                }
            }

            // Mengelola iframe
            if (isInIframe) {
                iframeCounter--;
                if (iframeCounter <= 0) {
                    isInIframe = false; // Matikan iframe setelah durasi habis
                } else {
                    // Bergantian gambar untuk efek berkedip
    
                }
            }

        } else {
            // Logika selama respawn (misalnya, menunggu beberapa detik sebelum bisa bermain lagi)
            waitForRespawn();
        }
    }

    private void movePlayer() {
    int worldWidth = getWorld().getWidth(); // Mendapatkan lebar dunia
    int halfWidth = getImage().getWidth() / 2; // Mendapatkan setengah lebar gambar pemain

    if (Greenfoot.isKeyDown("left")) {
        // Cek apakah pemain tidak berada di sisi kiri layar
        if (getX() - moveSpeed - halfWidth > 0) {
            setLocation(getX() - moveSpeed, getY());
        } else {
            setLocation(halfWidth, getY()); // Pindah ke posisi terdepan di sisi kiri
        }
    }
    if (Greenfoot.isKeyDown("right")) {
        // Cek apakah pemain tidak berada di sisi kanan layar
        if (getX() + moveSpeed + halfWidth < worldWidth) {
            setLocation(getX() + moveSpeed, getY());
        } else {
            setLocation(worldWidth - halfWidth, getY()); // Pindah ke posisi terdepan di sisi kanan
        }
    }
    }

    private void jump() {
        if (Greenfoot.isKeyDown("up") && isOnGround) {
            verticalSpeed = -jumpStrength;
            isOnGround = false;
        }
        setLocation(getX(), getY() + verticalSpeed);
    }

    private void applyGravity() {
        verticalSpeed += gravity;
        setLocation(getX(), getY() + verticalSpeed);
    }

    private void checkGround() {
        if (getY() >= groundLevel) {
            verticalSpeed = 0;
            setLocation(getX(), groundLevel);
            isOnGround = true;
        } else {
            isOnGround = false;
        }
    }

     private void shoot() {
    if (cooldownTimer <= 0) {
        if (Greenfoot.isKeyDown("space")) {
            // Menembak ke depan
            ProjectilePlayer bullet = new ProjectilePlayer(10); // 10 adalah kecepatan peluru
            Greenfoot.playSound("playerShoot.mp3");  // Mainkan suara menembak
            getWorld().addObject(bullet, getX(), getY());
            bullet.setRotation(0); // Arahkan peluru ke kanan (depan)
            cooldownTimer = bulletCooldown;
        } 
        else if (Greenfoot.isKeyDown("shift")) {
            // Menembak ke belakang
            ProjectilePlayer bullet = new ProjectilePlayer(-10); // -10 adalah kecepatan peluru ke arah kiri
            Greenfoot.playSound("playerShoot.mp3");  // Mainkan suara menembak
            getWorld().addObject(bullet, getX(), getY());
            bullet.setRotation(180); // Arahkan peluru ke kiri (belakang)
            cooldownTimer = bulletCooldown;
        }
    }
    }
    
     private void checkForCoinCollision() {
    Koin coin = (Koin) getOneIntersectingObject(Koin.class);  // Cek tabrakan dengan koin
    if (coin != null) {
        Greenfoot.playSound("coin-sound.mp3");  // Mainkan suara koin
        getWorld().removeObject(coin);  // Hapus koin dari dunia
        MyWorld world = (MyWorld) getWorld();  // Ambil dunia
        world.addKoin(); // Tambahkan koin di dunia
        // Tidak perlu memanggil world.updateScore(); karena update sudah dilakukan di addKoin()
    }
    }

    public boolean isHitByEnemy() {
        Actor enemy = getOneIntersectingObject(Enemy.class);
        return enemy != null;
    }

    public boolean isHitByProjectile() {
        Actor enemyProjectile = getOneIntersectingObject(ProjectileEnemy.class);
        return enemyProjectile != null;
    }
    
    public boolean hasActivePowerUp() {
    return powerUpTimer > 0; // Mengembalikan true jika power-up aktif
    }


    public void kurangiNyawa() {
    nyawa--; // Mengurangi nyawa

    // Menghapus objek nyawa sesuai dengan jumlah yang tersisa
    if (nyawa == 4) {
        if (!getWorld().getObjects(Nyawa5.class).isEmpty()) {
            getWorld().removeObject(getWorld().getObjects(Nyawa5.class).get(0));
            Greenfoot.playSound("playerHit.wav");  // Mainkan suara hit
        }
    } else if (nyawa == 3) {
        if (!getWorld().getObjects(Nyawa4.class).isEmpty()) {
            getWorld().removeObject(getWorld().getObjects(Nyawa4.class).get(0));
            Greenfoot.playSound("playerHit.wav");  // Mainkan suara hit
        }
    } else if (nyawa == 2) {
        if (!getWorld().getObjects(Nyawa3.class).isEmpty()) {
            getWorld().removeObject(getWorld().getObjects(Nyawa3.class).get(0));
            Greenfoot.playSound("playerHit.wav");  // Mainkan suara hit
        }
    } else if (nyawa == 1) {
        if (!getWorld().getObjects(Nyawa2.class).isEmpty()) {
            getWorld().removeObject(getWorld().getObjects(Nyawa2.class).get(0));
            Greenfoot.playSound("playerHit.wav");  // Mainkan suara hit
        }
    } else if (nyawa == 0) {
        
        // Berhenti semua lagu sebelum game over
        MyWorld world = (MyWorld) getWorld();
        world.stopAllSongs(); // Memanggil metode untuk menghentikan lagu
        if (!getWorld().getObjects(Nyawa1.class).isEmpty()) {
            getWorld().removeObject(getWorld().getObjects(Nyawa1.class).get(0));
            Greenfoot.playSound("playerHit.wav");  // Mainkan suara hit
        }
        gameOver(); // Memanggil metode gameOver jika nyawa habis
    }
    }
   


    public void activateIframe() {
        isInIframe = true; // Aktifkan iframe
        iframeCounter = iframeDuration; // Set counter iframe
    }

    public int getMoveSpeed() {
        return moveSpeed; // Mengembalikan kecepatan pemain
    }

    public void setMoveSpeed(int moveSpeed) {
        this.moveSpeed = moveSpeed; // Menetapkan kecepatan pemain
    }

    public void respawn() {
        if (nyawa > 0) { // Pastikan nyawa masih ada
            isRespawning = true; // Tandai bahwa pemain sedang respawn
            setLocation(100, groundLevel); // Mengatur posisi respawn
            verticalSpeed = 0; // Reset kecepatan vertikal
            Greenfoot.delay(30); // Menunggu beberapa langkah sebelum pemain bisa bermain lagi
            isRespawning = false; // Set kembali ke false setelah respawn selesai
        }
    }

    public void waitForRespawn() {
    }
    
      // Metode untuk animasi player
    private void animatePlayer() {
        frameCounter++; // Tambah counter frame
        if (frameCounter >= frameDelay) { // Jika counter mencapai delay
            frameCounter = 0; // Reset counter
            currentFrame = (currentFrame + 1) % images.length; // Ganti frame berikutnya
            setImage(images[currentFrame]); // Set gambar sesuai frame
        }
    }

    public void gameOver() {
        Greenfoot.delay (1) ;
        Greenfoot.setWorld(new ENDPAGE());
    }
}

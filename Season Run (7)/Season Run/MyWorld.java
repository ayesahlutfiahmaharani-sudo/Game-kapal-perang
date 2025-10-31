import greenfoot.*;  // Import semua kelas Greenfoot
import greenfoot.GreenfootImage;

public class MyWorld extends World implements SoundStop {
    // Variabel untuk skor dan koin
    private ScoreBoard scoreBoard;  // Objek ScoreBoard
    private int koinCount; // Jumlah koin yang dikumpulkan

    // Variabel untuk spawn musuh dan tantangan
    private int spawnChallengeTimer; // Timer untuk spawn tantangan
    private int enemySpawnTimer = 0;  // Timer untuk spawn musuh
    private int spawnInterval = 100;  // Interval waktu kemunculan musuh
    private int spawnKoinTimer; // Timer untuk spawn koin

    // Variabel untuk level
    private int currentLevel; // Menyimpan level saat ini
    
    // Gambar background
    private GreenfootImage background1;
    private GreenfootImage background2;
    private GreenfootImage background3;
    
    // Sound background music
    private GreenfootSound songLevel1;
    private GreenfootSound songLevel2;
    private GreenfootSound songLevel3;

    public MyWorld() {
        super(800, 600, 1); // Atur ukuran dunia
        currentLevel = 1; // Set level awal
        background1 = new GreenfootImage("hijauLevel1.jpg"); // Gambar background level 1
        background2 = new GreenfootImage("biruLevel2.png"); // Gambar background level 2
        background3 = new GreenfootImage("putihLevel3.png"); //Gambar background level 3
        setBackground(background1); // Set background awal
        this.spawnInterval = spawnInterval;  // Set spawn interval untuk tiap level
        prepare();  // Panggil metode prepare untuk mempersiapkan dunia
        
         // Menyiapkan sound background
        songLevel1 = new GreenfootSound("songLevel1.mp3");
        songLevel2 = new GreenfootSound("songLevel2.mp3");
        songLevel3 = new GreenfootSound("songLevel3.mp3");

        // Mulai musik level 1
        songLevel1.playLoop();

        
        Greenfoot.setSpeed(50); // Set kecepatan Greenfoot ke 50 untuk menjaga 30 FPS

        // Inisialisasi variabel
        spawnChallengeTimer = 0; // Inisialisasi timer spawn tantangan
        spawnKoinTimer = 0; // Inisialisasi timer spawn koin
        koinCount = 0; // Inisialisasi jumlah koin
    }   

    public void act() {
        
        manageChallenges();  // Mengelola tantangan (musuh)
        increaseScoreOverTime(); // Menambahkan skor berdasarkan waktu
        spawnKoin(); // Panggil metode untuk memunculkan koin
        updateScoreDisplay(); // Memperbarui tampilan skor dan koin
        spawnEnemies();  // Memunculkan musuh
        scrollBackground(); // Menggulir latar belakang
        checkBackgroundAndLevel(); // Mengecek dan mengelola background dan level
        
        
    }

    private void checkBackgroundAndLevel() {
    // Cek apakah level harus ditingkatkan dan background diubah
    if (scoreBoard.getScore() >= 300) {
        // Ketika skor mencapai 300, buka layar kemenangan
        Greenfoot.setWorld(new winScreen());
        songLevel1.stop();
        songLevel2.stop();
        songLevel3.stop();

    } else if (scoreBoard.getScore() >= 200 && currentLevel == 2) {
        currentLevel = 3; 
        setBackground(background3); // Mengganti background ke level 3

        // Berhenti dan ganti musik level 2 dengan level 3
        songLevel2.stop();
        songLevel3.playLoop();
    } else if (scoreBoard.getScore() >= 100 && currentLevel == 1) {
        currentLevel = 2; 
        setBackground(background2); // Mengganti background ke level 2

        // Berhenti dan ganti musik level 1 dengan level 2
        songLevel1.stop();
        songLevel2.playLoop();
    }
    }       

    private void prepare() {
        Player player = new Player();  // Buat pemain baru
        addObject(player, 100, getHeight() / 2);  // Tambahkan pemain di posisi kiri tengah layar
        
        // Tambahkan indikator nyawa di layar (Nyawa5, Nyawa4, Nyawa3, Nyawa2, Nyawa1)
        addObject(new Nyawa5(), 250, 30);
        addObject(new Nyawa4(), 200, 30);
        addObject(new Nyawa3(), 150, 30);
        addObject(new Nyawa2(), 100, 30);
        addObject(new Nyawa1(), 50, 30);

        // Buat objek ScoreBoard dan koin
        scoreBoard = new ScoreBoard();  
        addObject(scoreBoard, 82, 60);  // Tambahkan ke dunia
        addObject(new koinDisplay(), 680, 20);
        
    }

    private void manageChallenges() {
        spawnChallengeTimer++;
        if (spawnChallengeTimer >= 100) {
            int randomNumber = Greenfoot.getRandomNumber(100);

            // Logika spawn musuh berdasarkan level
            if (randomNumber < 5) {
                addObject(new enemyJalan(scoreBoard), getWidth(), getHeight() - 30); // Spawn di bagian bawah layar
            }

            spawnChallengeTimer = 0; // Reset timer
        }
    }
    
    private void increaseScore() {
        scoreBoard.addScore(1); // Panggil metode untuk menambah skor dari ScoreBoard
    }

    private void updateScoreDisplay() {
        showText("Koin: " + koinCount, 730, 20); // Menampilkan jumlah koin di layar
    }

    // Menambahkan skor setiap detik
    private void increaseScoreOverTime() {
        if (Greenfoot.getRandomNumber(60) == 0) { // Setiap 1 detik (60 frame per detik)
            increaseScore(); // Tambahkan 1 ke skor
        }
    }

    private void spawnEnemies() {
        enemySpawnTimer++;  // Tambahkan timer setiap frame

        if (enemySpawnTimer >= spawnInterval) {
            int randomEnemyType = Greenfoot.getRandomNumber(3); // Menghasilkan angka acak antara 0 dan 2

            if (randomEnemyType == 0) {
                addObject(new enemyJalan(scoreBoard), getWidth(), getHeight() - 30);  // Spawn enemyJalan
            } else if (randomEnemyType == 1 && scoreBoard.getScore() >= 100) {
                spawnEnemyTerbang();  // Memunculkan musuh terbang
            } else if (randomEnemyType == 2 && currentLevel == 3) {
                spawnEnemyTembak(); // Memunculkan musuh tembak
            }
            enemySpawnTimer = 0;  // Reset timer setelah musuh muncul
        }
    }

    // Memunculkan musuh terbang
    private void spawnEnemyTerbang() {
        int speed = 5;  // Misalnya kita tetapkan kecepatan terjun musuh terbang menjadi 5
        EnemyTerbang enemy = new EnemyTerbang(speed, scoreBoard);  // Buat musuh terbang dengan parameter speed
        int spawnY = Greenfoot.getRandomNumber(getHeight() / 2);  // Tentukan posisi Y acak di setengah atas
        addObject(enemy, getWidth(), spawnY);  // Tambahkan musuh di sisi kanan layar
    }
    
    private void spawnEnemyTembak() {
        enemyNembak enemy = new enemyNembak();  // Buat musuh yang bisa menembak
        int spawnY = getHeight() - 30;  // Tentukan posisi Y di bagian bawah
        addObject(enemy, getWidth(), spawnY);  // Tambahkan musuh di sisi kanan layar
    }

    private void scrollBackground() {
        GreenfootImage bg = new GreenfootImage(getBackground());
        getBackground().drawImage(bg, -1, 0);
        getBackground().drawImage(bg, getWidth() - 11, 0);
    }

    private void spawnKoin() {
        spawnKoinTimer++;
        if (spawnKoinTimer >= 300) { // 300 frame = 5 detik (dalam 60 FPS)
            Koin koin = new Koin(); // Spawn 1 koin
            int y = Greenfoot.getRandomNumber(getHeight() - 100) + 100; // Posisi Y acak
            addObject(koin, getWidth(), y); // Tambahkan koin ke dunia
            spawnKoinTimer = 0; // Reset timer setelah spawn
        }
    }
    
    //Mematikan lagu background
    @Override
        public void stopAllSongs() {
        songLevel1.stop();
        songLevel2.stop();
        songLevel3.stop();
    }


    public void addKoin() {
        koinCount++; // Tambah jumlah koin
        scoreBoard.addScore(10); // Memperbarui skor ketika koin diambil
    }
}

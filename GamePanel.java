// GamePanel.java - Main game panel with game loop
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Player player;
    private List<Enemy> enemies;
    private List<Bullet> bullets;
    private Timer gameTimer;
    private Random random;
    private int score = 0;
    
    // Game constants
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int PLAYER_SIZE = 30;
    private static final int ENEMY_SIZE = 25;
    
    public GamePanel() {
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        
        // Initialize game objects
        player = new Player(WIDTH / 2, HEIGHT - 50, PLAYER_SIZE);
        enemies = new ArrayList<Enemy>();
        bullets = new ArrayList<Bullet>();
        random = new Random();
        
        // Create initial enemies
        spawnEnemies();
        
        // Start game loop (≈60 FPS)
        gameTimer = new Timer(16, this);
        gameTimer.start();
    }
    
    private void spawnEnemies() {
        for (int i = 0; i < 5; i++) {
            int x = random.nextInt(WIDTH - ENEMY_SIZE);
            int y = random.nextInt(HEIGHT / 2);
            
            // Create different enemy types (Polymorphism)
            if (random.nextBoolean()) {
                enemies.add(new BasicEnemy(x, y, ENEMY_SIZE));
            } else {
                enemies.add(new FastEnemy(x, y, ENEMY_SIZE));
            }
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // Draw player
        player.draw(g);
        
        // Draw all enemies (Polymorphism in action!)
        for (Enemy enemy : enemies) {
            enemy.draw(g);
        }
        
        // Draw all bullets
        for (Bullet bullet : bullets) {
            bullet.draw(g);
        }
        
        // Draw game info
        g.setColor(Color.WHITE);
        g.drawString("Enemies: " + enemies.size(), 10, 20);
        g.drawString("Bullets: " + bullets.size(), 10, 40);
        
        // Game over message
        if (player.getHealth() <= 0) {
            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 36));
            g.drawString("GAME OVER", WIDTH/2 - 100, HEIGHT/2);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Final Score: " + score, WIDTH/2 - 60, HEIGHT/2 + 40);
        }
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        if (player.getHealth() <= 0) return;
        
        // Update player position
        player.update();
        
        // Update enemies and check collisions
        for (Enemy enemy : new ArrayList<Enemy>(enemies)) {
            enemy.update();
            
            // Check collision with player
            if (player.collidesWith(enemy)) {
                player.takeDamage(10);
                enemies.remove(enemy);
                continue;
            }
            
            // Remove enemies that go off screen
            if (enemy.getY() > HEIGHT) {
                enemies.remove(enemy);
            }
        }
        
        // Update bullets and check collisions
        for (Bullet bullet : new ArrayList<Bullet>(bullets)) {
            bullet.update();
            
            // Check bullet-enemy collision
            for (Enemy enemy : new ArrayList<Enemy>(enemies)) {
                if (bullet.collidesWith(enemy)) {
                    bullets.remove(bullet);
                    enemies.remove(enemy);
                    score += 10;
                    break;
                }
            }
            
            // Remove bullets that go off screen
            if (bullet.getY() < 0) {
                bullets.remove(bullet);
            }
        }
        
        // Spawn new enemies occasionally
        if (enemies.size() < 8 && random.nextInt(100) < 2) {
            int x = random.nextInt(WIDTH - ENEMY_SIZE);
            if (random.nextBoolean()) {
                enemies.add(new BasicEnemy(x, -ENEMY_SIZE, ENEMY_SIZE));
            } else {
                enemies.add(new FastEnemy(x, -ENEMY_SIZE, ENEMY_SIZE));
            }
        }
        
        repaint();
        
        // Update the main window with current score and health
        updateParentInfo();
    }
    
    private void updateParentInfo() {
        Container parent = getParent();
        while (parent != null && !(parent instanceof VisualSpaceGame)) {
            parent = parent.getParent();
        }
        if (parent instanceof VisualSpaceGame) {
            ((VisualSpaceGame) parent).updateGameInfo(score, player.getHealth());
        }
    }
    
    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                player.setMovingLeft(true);
                break;
            case KeyEvent.VK_RIGHT:
                player.setMovingRight(true);
                break;
            case KeyEvent.VK_UP:
                player.setMovingUp(true);
                break;
            case KeyEvent.VK_DOWN:
                player.setMovingDown(true);
                break;
            case KeyEvent.VK_SPACE:
                bullets.add(player.shoot());
                break;
        }
    }
    
    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT:
                player.setMovingLeft(false);
                break;
            case KeyEvent.VK_RIGHT:
                player.setMovingRight(false);
                break;
            case KeyEvent.VK_UP:
                player.setMovingUp(false);
                break;
            case KeyEvent.VK_DOWN:
                player.setMovingDown(false);
                break;
        }
    }
    
    @Override
    public void keyTyped(KeyEvent e) {}
}
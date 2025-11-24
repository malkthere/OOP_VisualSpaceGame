// Player.java - Player spaceship class
import java.awt.*;

public class Player extends GameObject {
    private int health;
    private boolean movingLeft, movingRight, movingUp, movingDown;
    
    public Player(int x, int y, int size) {
        super(x, y, size);
        this.health = 100;
    }
    
    @Override
    public void draw(Graphics g) {
        // Draw player as a spaceship
        g.setColor(Color.CYAN);
        g.fillRect(x, y, width, height);
        
        // Draw spaceship details
        g.setColor(Color.WHITE);
        g.fillPolygon(new int[]{x, x + width/2, x + width}, 
                     new int[]{y + height, y, y + height}, 3);
    }
    
    @Override
    public void update() {
        // Handle movement based on keyboard input
        if (movingLeft) x -= 5;
        if (movingRight) x += 5;
        if (movingUp) y -= 5;
        if (movingDown) y += 5;
        
        // Keep player within screen bounds
        x = Math.max(0, Math.min(770, x));
        y = Math.max(0, Math.min(570, y));
    }
    
    public Bullet shoot() {
        // Create a new bullet at player's position
        return new Bullet(x + width/2 - 2, y, 4, 10);
    }
    
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) health = 0;
    }
    
    // Movement control methods
    public void setMovingLeft(boolean moving) { movingLeft = moving; }
    public void setMovingRight(boolean moving) { movingRight = moving; }
    public void setMovingUp(boolean moving) { movingUp = moving; }
    public void setMovingDown(boolean moving) { movingDown = moving; }
    
    public int getHealth() { return health; }
}
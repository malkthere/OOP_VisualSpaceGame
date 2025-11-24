// Bullet.java - Player bullet class
import java.awt.*;

public class Bullet extends GameObject {
    
    public Bullet(int x, int y, int size, int speed) {
        super(x, y, size);
        this.speedY = -speed; // Move upward (negative Y)
    }
    
    @Override
    public void draw(Graphics g) {
        // Draw as a yellow rectangle
        g.setColor(Color.YELLOW);
        g.fillRect(x, y, width, height);
    }
    
    @Override
    public void update() {
        // Move upward
        y += speedY;
    }
}
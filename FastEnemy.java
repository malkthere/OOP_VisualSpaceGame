// FastEnemy.java - Fast-moving enemy implementation
import java.awt.*;

public class FastEnemy extends Enemy {
    
    public FastEnemy(int x, int y, int size) {
        super(x, y, size);
        this.color = Color.ORANGE;
        this.speedY = 4; // Faster than basic enemy
    }
    
    @Override
    public void draw(Graphics g) {
        // Draw as an orange square with X pattern
        g.setColor(color);
        g.fillRect(x, y, width, height);
        g.setColor(Color.YELLOW);
        g.drawLine(x, y, x + width, y + height);
        g.drawLine(x + width, y, x, y + height);
    }
    
    @Override
    public void specialAbility() {
        // Fast enemy can increase speed
        speedY++;
        System.out.println("Fast enemy speeds up!");
    }
}
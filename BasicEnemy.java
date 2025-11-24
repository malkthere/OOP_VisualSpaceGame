// BasicEnemy.java - Standard enemy implementation
import java.awt.*;

public class BasicEnemy extends Enemy {
    
    public BasicEnemy(int x, int y, int size) {
        super(x, y, size);
        this.color = Color.RED;
    }
    
    @Override
    public void draw(Graphics g) {
        // Draw as a red circle with white center
        g.setColor(color);
        g.fillOval(x, y, width, height);
        g.setColor(Color.WHITE);
        g.fillOval(x + width/4, y + height/4, width/2, height/2);
    }
    
    @Override
    public void specialAbility() {
        // Basic enemy has no special ability
        System.out.println("Basic enemy attacks!");
    }
}
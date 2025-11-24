// Enemy.java - Abstract base class for all enemies
import java.awt.*;

public abstract class Enemy extends GameObject {
    protected Color color;
    
    public Enemy(int x, int y, int size) {
        super(x, y, size);
        speedY = 2; // Default downward speed
    }
    
    @Override
    public void update() {
        // Move downward
        y += speedY;
    }
    
    // Enemy-specific abstract method
    public abstract void specialAbility();
}
// GameObject.java - Abstract base class for all game objects
import java.awt.*;

public abstract class GameObject {
    protected int x, y;
    protected int width, height;
    protected int speedX, speedY;
    
    public GameObject(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.width = size;
        this.height = size;
    }
    
    // Abstract methods that must be implemented by subclasses
    public abstract void draw(Graphics g);
    public abstract void update();
    
    // Common collision detection for all game objects
    public boolean collidesWith(GameObject other) {
        return x < other.x + other.width &&
               x + width > other.x &&
               y < other.y + other.height &&
               y + height > other.y;
    }
    
    // Getters and setters (Encapsulation)
    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setX(int x) { this.x = x; }
    public void setY(int y) { this.y = y; }
}
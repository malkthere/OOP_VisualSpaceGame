// VisualSpaceGame.java - Main game window
import javax.swing.*;
import java.awt.*;

public class VisualSpaceGame extends JFrame {
    private GamePanel gamePanel;
    private JLabel scoreLabel;
    private JLabel healthLabel;
    
    public VisualSpaceGame() {
        setTitle("Space Defender - OOP Demo");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        
        // Create main panel with game info
        JPanel infoPanel = new JPanel(new GridLayout(1, 3));
        scoreLabel = new JLabel("Score: 0", SwingConstants.CENTER);
        healthLabel = new JLabel("Health: 100", SwingConstants.CENTER);
        JLabel controlsLabel = new JLabel("Controls: ← → ↑ ↓ SPACE", SwingConstants.CENTER);
        
        infoPanel.add(scoreLabel);
        infoPanel.add(healthLabel);
        infoPanel.add(controlsLabel);
        infoPanel.setBackground(Color.BLACK);
        
        scoreLabel.setForeground(Color.WHITE);
        healthLabel.setForeground(Color.WHITE);
        controlsLabel.setForeground(Color.YELLOW);
        
        // Create game panel
        gamePanel = new GamePanel();
        
        // Add components to frame
        add(infoPanel, BorderLayout.NORTH);
        add(gamePanel, BorderLayout.CENTER);
        
        pack();
        setLocationRelativeTo(null);
    }
    
    public void updateGameInfo(int score, int health) {
        scoreLabel.setText("Score: " + score);
        healthLabel.setText("Health: " + health);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VisualSpaceGame game = new VisualSpaceGame();
            game.setVisible(true);
        });
    }
}
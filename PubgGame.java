import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class PubgGame extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private int playerX = 300, playerY = 300; // Player initial position
    private int playerHealth = 100;
    private int score = 0;
    private boolean gameRunning = true;

    private ArrayList<Rectangle> bullets = new ArrayList<>();
    private ArrayList<Rectangle> enemies = new ArrayList<>();
    private ArrayList<Rectangle> items = new ArrayList<>(); // Health packs and weapons

    private Random random = new Random();

    public PubgGame() {
        this.setFocusable(true);
        this.addKeyListener(this);
        timer = new Timer(20, this); // Game update timer
        timer.start();
        spawnEnemies(5); // Initial enemies
        spawnItems(3);   // Initial items
    }

    private void spawnEnemies(int count) {
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(600);
            int y = random.nextInt(400);
            enemies.add(new Rectangle(x, y, 40, 40));
        }
    }

    private void spawnItems(int count) {
        for (int i = 0; i < count; i++) {
            int x = random.nextInt(600);
            int y = random.nextInt(400);
            items.add(new Rectangle(x, y, 20, 20));
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (gameRunning) {
            // Background
            g.setColor(Color.GRAY);
            g.fillRect(0, 0, getWidth(), getHeight());

            // Player
            g.setColor(Color.GREEN);
            g.fillRect(playerX, playerY, 40, 40);

            // Health bar
            g.setColor(Color.RED);
            g.fillRect(10, 10, playerHealth * 2, 20);
            g.setColor(Color.WHITE);
            g.drawRect(10, 10, 200, 20);
            g.drawString("Health: " + playerHealth, 220, 25);

            // Score
            g.drawString("Score: " + score, getWidth() - 100, 25);

            // Bullets
            g.setColor(Color.YELLOW);
            for (Rectangle bullet : bullets) {
                g.fillRect(bullet.x, bullet.y, bullet.width, bullet.height);
            }

            // Enemies
            g.setColor(Color.RED);
            for (Rectangle enemy : enemies) {
                g.fillRect(enemy.x, enemy.y, enemy.width, enemy.height);
            }

            // Items
            g.setColor(Color.BLUE);
            for (Rectangle item : items) {
                g.fillRect(item.x, item.y, item.width, item.height);
            }
        } else {
            // Game over screen
            g.setColor(Color.BLACK);
            g.fillRect(0, 0, getWidth(), getHeight());
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 50));
            g.drawString("GAME OVER", getWidth() / 2 - 150, getHeight() / 2 - 50);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            g.drawString("Final Score: " + score, getWidth() / 2 - 70, getHeight() / 2);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!gameRunning) return;

        // Move bullets
        Iterator<Rectangle> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Rectangle bullet = bulletIterator.next();
            bullet.y -= 10; // Move bullet upward
            if (bullet.y < 0) bulletIterator.remove();
        }

        // Enemy behavior
        Iterator<Rectangle> enemyIterator = enemies.iterator();
        while (enemyIterator.hasNext()) {
            Rectangle enemy = enemyIterator.next();
            // Move enemy toward player
            if (enemy.x < playerX) enemy.x += 1;
            if (enemy.x > playerX) enemy.x -= 1;
            if (enemy.y < playerY) enemy.y += 1;
            if (enemy.y > playerY) enemy.y -= 1;

            // Check collision with player
            if (enemy.intersects(new Rectangle(playerX, playerY, 40, 40))) {
                playerHealth -= 1;
                if (playerHealth <= 0) gameRunning = false;
            }
        }

        // Check collisions: Bullets vs enemies
        bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Rectangle bullet = bulletIterator.next();
            enemyIterator = enemies.iterator();
            while (enemyIterator.hasNext()) {
                Rectangle enemy = enemyIterator.next();
                if (bullet.intersects(enemy)) {
                    bulletIterator.remove();
                    enemyIterator.remove();
                    score += 10;
                    break;
                }
            }
        }

        // Check player-item collision
        Iterator<Rectangle> itemIterator = items.iterator();
        while (itemIterator.hasNext()) {
            Rectangle item = itemIterator.next();
            if (item.intersects(new Rectangle(playerX, playerY, 40, 40))) {
                playerHealth = Math.min(playerHealth + 20, 100); // Restore health
                itemIterator.remove();
            }
        }

        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Move player
        if (key == KeyEvent.VK_W && playerY > 0) playerY -= 10;
        if (key == KeyEvent.VK_S && playerY < getHeight() - 40) playerY += 10;
        if (key == KeyEvent.VK_A && playerX > 0) playerX -= 10;
        if (key == KeyEvent.VK_D && playerX < getWidth() - 40) playerX += 10;

        // Shoot bullet
        if (key == KeyEvent.VK_SPACE) {
            bullets.add(new Rectangle(playerX + 15, playerY, 10, 20));
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("PUBG Lite");
        PubgGame game = new PubgGame();
        frame.add(game);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

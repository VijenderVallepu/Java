import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.Iterator;
import javax.swing.*;

public class ShootingBirdsGame extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private int gunX = 300; // Initial position of the gun
    private final int gunY = 550;
    private ArrayList<Rectangle> birds = new ArrayList<>();
    private ArrayList<Rectangle> bullets = new ArrayList<>();
    private int score = 0;

    public ShootingBirdsGame() {
        // Set up game panel
        this.setFocusable(true);
        this.addKeyListener(this);
        timer = new Timer(20, this); // Timer for game updates
        timer.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Set background
        g.setColor(Color.CYAN);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Draw gun
        g.setColor(Color.BLACK);
        g.fillRect(gunX, gunY, 50, 20);

        // Draw bullets
        g.setColor(Color.RED);
        for (Rectangle bullet : bullets) {
            g.fillRect(bullet.x, bullet.y, bullet.width, bullet.height);
        }

        // Draw birds
        g.setColor(Color.YELLOW);
        for (Rectangle bird : birds) {
            g.fillOval(bird.x, bird.y, bird.width, bird.height);
        }

        // Draw score
        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move bullets
        Iterator<Rectangle> bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Rectangle bullet = bulletIterator.next();
            bullet.y -= 10; // Move bullet up
            if (bullet.y < 0) {
                bulletIterator.remove(); // Remove off-screen bullets
            }
        }

        // Move birds
        Iterator<Rectangle> birdIterator = birds.iterator();
        while (birdIterator.hasNext()) {
            Rectangle bird = birdIterator.next();
            bird.y += 2; // Move bird down
            if (bird.y > getHeight()) {
                birdIterator.remove(); // Remove birds that go off-screen
            }
        }

        // Check for collisions
        bulletIterator = bullets.iterator();
        while (bulletIterator.hasNext()) {
            Rectangle bullet = bulletIterator.next();
            birdIterator = birds.iterator();
            while (birdIterator.hasNext()) {
                Rectangle bird = birdIterator.next();
                if (bullet.intersects(bird)) {
                    bulletIterator.remove();
                    birdIterator.remove();
                    score++;
                    break;
                }
            }
        }

        // Spawn new birds
        if (Math.random() < 0.02) { // Random chance to spawn a bird
            int birdX = (int) (Math.random() * (getWidth() - 40));
            birds.add(new Rectangle(birdX, 0, 40, 40));
        }

        // Repaint the panel
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // Move gun left
        if (key == KeyEvent.VK_LEFT && gunX > 0) {
            gunX -= 10;
        }

        // Move gun right
        if (key == KeyEvent.VK_RIGHT && gunX < getWidth() - 50) {
            gunX += 10;
        }

        // Shoot bullet
        if (key == KeyEvent.VK_SPACE) {
            bullets.add(new Rectangle(gunX + 20, gunY - 10, 10, 20));
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Shooting Birds Game");
        ShootingBirdsGame game = new ShootingBirdsGame();
        frame.add(game);
        frame.setSize(800, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

    }

}
         

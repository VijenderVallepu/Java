import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class SnakeGame extends JFrame {
    private final int SCREEN_SIZE = 600; // Change this value if needed to fit your screen.

    public SnakeGame() {
        setTitle("Snake Game");
        setSize(SCREEN_SIZE, SCREEN_SIZE);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new GamePanel(SCREEN_SIZE));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new SnakeGame();
    }
}

class GamePanel extends JPanel implements ActionListener, KeyListener {
    private final int TILE_SIZE = 20;
    private final int BOARD_SIZE;
    private final int GAME_UNITS;
    private final int DELAY = 100;

    private int[] x;
    private int[] y;
    private int bodyParts = 3; 
    private int foodX, foodY;
    private int score = 0;
    private char direction = 'R';
    private boolean running = false;

    private Timer timer;
    private Random random;

    public GamePanel(int boardSize) {
        this.BOARD_SIZE = boardSize;
        this.GAME_UNITS = (BOARD_SIZE / TILE_SIZE) * (BOARD_SIZE / TILE_SIZE);
        this.x = new int[GAME_UNITS];
        this.y = new int[GAME_UNITS];

        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);
        random = new Random();
        startGame();
    }

    private void startGame() {
        running = true;
        score = 0;
        bodyParts = 3;
        direction = 'R';

        for (int i = 0; i < bodyParts; i++) {
            x[i] = 0;
            y[i] = 0;
        }

        spawnFood();
        timer = new Timer(DELAY, this);
        timer.start();
    }

    private void spawnFood() {
        foodX = random.nextInt(BOARD_SIZE / TILE_SIZE) * TILE_SIZE;
        foodY = random.nextInt(BOARD_SIZE / TILE_SIZE) * TILE_SIZE;
    }

    private void move() {
        for (int i = bodyParts; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case 'U' -> y[0] -= TILE_SIZE;
            case 'D' -> y[0] += TILE_SIZE;
            case 'L' -> x[0] -= TILE_SIZE;
            case 'R' -> x[0] += TILE_SIZE;
        }
    }

    private void checkFoodCollision() {
        if (x[0] == foodX && y[0] == foodY) {
            bodyParts++;
            score++;
            spawnFood();
        }
    }

    private void checkCollisions() {
        for (int i = bodyParts; i > 0; i--) {
            if (x[0] == x[i] && y[0] == y[i]) {
                running = false;
            }
        }

        if (x[0] < 0 || x[0] >= BOARD_SIZE || y[0] < 0 || y[0] >= BOARD_SIZE) {
            running = false;
        }

        if (!running) {
            timer.stop();
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (running) {
            g.setColor(Color.RED);
            g.fillOval(foodX, foodY, TILE_SIZE, TILE_SIZE);

            for (int i = 0; i < bodyParts; i++) {
                g.setColor(i == 0 ? Color.GREEN : Color.LIGHT_GRAY);
                g.fillRect(x[i], y[i], TILE_SIZE, TILE_SIZE);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 14));
            g.drawString("Score: " + score, 10, 20);
        } else {
            showGameOver(g);
        }
    }

    private void showGameOver(Graphics g) {
        g.setColor(Color.RED);
        g.setFont(new Font("Arial", Font.BOLD, 40));
        String gameOverText = "Game Over, Mr Vijju!";
        FontMetrics metrics = g.getFontMetrics(g.getFont());
        int x = (BOARD_SIZE - metrics.stringWidth(gameOverText)) / 2;
        g.drawString(gameOverText, x, BOARD_SIZE / 2);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.PLAIN, 20));
        g.drawString("Score: " + score, BOARD_SIZE / 2 - 40, BOARD_SIZE / 2 + 50);
        g.drawString("Press 'R' to Retry", BOARD_SIZE / 2 - 70, BOARD_SIZE / 2 + 80);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            move();
            checkFoodCollision();
            checkCollisions();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP -> {
                if (direction != 'D') direction = 'U';
            }
            case KeyEvent.VK_DOWN -> {
                if (direction != 'U') direction = 'D';
            }
            case KeyEvent.VK_LEFT -> {
                if (direction != 'R') direction = 'L';
            }
            case KeyEvent.VK_RIGHT -> {
                if (direction != 'L') direction = 'R';
            }
            case KeyEvent.VK_R -> {
                if (!running) {
                    startGame();
                    repaint();
                }
            }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}

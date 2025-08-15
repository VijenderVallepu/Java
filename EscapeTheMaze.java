import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import javax.swing.*;

public class EscapeTheMaze extends JFrame {
    public EscapeTheMaze() {
        setTitle("Escape the Maze");
        setSize(600, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);
        add(new MazePanel());
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new EscapeTheMaze();
    }
}

class MazePanel extends JPanel implements ActionListener, KeyListener {
    private final int TILE_SIZE = 20;
    private final int GRID_SIZE = 30; // 30x30 grid
    private final int BOARD_SIZE = GRID_SIZE * TILE_SIZE;

    private int[][] maze = new int[GRID_SIZE][GRID_SIZE];
    private int playerX = 0, playerY = 0; // Player starts at top-left
    private int exitX, exitY; // Exit position
    private Timer timer;
    private boolean running = true;

    public MazePanel() {
        setBackground(Color.BLACK);
        setFocusable(true);
        addKeyListener(this);

        generateMaze();
        timer = new Timer(100, this);
        timer.start();
    }

    private void generateMaze() {
        Random rand = new Random();
        // Fill maze with walls (1) and paths (0)
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                maze[i][j] = rand.nextInt(4) == 0 ? 1 : 0; // Random walls
            }
        }
        // Ensure player start and exit are paths
        maze[0][0] = 0; // Start
        exitX = GRID_SIZE - 1;
        exitY = GRID_SIZE - 1;
        maze[exitX][exitY] = 0; // Exit
    }

    private void movePlayer(int dx, int dy) {
        int newX = playerX + dx;
        int newY = playerY + dy;

        // Check boundaries and walls
        if (newX >= 0 && newX < GRID_SIZE && newY >= 0 && newY < GRID_SIZE && maze[newX][newY] == 0) {
            playerX = newX;
            playerY = newY;

            // Check if the player reached the exit
            if (playerX == exitX && playerY == exitY) {
                running = false;
                timer.stop();
                JOptionPane.showMessageDialog(this, "You Escaped the Maze! 🎉");
            }
        }
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        drawMaze(g);
    }

    private void drawMaze(Graphics g) {
        // Draw maze
        for (int i = 0; i < GRID_SIZE; i++) {
            for (int j = 0; j < GRID_SIZE; j++) {
                if (maze[i][j] == 1) {
                    g.setColor(Color.WHITE); // Wall
                } else {
                    g.setColor(Color.BLUE); // Path
                }
                g.fillRect(j * TILE_SIZE, i * TILE_SIZE, TILE_SIZE, TILE_SIZE);
            }
        }

        // Draw exit
        g.setColor(Color.GREEN);
        g.fillRect(exitY * TILE_SIZE, exitX * TILE_SIZE, TILE_SIZE, TILE_SIZE);

        // Draw player
        g.setColor(Color.BLUE);
        g.fillOval(playerY * TILE_SIZE, playerX * TILE_SIZE, TILE_SIZE, TILE_SIZE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (running) {
            repaint();
        }
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (running) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_UP -> movePlayer(-1, 0);
                case KeyEvent.VK_DOWN -> movePlayer(1, 0);
                case KeyEvent.VK_LEFT -> movePlayer(0, -1);
                case KeyEvent.VK_RIGHT -> movePlayer(0, 1);
            }
            repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CatchTheBallGame extends JPanel implements ActionListener, KeyListener {
    private int paddleX = 250; // Paddle position
    private int ballX = 250, ballY = 0; // Ball position
    private int score = 0; // Player's score
    private Timer timer;

    public CatchTheBallGame() {
        this.setPreferredSize(new Dimension(600, 400));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);

        // Timer to update the game state
        timer = new Timer(20, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the paddle
        g.setColor(Color.BLUE);
        g.fillRect(paddleX, 350, 100, 10);

        // Draw the ball
        g.setColor(Color.RED);
        g.fillOval(ballX, ballY, 20, 20);

        // Draw the score
        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // Move the ball down
        ballY += 5;

        // Check if the ball hits the paddle
        if (ballY >= 350 && ballX + 20 >= paddleX && ballX <= paddleX + 100) {
            score++;
            resetBall();
        }

        // Reset ball if it goes out of bounds
        if (ballY > 400) {
            resetBall();
        }

        // Repaint the game
        repaint();
    }

    private void resetBall() {
        ballY = 0;
        ballX = (int) (Math.random() * 580); // Random position for the ball
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Move the paddle with left and right arrow keys
        if (e.getKeyCode() == KeyEvent.VK_LEFT && paddleX > 0) {
            paddleX -= 20;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && paddleX < 500) {
            paddleX += 20;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}

    @Override
    public void keyTyped(KeyEvent e) {}

    // Main method to run the game
    public static void main(String[] args) {
        JFrame frame = new JFrame("Catch the Ball");
        CatchTheBallGame game = new CatchTheBallGame();

        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}

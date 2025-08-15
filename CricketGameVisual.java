import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class CricketGameVisual extends JFrame implements ActionListener {
    private JLabel scoreLabel, statusLabel;
    private JButton[] shotButtons;
    private int score = 0;
    private boolean isPlaying = true;

    public CricketGameVisual() {
        // Setup the game window
        setTitle("Cricket Game");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Score Panel
        JPanel scorePanel = new JPanel();
        scorePanel.setLayout(new FlowLayout());
        scoreLabel = new JLabel("Score: 0");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        scorePanel.add(scoreLabel);

        // Status Panel
        statusLabel = new JLabel("Press a button to play a shot!");
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);

        // Button Panel
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 3, 10, 10));
        shotButtons = new JButton[6];
        for (int i = 0; i < 6; i++) {
            shotButtons[i] = new JButton(String.valueOf(i + 1));
            shotButtons[i].setFont(new Font("Arial", Font.BOLD, 20));
            shotButtons[i].addActionListener(this);
            buttonPanel.add(shotButtons[i]);
        }

        // Add components to the frame
        add(scorePanel, BorderLayout.NORTH);
        add(statusLabel, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!isPlaying) {
            return;
        }

        // Determine the player's shot
        JButton clickedButton = (JButton) e.getSource();
        int playerShot = Integer.parseInt(clickedButton.getText());

        // Random outcome for the ball
        Random random = new Random();
        int ballOutcome = random.nextInt(7); // Random number between 0 and 6

        if (ballOutcome == 0) {
            // Player is out
            isPlaying = false;
            statusLabel.setText("You're OUT! Final Score: " + score);
            disableButtons();
        } else {
            // Update the score
            score += ballOutcome;
            scoreLabel.setText("Score: " + score);
            statusLabel.setText("You scored " + ballOutcome + " runs!");
        }
    }

    private void disableButtons() {
        for (JButton button : shotButtons) {
            button.setEnabled(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(CricketGameVisual::new);
    }
}

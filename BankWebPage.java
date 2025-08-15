import javax.swing.*;
import java.awt.*;

public class BankWebPage {

    public static void main(String[] args) {
        // Create and set up the main frame
        JFrame frame = createMainFrame();

        // Add components to the frame
        frame.add(createHeader(), BorderLayout.NORTH);  // Add header
        frame.add(createCenterPanel(), BorderLayout.CENTER);  // Add center panel
        frame.add(createFooter(), BorderLayout.SOUTH);  // Add footer

        // Make the frame visible
        frame.setVisible(true);
    }

    // Method to create the main frame
    private static JFrame createMainFrame() {
        JFrame frame = new JFrame("Bank Webpage");
        frame.setSize(600, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());
        return frame;
    }

    // Method to create the header section
    private static JPanel createHeader() {
        JPanel headerPanel = new JPanel();
        JLabel headerLabel = new JLabel("Welcome to My Bank", JLabel.CENTER);
        headerLabel.setFont(new Font("Arial", Font.BOLD, 24));
        headerLabel.setForeground(Color.BLUE);
        headerPanel.setBackground(new Color(230, 240, 255)); // Light blue background
        headerPanel.add(headerLabel);
        return headerPanel;
    }

    // Method to create the center panel (login form)
    private static JPanel createCenterPanel() {
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Username Label and Field
        gbc.gridx = 0; gbc.gridy = 0;
        centerPanel.add(new JLabel("Username:"), gbc);
        gbc.gridx = 1; gbc.gridy = 0;
        JTextField usernameField = new JTextField(15);
        centerPanel.add(usernameField, gbc);

        // Password Label and Field
        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(new JLabel("Password:"), gbc);
        gbc.gridx = 1; gbc.gridy = 1;
        JPasswordField passwordField = new JPasswordField(15);
        centerPanel.add(passwordField, gbc);

        // Login Button
        gbc.gridx = 0; gbc.gridy = 2;
        JButton loginButton = new JButton("Login");
        centerPanel.add(loginButton, gbc);

        // Register Button
        gbc.gridx = 1; gbc.gridy = 2;
        JButton registerButton = new JButton("Register");
        centerPanel.add(registerButton, gbc);

        return centerPanel;
    }

    // Method to create the footer section
    private static JPanel createFooter() {
        JPanel footerPanel = new JPanel();
        JLabel footerLabel = new JLabel("© 2024 My Bank. All rights reserved.", JLabel.CENTER);
        footerLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        footerPanel.setBackground(new Color(230, 230, 230)); // Light gray background
        footerPanel.add(footerLabel);
        return footerPanel;
    }
}

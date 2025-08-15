import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SwingCalculator extends JFrame implements ActionListener {
    private JTextField inputField;
    private JButton[] numberButtons = new JButton[10];
    private JButton addButton, subButton, mulButton, divButton, equButton, clrButton;
    private char operator;
    private double num1, num2, result;

    public SwingCalculator() {
        setTitle("Basic Calculator");
        setSize(400, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        inputField = new JTextField();
        inputField.setBounds(50, 25, 300, 50);
        inputField.setEditable(false);
        inputField.setFont(new Font("Arial", Font.BOLD, 20));
        add(inputField);

        // Initialize buttons
        for (int i = 0; i < 10; i++) {
            numberButtons[i] = new JButton(String.valueOf(i));
            numberButtons[i].addActionListener(this);
        }
        
        addButton = new JButton("+");
        subButton = new JButton("-");
        mulButton = new JButton("*");
        divButton = new JButton("/");
        equButton = new JButton("=");
        clrButton = new JButton("C");

        addButton.addActionListener(this);
        subButton.addActionListener(this);
        mulButton.addActionListener(this);
        divButton.addActionListener(this);
        equButton.addActionListener(this);
        clrButton.addActionListener(this);

        // Add buttons to the frame
        int x = 50, y = 100;
        for (int i = 1; i < 10; i++) {
            numberButtons[i].setBounds(x, y, 60, 60);
            add(numberButtons[i]);
            x += 70;
            if (i % 3 == 0) {
                x = 50;
                y += 70;
            }
        }
        numberButtons[0].setBounds(50, y + 70, 60, 60);
        add(numberButtons[0]);

        addButton.setBounds(240, 100, 60, 60);
        subButton.setBounds(240, 170, 60, 60);
        mulButton.setBounds(240, 240, 60, 60);
        divButton.setBounds(240, 310, 60, 60);
        equButton.setBounds(120, y + 70, 60, 60);
        clrButton.setBounds(190, y + 70, 60, 60);

        add(addButton);
        add(subButton);
        add(mulButton);
        add(divButton);
        add(equButton);
        add(clrButton);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        for (int i = 0; i < 10; i++) {
            if (e.getSource() == numberButtons[i]) {
                inputField.setText(inputField.getText() + i);
            }
        }

        if (e.getSource() == addButton) {
            num1 = Double.parseDouble(inputField.getText());
            operator = '+';
            inputField.setText("");
        } else if (e.getSource() == subButton) {
            num1 = Double.parseDouble(inputField.getText());
            operator = '-';
            inputField.setText("");
        } else if (e.getSource() == mulButton) {
            num1 = Double.parseDouble(inputField.getText());
            operator = '*';
            inputField.setText("");
        } else if (e.getSource() == divButton) {
            num1 = Double.parseDouble(inputField.getText());
            operator = '/';
            inputField.setText("");
        } else if (e.getSource() == equButton) {
            num2 = Double.parseDouble(inputField.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num2 != 0 ? num1 / num2 : 0; break;
            }
            inputField.setText(String.valueOf(result));
        } else if (e.getSource() == clrButton) {
            inputField.setText("");
        }
    }

    public static void main(String[] args) {
        new SwingCalculator();
    }
}

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculatorApp extends JFrame implements ActionListener {
    JTextField textField;
    double num1, num2, result;
    char operator;

    public CalculatorApp() {
        setTitle("Calculator App");
        setSize(350, 450);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        textField = new JTextField();
        textField.setBounds(30, 40, 270, 40);
        add(textField);

        String[] buttons = {
                "7", "8", "9", "/", 
                "4", "5", "6", "*", 
                "1", "2", "3", "-", 
                "0", "C", "=", "+"
        };

        int x = 30, y = 100;
        for (int i = 0; i < buttons.length; i++) {
            JButton b = new JButton(buttons[i]);
            b.setBounds(x, y, 60, 40);
            b.addActionListener(this);
            add(b);
            x += 70;
            if ((i + 1) % 4 == 0) { x = 30; y += 50; }
        }

        getContentPane().setBackground(Color.DARK_GRAY);
        textField.setBackground(Color.BLACK);
        textField.setForeground(Color.GREEN);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s = e.getActionCommand();
        if ((s.charAt(0) >= '0' && s.charAt(0) <= '9')) {
            textField.setText(textField.getText() + s);
        } else if (s.charAt(0) == 'C') {
            textField.setText("");
        } else if (s.charAt(0) == '=') {
            num2 = Double.parseDouble(textField.getText());
            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/': result = num1 / num2; break;
            }
            textField.setText("" + result);
        } else {
            num1 = Double.parseDouble(textField.getText());
            operator = s.charAt(0);
            textField.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculatorApp();
    }
}

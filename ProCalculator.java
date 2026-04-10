import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ProCalculator extends JFrame implements ActionListener {

    JTextField display;

    double num1 = 0;
    String operator = "";
    String expression = "";

    public ProCalculator() {
        setTitle("Pro Calculator");
        setSize(350, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(new Color(15, 15, 15));

        
        display = new JTextField();
        display.setFont(new Font("Consolas", Font.BOLD, 28));
        display.setBackground(Color.BLACK);
        display.setForeground(Color.RED);
        display.setCaretColor(Color.RED);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setBorder(BorderFactory.createEmptyBorder(20, 15, 20, 15));
        display.setEditable(false);

        add(display, BorderLayout.NORTH);

        
        JPanel panel = new JPanel(new GridLayout(6, 4, 10, 10));
        panel.setBackground(new Color(15, 15, 15));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] buttons = {
                "C", "⌫", "%", "/",
                "7", "8", "9", "*",
                "4", "5", "6", "-",
                "1", "2", "3", "+",
                "±", "0", ".", "=",
                "√", "x²"
        };

        for (String text : buttons) {
            panel.add(createButton(text));
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setFocusPainted(false);

        if ("+-*/=".contains(text)) {
            btn.setBackground(new Color(200, 0, 0));
        } else if (text.equals("C") || text.equals("⌫")) {
            btn.setBackground(new Color(120, 0, 0));
        } else {
            btn.setBackground(new Color(40, 40, 40));
        }

        btn.setForeground(Color.WHITE);
        btn.setBorder(BorderFactory.createLineBorder(new Color(70, 70, 70)));
        btn.setPreferredSize(new Dimension(70, 60));

        btn.addActionListener(this);
        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            
            if (cmd.matches("[0-9.]")) {
                display.setText(display.getText() + cmd);
            }

            
            else if (cmd.equals("C")) {
                display.setText("");
                expression = "";
                num1 = 0;
                operator = "";
            }

            
            else if (cmd.equals("⌫")) {
                String text = display.getText();
                if (text.length() > 0)
                    display.setText(text.substring(0, text.length() - 1));
            }

          
            else if (cmd.equals("±")) {
                String text = display.getText().replace(expression, "");
                double val = Double.parseDouble(text);
                display.setText(expression + (-val));
            }

            
            else if (cmd.equals("√")) {
                String text = display.getText().replace(expression, "");
                double val = Double.parseDouble(text);
                display.setText(expression + Math.sqrt(val));
            }


            else if (cmd.equals("x²")) {
                String text = display.getText().replace(expression, "");
                double val = Double.parseDouble(text);
                display.setText(expression + (val * val));
            }

            
            else if (cmd.equals("%")) {
                String text = display.getText().replace(expression, "");
                double val = Double.parseDouble(text);
                display.setText(expression + (val / 100));
            }

            
            else if (cmd.matches("[+\\-*/]")) {
                num1 = Double.parseDouble(display.getText());
                operator = cmd;

                expression = display.getText() + " " + operator + " ";
                display.setText(expression); // ✅ keeps first number visible
            }

            
            else if (cmd.equals("=")) {
                String current = display.getText().replace(expression, "");
                double num2 = Double.parseDouble(current);

                double result = 0;

                switch (operator) {
                    case "+": result = num1 + num2; break;
                    case "-": result = num1 - num2; break;
                    case "*": result = num1 * num2; break;
                    case "/": result = num1 / num2; break;
                }

                display.setText(expression + num2 + " = " + result);
            }

        } catch (Exception ex) {
            display.setText("Error");
        }
    }

    public static void main(String[] args) {
        new ProCalculator();
    }
}
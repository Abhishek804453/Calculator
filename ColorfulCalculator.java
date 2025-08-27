import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ColorfulCalculator extends JFrame {

    double num1 = 0, num2 = 0;
    String operator = null;
    JTextField display;

    public ColorfulCalculator() {
        setTitle("🌈 Rainbow Calculator");
        setSize(400, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Gradient panel
        JPanel mainPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                Color color1 = new Color(255, 140, 0);
                Color color2 = new Color(75, 0, 130);
                GradientPaint gp = new GradientPaint(0, 0, color1, 0, getHeight(), color2);
                g2d.setPaint(gp);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        mainPanel.setLayout(new BorderLayout(10, 10));
        add(mainPanel);

        // Display field
        display = new JTextField();
        display.setFont(new Font("Consolas", Font.BOLD, 36));
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setEditable(false);
        display.setBackground(new Color(30, 30, 30));
        display.setForeground(Color.WHITE);
        display.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(display, BorderLayout.NORTH);

        // Buttons panel
        JPanel btnPanel = new JPanel(new GridLayout(5, 4, 10, 10));
        btnPanel.setOpaque(false);
        mainPanel.add(btnPanel, BorderLayout.CENTER);

        String[] buttons = {
                "7", "8", "9", "/",
                "4", "5", "6", "*",
                "1", "2", "3", "-",
                "0", ".", "=", "+",
                "Clear", "Back", "", ""
        };

        Color[] rainbow = {
                Color.RED, Color.ORANGE, Color.YELLOW, Color.GREEN,
                Color.CYAN, Color.BLUE, new Color(138, 43, 226), Color.PINK
        };

        for (int i = 0; i < buttons.length; i++) {
            String text = buttons[i];
            if (text.equals("")) {
                btnPanel.add(new JLabel());
                continue;
            }
            JButton btn = new JButton(text);
            btn.setFont(new Font("Arial", Font.BOLD, 22));
            btn.setForeground(Color.WHITE);
            btn.setBackground(rainbow[i % rainbow.length]);
            btn.setFocusPainted(false);
            btnPanel.add(btn);

            // Hover effect
            btn.addMouseListener(new java.awt.event.MouseAdapter() {
                public void mouseEntered(java.awt.event.MouseEvent evt) {
                    btn.setBackground(btn.getBackground().brighter());
                }

                public void mouseExited(java.awt.event.MouseEvent evt) {
                    btn.setBackground(btn.getBackground().darker());
                }
            });

            btn.addActionListener(e -> buttonClicked(e.getActionCommand()));
        }

        setVisible(true);
    }

    private void buttonClicked(String cmd) {
        switch (cmd) {
            case "Clear":
                display.setText("");
                operator = null;
                break;
            case "Back":
                String str = display.getText();
                if (str.length() > 0)
                    display.setText(str.substring(0, str.length() - 1));
                break;
            case "+":
            case "-":
            case "*":
            case "/":
                num1 = Double.parseDouble(display.getText());
                operator = cmd;
                display.setText("");
                break;
            case "=":
                num2 = Double.parseDouble(display.getText());
                double ans = 0;
                if (operator != null) {
                    switch (operator) {
                        case "+":
                            ans = num1 + num2;
                            break;
                        case "-":
                            ans = num1 - num2;
                            break;
                        case "*":
                            ans = num1 * num2;
                            break;
                        case "/":
                            ans = num1 / num2;
                            break;
                    }
                    display.setText("" + ans);
                    operator = null;
                }
                break;
            default:
                display.setText(display.getText() + cmd);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ColorfulCalculator());
    }
}

import java.awt.*;
import java.util.Arrays;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class Calculator {

    int boardWidth = 460;
    int boardHeight = 720;

    Color customSilver = new Color(192, 192, 192);
    Color customGreen = new Color(76, 217, 100);
    Color customWhite = new Color(255, 255, 255);
    Color customLightGray = new Color(212, 212, 210);
    Color customDarkGray = new Color(80, 80, 80);
    Color customBlack = new Color(28, 28, 28);
    Color customOrange = new Color(255, 149, 0);

    String[] buttonValues = {
            "C", "+/-", "%", "÷",
            "7", "8", "9", "×",
            "4", "5", "6", "-",
            "1", "2", "3", "+",
            "0", ",", "√", "="
    };

    String[] rightSymbols = {"÷", "×", "-", "+", "="};
    String[] topSymbols = {"C", "+/-", "%"};

    JFrame frame = new JFrame("Calculator");
    JLabel displayLabel = new JLabel();
    JPanel displayPanel = new JPanel();
    JPanel buttonsPanel = new JPanel();

    String A = "0";
    String operator = null;

    public Calculator() {
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        displayLabel.setBackground(customBlack);
        displayLabel.setForeground(Color.WHITE);
        displayLabel.setFont(new Font("Arial", Font.PLAIN, 80));
        displayLabel.setHorizontalAlignment(JLabel.RIGHT);
        displayLabel.setText("0");
        displayLabel.setOpaque(true);

        displayPanel.setLayout(new BorderLayout());
        displayPanel.add(displayLabel);
        frame.add(displayPanel, BorderLayout.NORTH);

        buttonsPanel.setLayout(new GridLayout(5, 4));
        buttonsPanel.setBackground(customBlack);
        frame.add(buttonsPanel, BorderLayout.CENTER);

        for (String value : buttonValues) {
            JButton button = createButton(value);
            buttonsPanel.add(button);
        }

        frame.setVisible(true);
    }

    private JButton createButton(String value) {
        JButton button = new JButton(value);
        button.setFont(new Font("Arial", Font.PLAIN, 30));
        button.setFocusable(false);
        button.setBorder(new LineBorder(customBlack));

        if (Arrays.asList(topSymbols).contains(value)) {
            button.setBackground(customSilver);
            button.setForeground(customBlack);
        } else if (value.equals("=")) {
            button.setBackground(customGreen);
            button.setForeground(Color.WHITE);
        } 
        else if (Arrays.asList("÷", "×", "-", "+").contains(value)) {
        button.setBackground(customLightGray);    
        button.setForeground(customBlack);
        }
        
        else {
            button.setBackground(customDarkGray);
            button.setForeground(Color.WHITE);
        }

        button.addActionListener(e -> handleButton(value));
        return button;
    }

    private void handleButton(String value) {

        if (value.equals("C")) {
            clearAll();
            displayLabel.setText("0");
            return;
        }

        if (value.equals("+/-")) {
            double num = Double.parseDouble(displayLabel.getText());
            displayLabel.setText(removeZeroDecimal(num * -1));
            return;
        }

        if (value.equals("%")) {
            double num = Double.parseDouble(displayLabel.getText());
            displayLabel.setText(removeZeroDecimal(num / 100));
            return;
        }

        if (value.equals("√")) {
            double num = Double.parseDouble(displayLabel.getText());
            if (num < 0) {
                displayLabel.setText("Erro");
            } else {
                displayLabel.setText(removeZeroDecimal(Math.sqrt(num)));
            }
            clearAll();
            return;
        }

        if (Arrays.asList("÷", "×", "-", "+").contains(value)) {
            A = displayLabel.getText();
            operator = value;
            displayLabel.setText("0");
            return;
        }

        if (value.equals("=")) {
            if (operator == null) return;

            double numA = Double.parseDouble(A);
            double numB = Double.parseDouble(displayLabel.getText());
            double result = 0;

            switch (operator) {
                case "+" -> result = numA + numB;
                case "-" -> result = numA - numB;
                case "×" -> result = numA * numB;
                case "÷" -> {
                    if (numB == 0) {
                        displayLabel.setText("Erro");
                        clearAll();
                        return;
                    }
                    result = numA / numB;
                }
            }

            displayLabel.setText(removeZeroDecimal(result));
            clearAll();
            return;
        }

        if (value.equals(".")) {
            if (!displayLabel.getText().contains(".")) {
                displayLabel.setText(displayLabel.getText() + ".");
            }
            return;
        }

        if (displayLabel.getText().equals("0")) {
            displayLabel.setText(value);
        } else {
            displayLabel.setText(displayLabel.getText() + value);
        }
    }

    private void clearAll() {
        A = "0";
        operator = null;
    }

    private String removeZeroDecimal(double num) {
        if (num % 1 == 0) {
            return String.valueOf((int) num);
        }
        return String.valueOf(num);
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
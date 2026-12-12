
package com.akhil;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calculator extends JFrame implements ActionListener {

    private JTextField display;
    private double num1 = 0;
    private String operator = "";
    private boolean newNumber = true;

    public Calculator() {
        setTitle("My Calculator");
        setSize(300, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        display = new JTextField("0");
        display.setEditable(false);
        display.setHorizontalAlignment(JTextField.RIGHT);
        display.setFont(new Font("Arial", Font.BOLD, 25));
        add(display, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(4, 4, 5, 5));

        String[] buttons = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "C", "0", "=", "+"
        };

        for (String value : buttons) {
            JButton button = new JButton(value);
            button.setFont(new Font("Arial", Font.BOLD, 20));
            button.addActionListener(this);
            panel.add(button);
        }

        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    // Calculation methods
    public static int add(int a, int b) {
        return a + b;
    }

    public static int subtract(int a, int b) {
        return a - b;
    }

    public static int multiply(int a, int b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            throw new IllegalArgumentException("Cannot divide by zero");
        }
        return a / b;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String value = e.getActionCommand();

        if (value.matches("[0-9]")) {
            if (newNumber || display.getText().equals("0")) {
                display.setText(value);
            } else {
                display.setText(display.getText() + value);
            }
            newNumber = false;

        } else if (value.equals("C")) {
            display.setText("0");
            num1 = 0;
            operator = "";
            newNumber = true;

        } else if (value.equals("=")) {
            if (operator.isEmpty()) return;

            double num2 = Double.parseDouble(display.getText());
            double result;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 == 0) {
                        display.setText("Cannot divide by zero");
                        operator = "";
                        newNumber = true;
                        return;
                    }
                    result = divide(num1, num2);
                    break;
                default:
                    return;
            }

            display.setText(String.valueOf(result));
            operator = "";
            newNumber = true;

        } else {
            num1 = Double.parseDouble(display.getText());
            operator = value;
            newNumber = true;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Calculator::new);
    }
}

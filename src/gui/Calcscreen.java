package gui;
import gui.Operations;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Calcscreen extends JFrame {
    private JTextField displayField;

    private String firstNumber = "";
    private String secondNumber = "";
    private String currentOperation = "";
    private boolean startNewNumber = true;
    private int currentBase = 2;

    private final Addition addOp = new Addition();
    private final Subtraction subOp = new Subtraction();
    private final Multiplication mulOp = new Multiplication();
    private Division divOp = new Division();

    private final JButton[] numberButtons = new JButton[16];

    public Calcscreen() {
        setTitle("Jade's Calculator");
        setSize(450, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        setResizable(false);

        initComponents();
        updateButtonStates();

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void initComponents() {
        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        displayField = new JTextField("0");
        displayField.setHorizontalAlignment(JTextField.RIGHT);
        displayField.setEditable(false);
        displayField.setFont(new Font("Arial", Font.BOLD, 24));
        displayField.setBackground(new Color(164, 167, 164));
        displayField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.DARK_GRAY, 2),
                BorderFactory.createEmptyBorder(14, 10, 14, 10)
        ));
        topPanel.add(displayField, BorderLayout.NORTH);

        JPanel basePanel = new JPanel(new GridLayout(2, 2, 5, 5));
        basePanel.setBorder(BorderFactory.createTitledBorder("Number System"));

        JRadioButton binaryRadio = new JRadioButton("BIN (2)", true);
        JRadioButton octalRadio = new JRadioButton("OCT (8)");
        JRadioButton decimalRadio = new JRadioButton("DEC (10)");
        JRadioButton hexRadio = new JRadioButton("HEX (16)");

        ButtonGroup baseGroup = new ButtonGroup();
        baseGroup.add(binaryRadio);
        baseGroup.add(octalRadio);
        baseGroup.add(decimalRadio);
        baseGroup.add(hexRadio);

        binaryRadio.addActionListener(e -> { currentBase = 2; updateButtonStates(); clearDisplay(); });
        octalRadio.addActionListener(e -> { currentBase = 8; updateButtonStates(); clearDisplay(); });
        decimalRadio.addActionListener(e -> { currentBase = 10; updateButtonStates(); clearDisplay(); });
        hexRadio.addActionListener(e -> { currentBase = 16; updateButtonStates(); clearDisplay(); });
        basePanel.add(binaryRadio);
        basePanel.add(octalRadio);
        basePanel.add(decimalRadio);
        basePanel.add(hexRadio);
        topPanel.add(basePanel, BorderLayout.SOUTH);

        JPanel buttonPanel = new JPanel(new BorderLayout(5, 5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 10, 15));

        JPanel numberPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(3, 3, 3, 3);
        gbc.weightx = 1.0;
        gbc.weighty = 1.0;

        gbc.gridy = 0;
        numberButtons[10] = createNumberButton("A", 10);
        numberButtons[11] = createNumberButton("B", 11);
        numberButtons[12] = createNumberButton("C", 12);
        numberButtons[13] = createNumberButton("D", 13);

        gbc.gridx = 0;
        numberPanel.add(numberButtons[10], gbc);
        gbc.gridx = 1;
        numberPanel.add(numberButtons[11], gbc);
        gbc.gridx = 2;
        numberPanel.add(numberButtons[12], gbc);
        gbc.gridx = 3;
        numberPanel.add(numberButtons[13], gbc);


        gbc.gridy = 1;
        numberButtons[14] = createNumberButton("E", 14);
        numberButtons[15] = createNumberButton("F", 15);

        gbc.gridx = 0;
        numberPanel.add(numberButtons[14], gbc);
        gbc.gridx = 1;
        numberPanel.add(numberButtons[15], gbc);
        gbc.gridx = 2;
        numberPanel.add(createFunctionButton("CE", e -> clearDisplay()), gbc);
        gbc.gridx = 3;
        numberPanel.add(createFunctionButton("C", e -> clearAll()), gbc);

        gbc.gridy = 2;
        numberButtons[7] = createNumberButton("7", 7);
        numberButtons[8] = createNumberButton("8", 8);
        numberButtons[9] = createNumberButton("9", 9);

        gbc.gridx = 0;
        numberPanel.add(numberButtons[7], gbc);
        gbc.gridx = 1;
        numberPanel.add(numberButtons[8], gbc);
        gbc.gridx = 2;
        numberPanel.add(numberButtons[9], gbc);
        gbc.gridx = 3;
        numberPanel.add(createOperationButton("÷", "/"), gbc);

        // Row 3: 4, 5, 6, ×
        gbc.gridy = 3;
        numberButtons[4] = createNumberButton("4", 4);
        numberButtons[5] = createNumberButton("5", 5);
        numberButtons[6] = createNumberButton("6", 6);

        gbc.gridx = 0;
        numberPanel.add(numberButtons[4], gbc);
        gbc.gridx = 1;
        numberPanel.add(numberButtons[5], gbc);
        gbc.gridx = 2;
        numberPanel.add(numberButtons[6], gbc);
        gbc.gridx = 3;
        numberPanel.add(createOperationButton("×", "*"), gbc);

        gbc.gridy = 4;
        numberButtons[1] = createNumberButton("1", 1);
        numberButtons[2] = createNumberButton("2", 2);
        numberButtons[3] = createNumberButton("3", 3);

        gbc.gridx = 0;
        numberPanel.add(numberButtons[1], gbc);
        gbc.gridx = 1;
        numberPanel.add(numberButtons[2], gbc);
        gbc.gridx = 2;
        numberPanel.add(numberButtons[3], gbc);
        gbc.gridx = 3;
        numberPanel.add(createOperationButton("-", "-"), gbc);

        gbc.gridy = 5;
        numberButtons[0] = createNumberButton("0", 0);

        gbc.gridx = 0;
        gbc.gridwidth = 2;
        numberPanel.add(numberButtons[0], gbc);

        gbc.gridwidth = 1;
        gbc.gridx = 2;
        numberPanel.add(createFunctionButton("=", e -> calculateResult()), gbc);
        gbc.gridx = 3;
        numberPanel.add(createOperationButton("+", "+"), gbc);

        buttonPanel.add(numberPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }

    private JButton createNumberButton(String text, int value) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(240, 240, 240));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(60, 45));

        button.addActionListener(e -> {
            if (startNewNumber) {
                displayField.setText("");
                startNewNumber = false;
            }
            String currentText = displayField.getText();
            if (currentText.equals("0")) {
                displayField.setText(text);
            } else {
                displayField.setText(currentText + text);
            }
        });
        return button;
    }

    private JButton createOperationButton(String text, String operation) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(191, 0, 255));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(60, 45));

        button.addActionListener(e -> {
            if (!currentOperation.isEmpty() && !startNewNumber) {
                // Calculate previous operation first
                calculateResult();
            }

            firstNumber = displayField.getText();
            currentOperation = operation;
            startNewNumber = true;
        });

        return button;
    }

    private JButton createFunctionButton(String text, ActionListener listener) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setBackground(new Color(37, 149, 126));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(60, 45));
        button.addActionListener(listener);
        return button;
    }
    private void calculateResult() {
        if (currentOperation.isEmpty() || firstNumber.isEmpty()) {
            return;
        }

        try {
            secondNumber = displayField.getText();

            if (firstNumber.isEmpty() || secondNumber.isEmpty()) {
                showError("Empty Input", "Please enter valid numbers");
                return;
            }

            Operations operation = switch (currentOperation) {
                case "+" -> addOp;
                case "-" -> subOp;
                case "*" -> mulOp;
                case "/" -> divOp;
                default -> null;


            };

            if (operation != null) {
                String result = operation.calculate(firstNumber, secondNumber, currentBase);
                displayField.setText(result);

                firstNumber = result;
                currentOperation = "";
                startNewNumber = true;
            }

        } catch (IllegalArgumentException e) {
            showError("Invalid Input", e.getMessage());
            clearAll();
        } catch (ArithmeticException e) {
            showError("Math Error", e.getMessage());
            clearAll();
        } catch (Exception e) {
            showError("Error", "An unexpected error occurred: " + e.getMessage());
            clearAll();
        }
    }

    private void clearDisplay() {
        displayField.setText("0");
        startNewNumber = true;
    }

    private void clearAll() {
        displayField.setText("0");
        firstNumber = "";
        secondNumber = "";
        currentOperation = "";
        startNewNumber = true;
    }

    private void updateButtonStates() {

        for (int i = 0; i < 16; i++) {
            if (numberButtons[i] != null) {
                numberButtons[i].setEnabled(i < currentBase);

                if (i < currentBase) {
                    numberButtons[i].setBackground(new Color(240, 240, 240));
                } else {
                    numberButtons[i].setBackground(new Color(200, 200, 200));
                }
            }
        }
    }

    private void showError(String title, String message) {
        JOptionPane.showMessageDialog(this,
                message,
                title,
                JOptionPane.ERROR_MESSAGE);
    }

    static void main(String[] args) {
        SwingUtilities.invokeLater(Calcscreen::new);
    }

    public Division getDivOp() {
        return divOp;
    }

    public void setDivOp(Division divOp) {
        this.divOp = divOp;
    }
}
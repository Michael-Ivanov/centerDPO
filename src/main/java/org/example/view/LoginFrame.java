package org.example.view;

import org.example.controller.AuthorizationController;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField textFieldLogin;
    private JPasswordField passwordField;
    private JButton buttonEnter;
    private JButton buttonCancel;

    public LoginFrame() {
        setTitle("Авторизация");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(350, 200);
        setLocationRelativeTo(null);

        initComponents();
        setupLayout();
        setupListeners();
    }

    private void initComponents() {
        textFieldLogin = new JTextField(20);
        textFieldLogin.setFont(new Font("Arial", Font.PLAIN, 12));
        passwordField = new JPasswordField(20);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 12));

        buttonEnter = new JButton("Войти");
        buttonEnter.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonCancel = new JButton("Отмена");
        buttonCancel.setFont(new Font("Arial", Font.PLAIN, 12));
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0;
        gbc.gridy = 0;
        mainPanel.add(new JLabel("Логин:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(textFieldLogin, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.NONE;
        mainPanel.add(new JLabel("Пароль:"), gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        mainPanel.add(passwordField, gbc);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 15));
        buttonPanel.add(buttonEnter);
        buttonPanel.add(buttonCancel);

        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        mainPanel.add(buttonPanel, gbc);

        add(mainPanel);
    }

    private void setupListeners() {
        buttonEnter.addActionListener(e -> performLogin());
        buttonCancel.addActionListener(e -> {
            dispose();
            System.exit(0);
        });

        passwordField.addActionListener(e -> performLogin());
    }

    private void performLogin() {
        String login = textFieldLogin.getText().trim();
        String password = new String(passwordField.getPassword());

        if (AuthorizationController.isEmptyAccept(login, password)) {
            JOptionPane.showMessageDialog(this,
                "Заполните все поля!",
                "Ошибка",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        int role = AuthorizationController.getAccept(login, password);

        switch (role) {
            case 1:
                dispose();
                new AdminFrame().setVisible(true);
                break;
            case 2:
                dispose();
                new CenterAdminFrame().setVisible(true);
                break;
            case 3:
                dispose();
                new UserFrame().setVisible(true);
                break;
            case 4:
                dispose();
                new GuestFrame().setVisible(true);
                break;
            default:
                JOptionPane.showMessageDialog(this,
                    "Неверный логин или пароль!",
                    "Ошибка",
                    JOptionPane.ERROR_MESSAGE);
                passwordField.setText("");
                textFieldLogin.requestFocus();
        }
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
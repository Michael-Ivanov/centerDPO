package org.example.view;

import org.example.dao.RoleDAO;
import org.example.dao.UserDAO;
import org.example.model.Role;
import org.example.model.User;
import org.example.util.PasswordUtil;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class AdminFrame extends JFrame {
    private JTable usersTable;
    private JButton buttonAddUser;
    private JButton buttonEditUser;
    private JButton buttonDeleteUser;
    private JButton buttonBack;

    public AdminFrame() {
        setTitle("Администратор системы");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 400);
        setLocationRelativeTo(null);

        initComponents();
        setupLayout();
        loadUsers();
    }

    private void initComponents() {
        usersTable = new JTable();
        usersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        usersTable.setRowHeight(20);

        buttonAddUser = new JButton("Добавить пользователя");
        buttonAddUser.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonEditUser = new JButton("Редактировать");
        buttonEditUser.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonDeleteUser = new JButton("Удалить");
        buttonDeleteUser.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonBack = new JButton("Выйти");
        buttonBack.setFont(new Font("Arial", Font.PLAIN, 12));
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(usersTable);
        mainPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.add(buttonAddUser);
        buttonPanel.add(buttonEditUser);
        buttonPanel.add(buttonDeleteUser);
        buttonPanel.add(buttonBack);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        buttonAddUser.addActionListener(e -> addUser());
        buttonEditUser.addActionListener(e -> editUser());
        buttonDeleteUser.addActionListener(e -> deleteUser());
        buttonBack.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
    }

    private void loadUsers() {
        UserDAO userDAO = new UserDAO();
        try {
            List<User> users = userDAO.findAll();
            String[] columnNames = {"ID", "Логин", "Роль"};
            Object[][] data = new Object[users.size()][3];

            for (int i = 0; i < users.size(); i++) {
                User user = users.get(i);
                data[i][0] = user.getId();
                data[i][1] = user.getLogin();
                data[i][2] = user.getRole().getName();
            }

            usersTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Ошибка загрузки пользователей: " + e.getMessage(),
                "Ошибка",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addUser() {
        JTextField loginField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"admin", "center_admin", "user", "guest"});

        JPanel panel = new JPanel(new GridLayout(3, 2, 5, 5));
        panel.add(new JLabel("Логин:"));
        panel.add(loginField);
        panel.add(new JLabel("Пароль:"));
        panel.add(passwordField);
        panel.add(new JLabel("Роль:"));
        panel.add(roleCombo);

        int result = JOptionPane.showConfirmDialog(this, panel, "Добавить пользователя", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String login = loginField.getText().trim();
            String password = new String(passwordField.getPassword());
            String roleName = (String) roleCombo.getSelectedItem();

            if (login.isEmpty() || password.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Заполните все поля!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UserDAO userDAO = new UserDAO();
            RoleDAO roleDAO = new RoleDAO();
            try {
                Role role = roleDAO.findByName(roleName);
                if (role == null) {
                    JOptionPane.showMessageDialog(this, "Роль не найдена!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                User user = new User(login, PasswordUtil.hashSHA256(password), role);
                userDAO.insert(user);
                loadUsers();
                JOptionPane.showMessageDialog(this, "Пользователь добавлен!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void editUser() {
        int selectedRow = usersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите пользователя!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int userId = (int) usersTable.getValueAt(selectedRow, 0);
        String currentLogin = (String) usersTable.getValueAt(selectedRow, 1);

        JTextField loginField = new JTextField(currentLogin, 20);
        JPasswordField passwordField = new JPasswordField(20);

        JPanel panel = new JPanel(new GridLayout(2, 2, 5, 5));
        panel.add(new JLabel("Логин:"));
        panel.add(loginField);
        panel.add(new JLabel("Новый пароль:"));
        panel.add(passwordField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Редактировать ��ользователя", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            String login = loginField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (login.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Логин не может быть пустым!", "Ошибка", JOptionPane.ERROR_MESSAGE);
                return;
            }

            UserDAO userDAO = new UserDAO();
            try {
                User user = userDAO.findById(userId);
                user.setLogin(login);
                if (!password.isEmpty()) {
                    user.setPassword(PasswordUtil.hashSHA256(password));
                }
                userDAO.update(user);
                loadUsers();
                JOptionPane.showMessageDialog(this, "Пользователь обновлён!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteUser() {
        int selectedRow = usersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите пользователя!", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, "Удалить пользователя?", "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            int userId = (int) usersTable.getValueAt(selectedRow, 0);
            UserDAO userDAO = new UserDAO();
            try {
                userDAO.delete(userId);
                loadUsers();
                JOptionPane.showMessageDialog(this, "Пользователь удалён!");
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Ошибка: " + e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}
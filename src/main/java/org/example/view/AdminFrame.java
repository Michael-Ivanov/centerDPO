package org.example.view;

import org.example.dao.UserDAO;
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
                data[i][2] = user.getRole();
            }

            usersTable.setModel(new javax.swing.table.DefaultTableModel(data, columnNames));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Ошибка загрузки пользователей: " + e.getMessage(),
                "Ошибка",
                JOptionPane.ERROR_MESSAGE);
        }
    }
}
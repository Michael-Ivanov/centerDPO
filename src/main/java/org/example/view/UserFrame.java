package org.example.view;

import org.example.dao.StudentDAO;
import org.example.model.Student;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class UserFrame extends JFrame {
    private JTable studentsTable;
    private JButton buttonRefresh;
    private JButton buttonBack;

    public UserFrame() {
        setTitle("Пользователь");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);

        initComponents();
        setupLayout();
        loadStudents();
    }

    private void initComponents() {
        studentsTable = new JTable();
        studentsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        studentsTable.setRowHeight(20);

        buttonRefresh = new JButton("Обновить");
        buttonRefresh.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonBack = new JButton("Выйти");
        buttonBack.setFont(new Font("Arial", Font.PLAIN, 12));
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        mainPanel.add(new JScrollPane(studentsTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.add(buttonRefresh);
        buttonPanel.add(buttonBack);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        buttonBack.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        buttonRefresh.addActionListener(e -> loadStudents());
    }

    private void loadStudents() {
        try {
            StudentDAO dao = new StudentDAO();
            List<Student> list = dao.findAll();
            String[] cols = {"ID", "Фамилия", "Имя", "Отчество", "Группа"};
            Object[][] data = new Object[list.size()][5];
            for (int i = 0; i < list.size(); i++) {
                Student s = list.get(i);
                data[i][0] = s.getId();
                data[i][1] = s.getLastName();
                data[i][2] = s.getFirstName();
                data[i][3] = s.getMiddleName();
                data[i][4] = s.getGroup();
            }
            studentsTable.setModel(new DefaultTableModel(data, cols));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Ошибка загрузки студентов: " + e.getMessage(),
                "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}
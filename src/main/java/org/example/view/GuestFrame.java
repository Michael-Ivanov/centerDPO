package org.example.view;

import org.example.dao.CourseDAO;
import org.example.model.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class GuestFrame extends JFrame {
    private JTable coursesTable;
    private JButton buttonRefresh;
    private JButton buttonBack;

    public GuestFrame() {
        setTitle("Гость - Просмотр курсов");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 300);
        setLocationRelativeTo(null);

        initComponents();
        setupLayout();
        loadCourses();
    }

    private void initComponents() {
        coursesTable = new JTable();
        coursesTable.setFont(new Font("Arial", Font.PLAIN, 12));
        coursesTable.setRowHeight(20);

        buttonRefresh = new JButton("Обновить");
        buttonRefresh.setFont(new Font("Arial", Font.PLAIN, 12));
        buttonBack = new JButton("Выйти");
        buttonBack.setFont(new Font("Arial", Font.PLAIN, 12));
    }

    private void setupLayout() {
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        mainPanel.add(new JScrollPane(coursesTable), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        buttonPanel.add(buttonRefresh);
        buttonPanel.add(buttonBack);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);

        buttonBack.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
        buttonRefresh.addActionListener(e -> loadCourses());
    }

    private void loadCourses() {
        try {
            CourseDAO dao = new CourseDAO();
            List<Course> list = dao.findAll();
            String[] cols = {"ID", "Название", "Часы", "Преподаватель"};
            Object[][] data = new Object[list.size()][4];
            for (int i = 0; i < list.size(); i++) {
                Course c = list.get(i);
                data[i][0] = c.getId();
                data[i][1] = c.getName();
                data[i][2] = c.getHours();
                data[i][3] = c.getTeacher() != null && c.getTeacher().getId() > 0 ? c.getTeacher().getLastName() + " " + c.getTeacher().getFirstName() : "-";
            }
            coursesTable.setModel(new DefaultTableModel(data, cols));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,
                "Ошибка загрузки курсов: " + e.getMessage(),
                "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}
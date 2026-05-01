package org.example.view;

import org.example.dao.StudentDAO;
import org.example.dao.TeacherDAO;
import org.example.dao.ProgramDAO;
import org.example.dao.CourseDAO;
import org.example.model.Student;
import org.example.model.Teacher;
import org.example.model.Program;
import org.example.model.Course;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class CenterAdminFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private JTable studentsTable;
    private JTable teachersTable;
    private JTable programsTable;
    private JTable coursesTable;

    private JButton buttonAddStudent;
    private JButton buttonEditStudent;
    private JButton buttonDeleteStudent;
    private JButton buttonAddTeacher;
    private JButton buttonEditTeacher;
    private JButton buttonDeleteTeacher;
    private JButton buttonAddProgram;
    private JButton buttonEditProgram;
    private JButton buttonDeleteProgram;
    private JButton buttonAddCourse;
    private JButton buttonEditCourse;
    private JButton buttonDeleteCourse;
    private JButton buttonBack;

    public CenterAdminFrame() {
        setTitle("Администратор центра");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 500);
        setLocationRelativeTo(null);

        initComponents();
        setupLayout();
        loadData();
    }

    private void initComponents() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Arial", Font.PLAIN, 12));

        studentsTable = new JTable();
        studentsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        studentsTable.setRowHeight(20);

        teachersTable = new JTable();
        teachersTable.setFont(new Font("Arial", Font.PLAIN, 12));
        teachersTable.setRowHeight(20);

        programsTable = new JTable();
        programsTable.setFont(new Font("Arial", Font.PLAIN, 12));
        programsTable.setRowHeight(20);

        coursesTable = new JTable();
        coursesTable.setFont(new Font("Arial", Font.PLAIN, 12));
        coursesTable.setRowHeight(20);

        buttonAddStudent = new JButton("Добавить");
        buttonEditStudent = new JButton("Редактировать");
        buttonDeleteStudent = new JButton("Удалить");
        buttonAddTeacher = new JButton("Добавить");
        buttonEditTeacher = new JButton("Редактировать");
        buttonDeleteTeacher = new JButton("Удалить");
        buttonAddProgram = new JButton("Добавить");
        buttonEditProgram = new JButton("Редактировать");
        buttonDeleteProgram = new JButton("Удалить");
        buttonAddCourse = new JButton("Добавить");
        buttonEditCourse = new JButton("Редактировать");
        buttonDeleteCourse = new JButton("Удалить");
        buttonBack = new JButton("Выйти");

        for (JButton btn : new JButton[]{buttonAddStudent, buttonEditStudent, buttonDeleteStudent,
                buttonAddTeacher, buttonEditTeacher, buttonDeleteTeacher,
                buttonAddProgram, buttonEditProgram, buttonDeleteProgram,
                buttonAddCourse, buttonEditCourse, buttonDeleteCourse, buttonBack}) {
            btn.setFont(new Font("Arial", Font.PLAIN, 12));
        }
    }

    private void setupLayout() {
        tabbedPane.addTab("Студенты", createStudentPanel());
        tabbedPane.addTab("Преподаватели", createTeacherPanel());
        tabbedPane.addTab("Программы", createProgramPanel());
        tabbedPane.addTab("Курсы", createCoursePanel());

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(tabbedPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonPanel.add(buttonBack);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        add(mainPanel);
    }

    private JPanel createStudentPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(studentsTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.add(buttonAddStudent);
        buttons.add(buttonEditStudent);
        buttons.add(buttonDeleteStudent);
        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTeacherPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(teachersTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.add(buttonAddTeacher);
        buttons.add(buttonEditTeacher);
        buttons.add(buttonDeleteTeacher);
        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createProgramPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(programsTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.add(buttonAddProgram);
        buttons.add(buttonEditProgram);
        buttons.add(buttonDeleteProgram);
        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createCoursePanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panel.add(new JScrollPane(coursesTable), BorderLayout.CENTER);

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        buttons.add(buttonAddCourse);
        buttons.add(buttonEditCourse);
        buttons.add(buttonDeleteCourse);
        panel.add(buttons, BorderLayout.SOUTH);

        return panel;
    }

    private void loadData() {
        loadStudents();
        loadTeachers();
        loadPrograms();
        loadCourses();
    }

    private void loadStudents() {
        try {
            StudentDAO dao = new StudentDAO();
            List<Student> list = dao.findAll();
            String[] cols = {"ID", "Фамилия", "Имя", "Отчество", "Группа", "Телефон", "Email"};
            Object[][] data = new Object[list.size()][7];
            for (int i = 0; i < list.size(); i++) {
                Student s = list.get(i);
                data[i][0] = s.getId();
                data[i][1] = s.getLastName();
                data[i][2] = s.getFirstName();
                data[i][3] = s.getMiddleName();
                data[i][4] = s.getGroup();
                data[i][5] = s.getPhone();
                data[i][6] = s.getEmail();
            }
            studentsTable.setModel(new DefaultTableModel(data, cols));
        } catch (SQLException e) {
            showError("Ошибка загрузки студентов: " + e.getMessage());
        }
    }

    private void loadTeachers() {
        try {
            TeacherDAO dao = new TeacherDAO();
            List<Teacher> list = dao.findAll();
            String[] cols = {"ID", "Фамилия", "Имя", "Отчество", "Должность", "Телефон"};
            Object[][] data = new Object[list.size()][6];
            for (int i = 0; i < list.size(); i++) {
                Teacher t = list.get(i);
                data[i][0] = t.getId();
                data[i][1] = t.getLastName();
                data[i][2] = t.getFirstName();
                data[i][3] = t.getMiddleName();
                data[i][4] = t.getPosition();
                data[i][5] = t.getPhone();
            }
            teachersTable.setModel(new DefaultTableModel(data, cols));
        } catch (SQLException e) {
            showError("Ошибка загрузки преподавателей: " + e.getMessage());
        }
    }

    private void loadPrograms() {
        try {
            ProgramDAO dao = new ProgramDAO();
            List<Program> list = dao.findAll();
            String[] cols = {"ID", "Код", "Название", "Длительность"};
            Object[][] data = new Object[list.size()][4];
            for (int i = 0; i < list.size(); i++) {
                Program p = list.get(i);
                data[i][0] = p.getId();
                data[i][1] = p.getCode();
                data[i][2] = p.getName();
                data[i][3] = p.getDuration();
            }
            programsTable.setModel(new DefaultTableModel(data, cols));
        } catch (SQLException e) {
            showError("Ошибка загрузки программ: " + e.getMessage());
        }
    }

    private void loadCourses() {
        try {
            CourseDAO dao = new CourseDAO();
            List<Course> list = dao.findAll();
            String[] cols = {"ID", "Название", "Часы"};
            Object[][] data = new Object[list.size()][3];
            for (int i = 0; i < list.size(); i++) {
                Course c = list.get(i);
                data[i][0] = c.getId();
                data[i][1] = c.getName();
                data[i][2] = c.getHours();
            }
            coursesTable.setModel(new DefaultTableModel(data, cols));
        } catch (SQLException e) {
            showError("Ошибка загрузки курсов: " + e.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}
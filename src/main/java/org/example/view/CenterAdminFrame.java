package org.example.view;

import org.example.dao.StudentDAO;
import org.example.dao.TeacherDAO;
import org.example.dao.ProgramDAO;
import org.example.dao.CourseDAO;
import org.example.dao.UserDAO;
import org.example.model.Student;
import org.example.model.Teacher;
import org.example.model.Program;
import org.example.model.Course;
import org.example.model.User;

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

        buttonAddStudent.addActionListener(e -> addStudent());
        buttonEditStudent.addActionListener(e -> editStudent());
        buttonDeleteStudent.addActionListener(e -> deleteStudent());
        buttonAddTeacher.addActionListener(e -> addTeacher());
        buttonEditTeacher.addActionListener(e -> editTeacher());
        buttonDeleteTeacher.addActionListener(e -> deleteTeacher());
        buttonAddProgram.addActionListener(e -> addProgram());
        buttonEditProgram.addActionListener(e -> editProgram());
        buttonDeleteProgram.addActionListener(e -> deleteProgram());
        buttonAddCourse.addActionListener(e -> addCourse());
        buttonEditCourse.addActionListener(e -> editCourse());
        buttonDeleteCourse.addActionListener(e -> deleteCourse());
        buttonBack.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });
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
            showError("Ошибка загрузки курсов: " + e.getMessage());
        }
    }

    private void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }

    private void addStudent() {
        JTextField lastName = new JTextField();
        JTextField firstName = new JTextField();
        JTextField middleName = new JTextField();
        JTextField group = new JTextField();
        JTextField phone = new JTextField();
        JTextField email = new JTextField();
        JTextField studentId = new JTextField();
        JComboBox<String> genderCombo = new JComboBox<>(new String[]{"М", "Ж"});

        JPanel p = new JPanel(new GridLayout(8, 2, 5, 5));
        p.add(new JLabel("Фамилия:")); p.add(lastName);
        p.add(new JLabel("Имя:")); p.add(firstName);
        p.add(new JLabel("Отчество:")); p.add(middleName);
        p.add(new JLabel("Группа:")); p.add(group);
        p.add(new JLabel("Телефон:")); p.add(phone);
        p.add(new JLabel("Email:")); p.add(email);
        p.add(new JLabel("№ студенческого:")); p.add(studentId);
        p.add(new JLabel("Пол:")); p.add(genderCombo);

        int result = JOptionPane.showConfirmDialog(this, p, "Добавить студента", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Student s = new Student(lastName.getText(), firstName.getText(), middleName.getText(),
                    java.time.LocalDate.of(2000, 1, 1), (String) genderCombo.getSelectedItem(), phone.getText(), email.getText(),
                    studentId.getText(), group.getText(), null);
                new StudentDAO().insert(s);
                loadStudents();
                JOptionPane.showMessageDialog(this, "Студент добавлен!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void editStudent() {
        int row = studentsTable.getSelectedRow();
        if (row < 0) { showError("Выберите студента!"); return; }
        int id = (int) studentsTable.getValueAt(row, 0);
        
        try {
            StudentDAO dao = new StudentDAO();
            Student s = dao.findById(id);
            if (s == null) { showError("Студент не найден!"); return; }
            
            JTextField lastName = new JTextField(s.getLastName());
            JTextField firstName = new JTextField(s.getFirstName());
            JTextField middleName = new JTextField(s.getMiddleName());
            JTextField group = new JTextField(s.getGroup());
            JTextField phone = new JTextField(s.getPhone());
            JTextField email = new JTextField(s.getEmail());
            JTextField studentId = new JTextField(s.getStudentId());
            JComboBox<String> genderCombo = new JComboBox<>(new String[]{"М", "Ж"});
            genderCombo.setSelectedItem(s.getGender());

            JPanel p = new JPanel(new GridLayout(8, 2, 5, 5));
            p.add(new JLabel("Фамилия:")); p.add(lastName);
            p.add(new JLabel("Имя:")); p.add(firstName);
            p.add(new JLabel("Отчество:")); p.add(middleName);
            p.add(new JLabel("Группа:")); p.add(group);
            p.add(new JLabel("Телефон:")); p.add(phone);
            p.add(new JLabel("Email:")); p.add(email);
            p.add(new JLabel("№ студенческого:")); p.add(studentId);
            p.add(new JLabel("Пол:")); p.add(genderCombo);

            int result = JOptionPane.showConfirmDialog(this, p, "Редактировать студента", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                s.setLastName(lastName.getText());
                s.setFirstName(firstName.getText());
                s.setMiddleName(middleName.getText());
                s.setGroup(group.getText());
                s.setPhone(phone.getText());
                s.setEmail(email.getText());
                s.setStudentId(studentId.getText());
                s.setGender((String) genderCombo.getSelectedItem());
                dao.update(s);
                loadStudents();
                JOptionPane.showMessageDialog(this, "Студент обновлён!");
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void deleteStudent() {
        int row = studentsTable.getSelectedRow();
        if (row < 0) { showError("Выберите студента!"); return; }
        int id = (int) studentsTable.getValueAt(row, 0);
        if (JOptionPane.showConfirmDialog(this, "Удалить?", "Подтверждение", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                new StudentDAO().delete(id);
                loadStudents();
            } catch (Exception e) { showError(e.getMessage()); }
        }
    }

    private void addTeacher() {
        JTextField lastName = new JTextField();
        JTextField firstName = new JTextField();
        JTextField middleName = new JTextField();
        JTextField position = new JTextField();
        JTextField phone = new JTextField();
        JTextField email = new JTextField();
        JTextField teacherId = new JTextField();
        JComboBox<String> genderCombo = new JComboBox<>(new String[]{"М", "Ж"});

        JPanel p = new JPanel(new GridLayout(8, 2, 5, 5));
        p.add(new JLabel("Фамилия:")); p.add(lastName);
        p.add(new JLabel("Имя:")); p.add(firstName);
        p.add(new JLabel("Отчество:")); p.add(middleName);
        p.add(new JLabel("Должность:")); p.add(position);
        p.add(new JLabel("Телефон:")); p.add(phone);
        p.add(new JLabel("Email:")); p.add(email);
        p.add(new JLabel("Табельный №:")); p.add(teacherId);
        p.add(new JLabel("Пол:")); p.add(genderCombo);

        int result = JOptionPane.showConfirmDialog(this, p, "Добавить преподавателя", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Teacher t = new Teacher(lastName.getText(), firstName.getText(), middleName.getText(),
                    java.time.LocalDate.of(1980, 1, 1), (String) genderCombo.getSelectedItem(), phone.getText(), email.getText(),
                    teacherId.getText(), position.getText());
                new TeacherDAO().insert(t);
                loadTeachers();
                JOptionPane.showMessageDialog(this, "Преподаватель добавлен!");
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void editTeacher() {
        int row = teachersTable.getSelectedRow();
        if (row < 0) { showError("Выберите преподавателя!"); return; }
        int id = (int) teachersTable.getValueAt(row, 0);
        
        try {
            TeacherDAO dao = new TeacherDAO();
            Teacher t = dao.findById(id);
            if (t == null) { showError("Преподаватель не найден!"); return; }
            
            JTextField lastName = new JTextField(t.getLastName());
            JTextField firstName = new JTextField(t.getFirstName());
            JTextField middleName = new JTextField(t.getMiddleName());
            JTextField position = new JTextField(t.getPosition());
            JTextField phone = new JTextField(t.getPhone());
            JTextField email = new JTextField(t.getEmail());
            JTextField teacherId = new JTextField(t.getTeacherId());
            JComboBox<String> genderCombo = new JComboBox<>(new String[]{"М", "Ж"});
            genderCombo.setSelectedItem(t.getGender());

            JPanel p = new JPanel(new GridLayout(8, 2, 5, 5));
            p.add(new JLabel("Фамилия:")); p.add(lastName);
            p.add(new JLabel("Имя:")); p.add(firstName);
            p.add(new JLabel("Отчество:")); p.add(middleName);
            p.add(new JLabel("Должность:")); p.add(position);
            p.add(new JLabel("Телефон:")); p.add(phone);
            p.add(new JLabel("Email:")); p.add(email);
            p.add(new JLabel("Табельный №:")); p.add(teacherId);
            p.add(new JLabel("Пол:")); p.add(genderCombo);

            int result = JOptionPane.showConfirmDialog(this, p, "Редактировать преподавателя", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                t.setLastName(lastName.getText());
                t.setFirstName(firstName.getText());
                t.setMiddleName(middleName.getText());
                t.setPosition(position.getText());
                t.setPhone(phone.getText());
                t.setEmail(email.getText());
                t.setTeacherId(teacherId.getText());
                t.setGender((String) genderCombo.getSelectedItem());
                dao.update(t);
                loadTeachers();
                JOptionPane.showMessageDialog(this, "Преподаватель обновлён!");
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void deleteTeacher() {
        int row = teachersTable.getSelectedRow();
        if (row < 0) { showError("Выберите преподавателя!"); return; }
        int id = (int) teachersTable.getValueAt(row, 0);
        String teacherName = teachersTable.getValueAt(row, 1) + " " + teachersTable.getValueAt(row, 2);
        
        try {
            CourseDAO courseDAO = new CourseDAO();
            List<Course> courses = courseDAO.findByTeacherId(id);
            if (!courses.isEmpty()) {
                StringBuilder sb = new StringBuilder("На этого преподавателя назначены курсы:\n");
                for (Course c : courses) {
                    sb.append("- ").append(c.getName()).append("\n");
                }
                sb.append("Сначала удалите эти курсы.");
                showError(sb.toString());
                return;
            }
        } catch (SQLException e) {
            showError(e.getMessage());
            return;
        }
        
        if (JOptionPane.showConfirmDialog(this, "Удалить преподавателя " + teacherName + "?", "Подтверждение", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                new TeacherDAO().delete(id);
                loadTeachers();
                JOptionPane.showMessageDialog(this, "Преподаватель удалён!");
            } catch (Exception e) { showError(e.getMessage()); }
        }
    }

    private void addProgram() {
        JTextField code = new JTextField();
        JTextField name = new JTextField();
        JTextField description = new JTextField();
        JTextField duration = new JTextField();

        JPanel p = new JPanel(new GridLayout(4, 2, 5, 5));
        p.add(new JLabel("Код:")); p.add(code);
        p.add(new JLabel("Название:")); p.add(name);
        p.add(new JLabel("Описание:")); p.add(description);
        p.add(new JLabel("Длительность (мес.):")); p.add(duration);

        int result = JOptionPane.showConfirmDialog(this, p, "Добавить программу", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String durationStr = duration.getText().trim();
                if (durationStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Поле 'Длительность' обязательно для заполнения!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int durationVal = Integer.parseInt(durationStr);
                if (durationVal <= 0) {
                    JOptionPane.showMessageDialog(this, "Длительность должна быть положительным числом!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                Program pr = new Program(code.getText().trim(), name.getText().trim(), description.getText().trim(), durationVal);
                new ProgramDAO().insert(pr);
                loadPrograms();
                JOptionPane.showMessageDialog(this, "Программа добавлена!");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "В поле 'Длительность' должно быть целое число!", "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
            } catch (Exception e) {
                showError(e.getMessage());
            }
        }
    }

    private void editProgram() {
        int row = programsTable.getSelectedRow();
        if (row < 0) { showError("Выберите программу!"); return; }
        int id = (int) programsTable.getValueAt(row, 0);
        
        try {
            ProgramDAO dao = new ProgramDAO();
            Program p = dao.findById(id);
            if (p == null) { showError("Программа не найдена!"); return; }
            
            JTextField code = new JTextField(p.getCode());
            JTextField name = new JTextField(p.getName());
            JTextField description = new JTextField(p.getDescription());
            JTextField duration = new JTextField(String.valueOf(p.getDuration()));

            JPanel panel = new JPanel(new GridLayout(4, 2, 5, 5));
            panel.add(new JLabel("Код:")); panel.add(code);
            panel.add(new JLabel("Название:")); panel.add(name);
            panel.add(new JLabel("Описание:")); panel.add(description);
            panel.add(new JLabel("Длительность (мес.):")); panel.add(duration);

            int result = JOptionPane.showConfirmDialog(this, panel, "Редактировать программу", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                try {
                    String durationStr = duration.getText().trim();
                    if (durationStr.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Поле 'Длительность' обязательно для заполнения!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    int durationVal = Integer.parseInt(durationStr);
                    if (durationVal <= 0) {
                        JOptionPane.showMessageDialog(this, "Длительность должна быть положительным числом!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    p.setCode(code.getText().trim());
                    p.setName(name.getText().trim());
                    p.setDescription(description.getText().trim());
                    p.setDuration(durationVal);
                    dao.update(p);
                    loadPrograms();
                    JOptionPane.showMessageDialog(this, "Программа обновлена!");
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "В поле 'Длительность' должно быть целое число!", "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
                } catch (Exception e) {
                    showError(e.getMessage());
                }
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void deleteProgram() {
        int row = programsTable.getSelectedRow();
        if (row < 0) { showError("Выберите программу!"); return; }
        int id = (int) programsTable.getValueAt(row, 0);
        
        try {
            CourseDAO courseDAO = new CourseDAO();
            List<Course> courses = courseDAO.findByProgramId(id);
            if (!courses.isEmpty()) {
                StringBuilder sb = new StringBuilder("К этой программе привязаны курсы:\n");
                for (Course c : courses) {
                    sb.append("- ").append(c.getName()).append("\n");
                }
                sb.append("Сначала удалите эти курсы.");
                showError(sb.toString());
                return;
            }
        } catch (SQLException e) {
            showError(e.getMessage());
            return;
        }
        
        if (JOptionPane.showConfirmDialog(this, "Удалить программу?", "Подтверждение", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                new ProgramDAO().delete(id);
                loadPrograms();
                JOptionPane.showMessageDialog(this, "Программа удалена!");
            } catch (Exception e) {
                if (e.getMessage().contains("foreign key constraint")) {
                    showError("Нельзя удалить: программа используется курсами. Сначала удалите курсы.");
                } else {
                    showError(e.getMessage());
                }
            }
        }
    }

    private void addCourse() {
        JTextField name = new JTextField();
        JTextField hours = new JTextField();
        
        try {
            TeacherDAO teacherDAO = new TeacherDAO();
            List<Teacher> teachers = teacherDAO.findAll();
            String[] teacherNames = new String[teachers.size() + 1];
            teacherNames[0] = "-";
            for (int i = 0; i < teachers.size(); i++) {
                teacherNames[i + 1] = teachers.get(i).getLastName() + " " + teachers.get(i).getFirstName();
            }
            JComboBox<String> teacherCombo = new JComboBox<>(teacherNames);
            
            ProgramDAO programDAO = new ProgramDAO();
            List<Program> programs = programDAO.findAll();
            String[] programNames = new String[programs.size() + 1];
            programNames[0] = "-";
            for (int i = 0; i < programs.size(); i++) {
                programNames[i + 1] = programs.get(i).getCode() + " - " + programs.get(i).getName();
            }
            JComboBox<String> programCombo = new JComboBox<>(programNames);

            JPanel p = new JPanel(new GridLayout(4, 2, 5, 5));
            p.add(new JLabel("Название:")); p.add(name);
            p.add(new JLabel("Часы:")); p.add(hours);
            p.add(new JLabel("Преподаватель:")); p.add(teacherCombo);
            p.add(new JLabel("Программа:")); p.add(programCombo);

            int result = JOptionPane.showConfirmDialog(this, p, "Добавить курс", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                int teacherIdx = teacherCombo.getSelectedIndex() - 1;
                int programIdx = programCombo.getSelectedIndex() - 1;
                
                String hoursStr = hours.getText().trim();
                if (hoursStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Поле 'Часы' обязательно для заполнения!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int hoursVal;
                try {
                    hoursVal = Integer.parseInt(hoursStr);
                    if (hoursVal <= 0) {
                        JOptionPane.showMessageDialog(this, "Количество часов должно быть положительным числом!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "В поле 'Часы' должно быть целое число!", "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                Course c = new Course(name.getText().trim(), null, null, hoursVal);
                if (teacherIdx >= 0) {
                    c.setTeacher(teachers.get(teacherIdx));
                }
                if (programIdx >= 0) {
                    c.setProgram(programs.get(programIdx));
                }
                new CourseDAO().insert(c);
                loadCourses();
                JOptionPane.showMessageDialog(this, "Курс добавлен!");
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void editCourse() {
        int row = coursesTable.getSelectedRow();
        if (row < 0) { showError("Выберите курс!"); return; }
        int id = (int) coursesTable.getValueAt(row, 0);
        
        try {
            CourseDAO dao = new CourseDAO();
            Course c = dao.findById(id);
            if (c == null) { showError("Курс не найден!"); return; }
            
            JTextField name = new JTextField(c.getName());
            JTextField hours = new JTextField(String.valueOf(c.getHours()));
            
            TeacherDAO teacherDAO = new TeacherDAO();
            List<Teacher> teachers = teacherDAO.findAll();
            String[] teacherNames = new String[teachers.size() + 1];
            teacherNames[0] = "-";
            for (int i = 0; i < teachers.size(); i++) {
                teacherNames[i + 1] = teachers.get(i).getLastName() + " " + teachers.get(i).getFirstName();
            }
            JComboBox<String> teacherCombo = new JComboBox<>(teacherNames);
            if (c.getTeacher() != null) {
                for (int i = 0; i < teachers.size(); i++) {
                    if (teachers.get(i).getId() == c.getTeacher().getId()) {
                        teacherCombo.setSelectedIndex(i + 1);
                        break;
                    }
                }
            }
            
            ProgramDAO programDAO = new ProgramDAO();
            List<Program> programs = programDAO.findAll();
            String[] programNames = new String[programs.size() + 1];
            programNames[0] = "-";
            for (int i = 0; i < programs.size(); i++) {
                programNames[i + 1] = programs.get(i).getCode() + " - " + programs.get(i).getName();
            }
            JComboBox<String> programCombo = new JComboBox<>(programNames);
            if (c.getProgram() != null) {
                for (int i = 0; i < programs.size(); i++) {
                    if (programs.get(i).getId() == c.getProgram().getId()) {
                        programCombo.setSelectedIndex(i + 1);
                        break;
                    }
                }
            }

            JPanel p = new JPanel(new GridLayout(4, 2, 5, 5));
            p.add(new JLabel("Название:")); p.add(name);
            p.add(new JLabel("Часы:")); p.add(hours);
            p.add(new JLabel("Преподаватель:")); p.add(teacherCombo);
            p.add(new JLabel("Программа:")); p.add(programCombo);

            int result = JOptionPane.showConfirmDialog(this, p, "Редактировать курс", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                String hoursStr = hours.getText().trim();
                if (hoursStr.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Поле 'Часы' обязательно для заполнения!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int hoursVal;
                try {
                    hoursVal = Integer.parseInt(hoursStr);
                    if (hoursVal <= 0) {
                        JOptionPane.showMessageDialog(this, "Количество часов должно быть положительным числом!", "Ошибка валидации", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "В поле 'Часы' должно быть целое число!", "Ошибка ввода", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                c.setName(name.getText().trim());
                c.setHours(hoursVal);
                int teacherIdx = teacherCombo.getSelectedIndex() - 1;
                int programIdx = programCombo.getSelectedIndex() - 1;
                c.setTeacher(teacherIdx >= 0 ? teachers.get(teacherIdx) : null);
                c.setProgram(programIdx >= 0 ? programs.get(programIdx) : null);
                dao.update(c);
                loadCourses();
                JOptionPane.showMessageDialog(this, "Курс обновлён!");
            }
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void deleteCourse() {
        int row = coursesTable.getSelectedRow();
        if (row < 0) { showError("Выберите курс!"); return; }
        int id = (int) coursesTable.getValueAt(row, 0);
        if (JOptionPane.showConfirmDialog(this, "Удалить?", "Подтверждение", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            try {
                new CourseDAO().delete(id);
                loadCourses();
                JOptionPane.showMessageDialog(this, "Курс удалён!");
            } catch (Exception e) { showError(e.getMessage()); }
        }
    }
}
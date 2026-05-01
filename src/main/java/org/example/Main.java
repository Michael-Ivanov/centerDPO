package org.example;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

import org.example.model.Student;
import org.example.model.Teacher;
import org.example.model.Program;
import org.example.model.Course;
import org.example.util.FileInputOutput;

public class Main {
    static ArrayList<Student> students = new ArrayList<>();
    static ArrayList<Teacher> teachers = new ArrayList<>();
    static ArrayList<Program> programs = new ArrayList<>();
    static ArrayList<Course> courses = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        importData();

        int choice;
        do {
            System.out.println("\n=== Меню centerDPO ===");
            System.out.println("1. Добавить студента");
            System.out.println("2. Добавить преподавателя");
            System.out.println("3. Добавить программу обучения");
            System.out.println("4. Добавить курс");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    addTeacher();
                    break;
                case 3:
                    addProgram();
                    break;
                case 4:
                    addCourse();
                    break;
                case 0:
                    System.out.println("Выход...");
                    exportData();
                    break;
                default:
                    System.out.println("Неверный выбор!");
            }
        } while (choice != 0);
    }

    static void addStudent() {
        System.out.println("\n--- Добавление студента ---");
        System.out.print("Фамилия: ");
        String lastName = scanner.nextLine();
        System.out.print("Имя: ");
        String firstName = scanner.nextLine();
        System.out.print("Отчество: ");
        String middleName = scanner.nextLine();
        System.out.print("Дата рождения (ГГГГ-ММ-ДД): ");
        LocalDate birthDate = LocalDate.parse(scanner.nextLine());
        System.out.print("Пол: ");
        String gender = scanner.nextLine();
        System.out.print("Телефон: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Номер студенческого: ");
        String studentId = scanner.nextLine();
        System.out.print("Группа: ");
        String group = scanner.nextLine();

        Student student = new Student(lastName, firstName, middleName,
                birthDate, gender, phone, email, studentId, group, null);
        students.add(student);
        System.out.println("Студент добавлен: " + student);
    }

    static void addTeacher() {
        System.out.println("\n--- Добавление преподавателя ---");
        System.out.print("Фамилия: ");
        String lastName = scanner.nextLine();
        System.out.print("Имя: ");
        String firstName = scanner.nextLine();
        System.out.print("Отчество: ");
        String middleName = scanner.nextLine();
        System.out.print("Дата рождения (ГГГГ-ММ-ДД): ");
        LocalDate birthDate = LocalDate.parse(scanner.nextLine());
        System.out.print("Пол: ");
        String gender = scanner.nextLine();
        System.out.print("Телефон: ");
        String phone = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Табельный номер: ");
        String teacherId = scanner.nextLine();
        System.out.print("Должность: ");
        String position = scanner.nextLine();

        Teacher teacher = new Teacher(lastName, firstName, middleName,
                birthDate, gender, phone, email, teacherId, position);
        teachers.add(teacher);
        System.out.println("Преподаватель добавлен: " + teacher);
    }

    static void addProgram() {
        System.out.println("\n--- Добавление программы обучения ---");
        System.out.print("Код программы: ");
        String code = scanner.nextLine();
        System.out.print("Название: ");
        String name = scanner.nextLine();
        System.out.print("Описание: ");
        String description = scanner.nextLine();
        System.out.print("Длительность (мес.): ");
        int duration = Integer.parseInt(scanner.nextLine());

        Program program = new Program(code, name, description, duration);
        programs.add(program);
        System.out.println("Программа добавлена: " + program);
    }

    static void addCourse() {
        System.out.println("\n--- Добавление курса ---");
        System.out.print("Название курса: ");
        String name = scanner.nextLine();
        System.out.print("Часы: ");
        int hours = Integer.parseInt(scanner.nextLine());

        Teacher teacher = null;
        if (!teachers.isEmpty()) {
            System.out.println("Выберите преподавателя:");
            for (int i = 0; i < teachers.size(); i++) {
                System.out.println((i + 1) + ". " + teachers.get(i));
            }
            System.out.print("Номер (0 — без преподавателя): ");
            int tChoice = Integer.parseInt(scanner.nextLine());
            if (tChoice > 0 && tChoice <= teachers.size()) {
                teacher = teachers.get(tChoice - 1);
            }
        }

        Program program = null;
        if (!programs.isEmpty()) {
            System.out.println("Выберите программу:");
            for (int i = 0; i < programs.size(); i++) {
                System.out.println((i + 1) + ". " + programs.get(i));
            }
            System.out.print("Номер (0 — без программы): ");
            int pChoice = Integer.parseInt(scanner.nextLine());
            if (pChoice > 0 && pChoice <= programs.size()) {
                program = programs.get(pChoice - 1);
            }
        }

        Course course = new Course(name, teacher, program, hours);
        courses.add(course);
        System.out.println("Курс добавлен: " + course);
    }

    static void importData() {
        try {
            ArrayList<String> data;

            data = FileInputOutput.textFileRead("students.txt");
            FileInputOutput.studentsImport(data, students);
            System.out.println("Загружено студентов: " + students.size());

            data = FileInputOutput.textFileRead("teachers.txt");
            FileInputOutput.teachersImport(data, teachers);
            System.out.println("Загружено преподавателей: " + teachers.size());

            data = FileInputOutput.textFileRead("programs.txt");
            FileInputOutput.programsImport(data, programs);
            System.out.println("Загружено программ: " + programs.size());

        } catch (IOException e) {
            System.out.println("Файлы данных не найдены, начинаем с пустых списков.");
        }
    }

    static void exportData() {
        FileInputOutput.textFileWrite("students.txt", FileInputOutput.studentsExport(students));
        FileInputOutput.textFileWrite("teachers.txt", FileInputOutput.teachersExport(teachers));
        FileInputOutput.textFileWrite("programs.txt", FileInputOutput.programsExport(programs));
        System.out.println("Данные сохранены.");
    }
}

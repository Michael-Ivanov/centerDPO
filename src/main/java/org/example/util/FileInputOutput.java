package org.example.util;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;

import org.example.model.Student;
import org.example.model.Teacher;
import org.example.model.Program;

public class FileInputOutput {

    // Чтение данных из текстового файла
    public static ArrayList<String> textFileRead(String path) throws IOException {
        BufferedReader fileIn = new BufferedReader(new FileReader(path));
        ArrayList<String> buffer = new ArrayList<>();
        String line;
        while ((line = fileIn.readLine()) != null) {
            buffer.add(line);
        }
        fileIn.close();
        return buffer;
    }

    // Запись данных в текстовый файл
    public static boolean textFileWrite(String path, ArrayList<String> buffer) {
        try (BufferedWriter fileOut = new BufferedWriter(new FileWriter(path, false))) {
            for (String line : buffer) {
                fileOut.write(line + "\n");
            }
            return true;
        } catch (IOException e) {
            return false;
        }
    }

    // Импорт студентов из массива строк
    public static boolean studentsImport(ArrayList<String> source, ArrayList<Student> destination) {
        try {
            for (String line : source) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length < 9) continue;
                Student student = new Student(
                        parts[0].trim(), parts[1].trim(), parts[2].trim(),
                        LocalDate.parse(parts[3].trim()), parts[4].trim(),
                        parts[5].trim(), parts[6].trim(),
                        parts[7].trim(), parts[8].trim(), null
                );
                destination.add(student);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Экспорт студентов в массив строк
    public static ArrayList<String> studentsExport(ArrayList<Student> source) {
        ArrayList<String> result = new ArrayList<>();
        for (Student s : source) {
            String line = String.join(";",
                    s.getLastName(), s.getFirstName(), s.getMiddleName(),
                    s.getBirthDate().toString(), s.getGender(),
                    s.getPhone(), s.getEmail(),
                    s.getStudentId(), s.getGroup()
            );
            result.add(line);
        }
        return result;
    }

    // Импорт преподавателей из массива строк
    public static boolean teachersImport(ArrayList<String> source, ArrayList<Teacher> destination) {
        try {
            for (String line : source) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length < 9) continue;
                Teacher teacher = new Teacher(
                        parts[0].trim(), parts[1].trim(), parts[2].trim(),
                        LocalDate.parse(parts[3].trim()), parts[4].trim(),
                        parts[5].trim(), parts[6].trim(),
                        parts[7].trim(), parts[8].trim()
                );
                destination.add(teacher);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Экспорт преподавателей в массив строк
    public static ArrayList<String> teachersExport(ArrayList<Teacher> source) {
        ArrayList<String> result = new ArrayList<>();
        for (Teacher t : source) {
            String line = String.join(";",
                    t.getLastName(), t.getFirstName(), t.getMiddleName(),
                    t.getBirthDate().toString(), t.getGender(),
                    t.getPhone(), t.getEmail(),
                    t.getTeacherId(), t.getPosition()
            );
            result.add(line);
        }
        return result;
    }

    // Импорт программ из массива строк
    public static boolean programsImport(ArrayList<String> source, ArrayList<Program> destination) {
        try {
            for (String line : source) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(";");
                if (parts.length < 4) continue;
                Program program = new Program(
                        parts[0].trim(), parts[1].trim(),
                        parts[2].trim(), Integer.parseInt(parts[3].trim())
                );
                destination.add(program);
            }
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // Экспорт программ в массив строк
    public static ArrayList<String> programsExport(ArrayList<Program> source) {
        ArrayList<String> result = new ArrayList<>();
        for (Program p : source) {
            String line = String.join(";",
                    p.getCode(), p.getName(), p.getDescription(),
                    String.valueOf(p.getDuration())
            );
            result.add(line);
        }
        return result;
    }
}

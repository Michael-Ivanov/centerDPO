package org.example.model;

import java.time.LocalDate;

public class Student extends Person {
    private int id;
    private String studentId;
    private String group;
    private Program program;

    public Student(String lastName, String firstName, String middleName,
                   LocalDate birthDate, String gender, String phone, String email,
                   String studentId, String group, Program program) {
        super(lastName, firstName, middleName, birthDate, gender, phone, email);
        this.studentId = studentId;
        this.group = group;
        this.program = program;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getGroup() { return group; }
    public void setGroup(String group) { this.group = group; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }

    @Override
    public String toString() {
        return getFullName() + " (" + studentId + "), гр. " + group;
    }
}
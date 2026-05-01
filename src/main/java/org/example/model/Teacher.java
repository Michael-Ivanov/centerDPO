package org.example.model;

import java.time.LocalDate;

public class Teacher extends Person {
    private int id;
    private String teacherId;
    private String position;

    public Teacher(String lastName, String firstName, String middleName,
                   LocalDate birthDate, String gender, String phone, String email,
                   String teacherId, String position) {
        super(lastName, firstName, middleName, birthDate, gender, phone, email);
        this.teacherId = teacherId;
        this.position = position;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTeacherId() { return teacherId; }
    public void setTeacherId(String teacherId) { this.teacherId = teacherId; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    @Override
    public String toString() {
        return getFullName() + " (" + position + ")";
    }
}
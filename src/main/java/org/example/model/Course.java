package org.example.model;

public class Course {
    private int id;
    private String name;
    private Teacher teacher;
    private Program program;
    private int hours;

    public Course(String name, Teacher teacher, Program program, int hours) {
        this.name = name;
        this.teacher = teacher;
        this.program = program;
        this.hours = hours;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public Program getProgram() { return program; }
    public void setProgram(Program program) { this.program = program; }

    public int getHours() { return hours; }
    public void setHours(int hours) { this.hours = hours; }

    @Override
    public String toString() {
        String teacherName = (teacher != null) ? teacher.getFullName() : "не назначен";
        return name + " (" + hours + " ч.) — " + teacherName;
    }
}
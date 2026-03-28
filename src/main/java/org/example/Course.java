package org.example;

public class Course {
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
        return name + " (" + hours + " ч.) — " + teacher.getFullName();
    }
}

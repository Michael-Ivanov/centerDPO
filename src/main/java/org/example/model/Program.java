package org.example.model;

public class Program {
    private int id;
    private String code;
    private String name;
    private String description;
    private int duration;

    public Program(String code, String name, String description, int duration) {
        this.code = code;
        this.name = name;
        this.description = description;
        this.duration = duration;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getDuration() { return duration; }
    public void setDuration(int duration) { this.duration = duration; }

    @Override
    public String toString() {
        return code + " - " + name + " (" + duration + " мес.)";
    }
}
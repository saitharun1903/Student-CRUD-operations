package com.testing.basictesting;

public class Student {

    private int id;
    private String name;
    private String dept;

    public Student(int id, String name, String dept) {
        this.id = id;
        this.name = name;
        this.dept = dept;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDept() {
        return dept;
    }

    // ✅ REQUIRED SETTERS (THIS FIXES THE ERROR)
    public void setName(String name) {
        this.name = name;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }
}

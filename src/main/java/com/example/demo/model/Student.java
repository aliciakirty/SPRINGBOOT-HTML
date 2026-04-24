package com.example.demo.model;

public class Student {
    private String name;
    private String major;
    private int age;
    private String hobby;

    // Constructor
    public Student(String name, String major, int age, String hobby) {
        this.name = name;
        this.major = major;
        this.age = age;
        this.hobby = hobby;
    }

    // Getter & Setter
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getHobby() { return hobby; }
    public void setHobby(String hobby) { this.hobby = hobby;}

    // Custom Method
    public String getProfile() {
        return name + " is a " + major + " student.";
    }
}
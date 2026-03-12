package com.klu.spring_autowire_demo1;

public class Student {
    private int studentId;
    private String name;
    private int year;
    private Course course;
    private String email;
    private String phoneNumber;

    // Constructor Injection (Required by Task 2 & 4)
    public Student(int studentId, String name, int year) {
        this.studentId = studentId;
        this.name = name;
        this.year = year;
    }

    // Setter Injection (Required by Task 3 & 4)
    public void setCourse(Course course) {
        this.course = course;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    // Display method exactly as per manual
    public void display() {
        System.out.println("Student ID      : " + studentId);
        System.out.println("Student Name    : " + name);
        System.out.println("Academic Year   : " + year);
        System.out.println("Email           : " + email);
        System.out.println("Phone Number    : " + phoneNumber);
        System.out.println("Course          : " + course);
    }
}
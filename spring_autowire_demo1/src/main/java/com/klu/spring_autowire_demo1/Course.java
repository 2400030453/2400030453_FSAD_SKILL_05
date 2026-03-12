package com.klu.spring_autowire_demo1;

public class Course {
    private String courseName;
    private int duration;

    // Constructor Injection
    public Course(String courseName, int duration) {
        this.courseName = courseName;
        this.duration = duration;
    }

    @Override
    public String toString() {
        return courseName + " (" + duration + " months)";
    }
}
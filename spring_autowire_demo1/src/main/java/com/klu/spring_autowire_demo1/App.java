package com.klu.spring_autowire_demo1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        // Retrieve the bean by ID as per manual
        Student student = (Student) context.getBean("student");

        // This will now print the 6-line formatted output
        student.display();
    }
}
package com.spring.spring_setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        System.out.println("Project Started...\n");

        // 1. Load the Configuration
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

        // 2. Get the Bean
        Student student1 = (Student) context.getBean("student1");

        // 3. Print the result
        System.out.println(student1);
    }
}
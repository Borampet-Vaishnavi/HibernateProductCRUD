package com.training;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student student =
                new Student(102, "Borampet", "Data Science", 2);
        // Setter Injection
        student.setCourse("Machine Learning");
        student.setYear(3);

        return student;
    }
}


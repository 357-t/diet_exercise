package com.xslx.diet_exercise;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.xslx.diet_exercise.mapper")

public class DietExerciseApplication {

    public static void main(String[] args) {
        SpringApplication.run(DietExerciseApplication.class, args);
        System.out.println("=== Diet Exercise Application Started ===");
        System.out.println("=== Health Check: http://localhost:8080/health ===");
    }
}
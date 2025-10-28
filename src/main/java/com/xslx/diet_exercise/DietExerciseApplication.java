package com.xslx.diet_exercise;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.xslx.diet_exercise.mapper")  // 确保这行存在
public class DietExerciseApplication {
    public static void main(String[] args) {
        SpringApplication.run(DietExerciseApplication.class, args);
    }
}
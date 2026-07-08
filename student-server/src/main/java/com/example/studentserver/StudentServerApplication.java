package com.example.studentserver;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.studentserver.mapper")
public class StudentServerApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentServerApplication.class,args);
    }
}
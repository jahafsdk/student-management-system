package com.example.studentserver.entity;
import lombok.Data;

@Data
public class Student {
    private Integer id;
    private String name;
    private Integer age;
    private String major;
}
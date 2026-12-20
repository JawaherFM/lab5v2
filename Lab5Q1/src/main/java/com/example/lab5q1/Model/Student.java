package com.example.lab5q1.Model;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Student {

    private String name;
    private String id;
    private int age;
    private String degree;
    private double gpa;

}

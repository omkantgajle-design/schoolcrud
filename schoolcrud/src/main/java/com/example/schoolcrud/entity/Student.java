package com.example.schoolcrud.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    private String email;

    private String gender;

    // Class in which the student is studying
    private String studentClass;

    private String aadharNumber;

    private Integer rollNumber;

    // Default Constructor
    public Student() {
    }

    // Parameterized Constructor
    public Student(Integer id, String name, String email, String gender,
                   String studentClass, String aadharNumber, Integer rollNumber) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.gender = gender;
        this.studentClass = studentClass;
        this.aadharNumber = aadharNumber;
        this.rollNumber = rollNumber;
    }

    // Getters and Setters

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getStudentClass() {
        return studentClass;
    }

    public void setStudentClass(String studentClass) {
        this.studentClass = studentClass;
    }

    public String getAadharNumber() {
        return aadharNumber;
    }

    public void setAadharNumber(String aadharNumber) {
        this.aadharNumber = aadharNumber;
    }

    public Integer getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(Integer rollNumber) {
        this.rollNumber = rollNumber;
    }
}
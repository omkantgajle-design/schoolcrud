package com.example.schoolcrud.repository;

import com.example.schoolcrud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface studentRepository extends JpaRepository<Student, Integer> {

}
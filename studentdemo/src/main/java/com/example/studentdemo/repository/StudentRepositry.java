package com.example.studentdemo.repository;

import com.example.studentdemo.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepositry extends JpaRepository <StudentEntity , Long> {

}

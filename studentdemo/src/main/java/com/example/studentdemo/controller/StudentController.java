package com.example.studentdemo.controller;

import java.util.*;

import com.example.studentdemo.entity.StudentEntity;
import com.example.studentdemo.repository.StudentRepositry;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/students")

public class StudentController {
    private final StudentRepositry  studentRepositry;

    public StudentController(StudentRepositry studentRepositry)
    {
        this.studentRepositry = studentRepositry;
    }
    @GetMapping
    public List<StudentEntity> getAllStudents(){
        return studentRepositry.findAll();
    }

    @GetMapping("/{id}")
        public StudentEntity getStudendById (@PathVariable long id) {
        return  studentRepositry.findById(id).orElseThrow(()-> new RuntimeException("Invalid id"));
    }
    @PostMapping()
        public StudentEntity createStudent(@RequestBody StudentEntity request){
        return studentRepositry.save(request);
    }
    @PutMapping("/{id}")
    public StudentEntity updateStudent(@PathVariable Long id , @RequestBody StudentEntity updated)
    {
        StudentEntity current = studentRepositry.findById(id).orElseThrow(()-> new RuntimeException("Invalid id"));

        current.setName(updated.getName());
        current.setEmail(updated.getEmail());
        return studentRepositry.save(current);
    }
}

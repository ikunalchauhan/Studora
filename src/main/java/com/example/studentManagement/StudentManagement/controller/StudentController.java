package com.example.studentManagement.StudentManagement.controller;

import com.example.studentManagement.StudentManagement.entity.Student;
import com.example.studentManagement.StudentManagement.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/getAllRecords")
    public List<Student> getAllRecords(){
        return studentService.getAllRecords();
    }
}

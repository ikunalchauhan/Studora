package com.example.studentManagement.StudentManagement.controller;

import com.example.studentManagement.StudentManagement.dto.StudentDto;
import com.example.studentManagement.StudentManagement.entity.Student;
import com.example.studentManagement.StudentManagement.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/")
    public List<Student> getAllRecords(){
        return studentService.getAllRecords();
    }

    @PostMapping("/")
    public Student addRecord(@RequestBody StudentDto studentDto){
        return studentService.addRecord(studentDto);
    }
}

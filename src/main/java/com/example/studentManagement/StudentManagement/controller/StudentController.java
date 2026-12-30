package com.example.studentManagement.StudentManagement.controller;

import com.example.studentManagement.StudentManagement.dto.StudentDto;
import com.example.studentManagement.StudentManagement.entity.Student;
import com.example.studentManagement.StudentManagement.service.StudentService;
import org.springframework.http.ResponseEntity;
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
    public ResponseEntity<List<StudentDto>> getAllRecords(){
        return ResponseEntity.ok(studentService.getAllRecords());
    }

    @PostMapping("/")
    public ResponseEntity<Student> addRecord(@RequestBody StudentDto studentDto){
        return ResponseEntity.ok(studentService.addRecord(studentDto));
    }
}

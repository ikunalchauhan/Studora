package com.example.studentManagement.StudentManagement.service;

import com.example.studentManagement.StudentManagement.entity.Student;
import com.example.studentManagement.StudentManagement.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepo;

    public StudentService(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<Student> getAllRecords(){

        List<Student> records = studentRepo.findAll();
        return records;
    }
}

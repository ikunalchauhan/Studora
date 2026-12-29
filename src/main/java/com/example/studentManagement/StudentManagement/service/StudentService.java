package com.example.studentManagement.StudentManagement.service;

import com.example.studentManagement.StudentManagement.dto.StudentDto;
import com.example.studentManagement.StudentManagement.entity.Student;
import com.example.studentManagement.StudentManagement.mapper.StudentMapper;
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

    public Student addRecord(StudentDto studentDto){

        Student student = StudentMapper.toEntity(studentDto);

        Student savedRecord = studentRepo.save(student);

        return savedRecord;
    }
}

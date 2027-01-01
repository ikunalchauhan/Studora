package com.example.studentManagement.StudentManagement.service;

import com.example.studentManagement.StudentManagement.dto.StudentDto;
import com.example.studentManagement.StudentManagement.entity.Student;
import com.example.studentManagement.StudentManagement.exception.ResourceNotFoundException;
import com.example.studentManagement.StudentManagement.mapper.StudentMapper;
import com.example.studentManagement.StudentManagement.repository.StudentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository studentRepo;
    private final Logger logger = LoggerFactory.getLogger(StudentService.class);


    public StudentService(StudentRepository studentRepo) {
        this.studentRepo = studentRepo;
    }

    public List<StudentDto> getAllRecords(){
        List<Student> records = studentRepo.findAll();

        if(records.isEmpty())
            throw new ResourceNotFoundException("No Record Found");

        List<StudentDto> recordsDto = new ArrayList<>();

        for(int i=0; i<records.size(); i++){
            StudentDto record = StudentMapper.toDto(records.get(i));
            recordsDto.add(record);
        }

        return recordsDto;
    }

    public Student addRecord(StudentDto studentDto){
        if(studentDto == null)
            throw new ResourceNotFoundException("Record NOT FOUND");

        Student student = StudentMapper.toEntity(studentDto);
        student.setCreatedAt(Instant.now());
        student.setUpdatedAt(Instant.now());

        Student savedRecord = studentRepo.save(student);

        logger.info("Record SAVED - {}", StudentMapper.toDto(savedRecord));
        return savedRecord;
    }

    public List<StudentDto> addAllRecords(List<StudentDto> studentDtos){
        if(studentDtos.isEmpty())
            throw new ResourceNotFoundException("Record NOT FOUND");

        List<Student> students = studentDtos.stream()
                .map(StudentMapper::toEntity)
                .peek(student -> {
                    student.setCreatedAt(Instant.now());
                    student.setUpdatedAt(Instant.now());
                })
                .toList();

        List<Student> savedStudents = studentRepo.saveAll(students);

        logger.info("Total - {}, records SAVED SUCESSFULLY", savedStudents.size());

        return savedStudents.stream()
                .map(StudentMapper::toDto)
                .toList();
    }
}

package com.example.studentManagement.StudentManagement.repository;

import com.example.studentManagement.StudentManagement.entity.Student;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends MongoRepository<Student, String> {

}

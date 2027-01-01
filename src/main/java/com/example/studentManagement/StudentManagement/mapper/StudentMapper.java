
package com.example.studentManagement.StudentManagement.mapper;

import com.example.studentManagement.StudentManagement.dto.StudentDto;
import com.example.studentManagement.StudentManagement.entity.Student;

public final class StudentMapper {

    private StudentMapper() {
    }

    // Convert Student Entity to StudentDto
    public static StudentDto toDto(Student student) {

        if (student == null) {
            return null;
        }

        StudentDto studentDto = new StudentDto(
                student.getFirstname(),
                student.getLastname(),
                student.getEmail(),
                student.getPhone(),
                student.getGender(),
                student.getStatus(),
                student.getDateOfBirth(),
                student.getCreatedAt(),
                student.getUpdatedAt()
        );

        studentDto.setId(student.getId());

        return studentDto;
    }

    // Convert StudentDto to Student Entity
    public static Student toEntity(StudentDto studentDto) {

        if (studentDto == null) {
            return null;
        }

        return new Student(
                studentDto.getFirstname(),
                studentDto.getLastname(),
                studentDto.getEmail(),
                studentDto.getPhone(),
                studentDto.getGender(),
                studentDto.getStatus(),
                studentDto.getDateOfBirth(),
                studentDto.getCreatedAt(),
                studentDto.getUpdatedAt()
        );
    }
}

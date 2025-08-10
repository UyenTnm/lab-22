package com.uyentnm.lab22.service;

import com.uyentnm.lab22.dto.StudentDto;

import java.util.List;

public interface StudentService {
    StudentDto getStudentById(Long id);

    StudentDto createStudent(StudentDto dto);

    StudentDto updateStudent(Long id, StudentDto dto);

    void deleteStudent(Long id);

    List<StudentDto> getAllStudents();
}

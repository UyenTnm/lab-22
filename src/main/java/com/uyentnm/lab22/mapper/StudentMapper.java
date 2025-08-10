package com.uyentnm.lab22.mapper;

import org.mapstruct.Mapper;
import com.uyentnm.lab22.dto.StudentDto;
import com.uyentnm.lab22.entity.Student;

@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentDto toDto(Student student);

    Student toEntity(StudentDto dto);
}

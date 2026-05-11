package com.openclassrooms.etudiant.mapper;

import com.openclassrooms.etudiant.dto.StudentCreateDTO;
import com.openclassrooms.etudiant.dto.StudentResponseDTO;
import com.openclassrooms.etudiant.dto.StudentUpdateDTO;
import com.openclassrooms.etudiant.entities.Student;
import org.springframework.stereotype.Component;

@Component
public class StudentDtoMapper {

    public Student toEntity(StudentCreateDTO dto) {
        Student student = new Student();
        student.setFirstname(dto.getFirstname());
        student.setLastname(dto.getLastname());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
        return student;
    }

    public StudentResponseDTO toResponseDto(Student student) {
        StudentResponseDTO dto = new StudentResponseDTO();
        dto.setId(student.getId());
        dto.setFirstname(student.getFirstname());
        dto.setLastname(student.getLastname());
        dto.setEmail(student.getEmail());
        dto.setPhone(student.getPhone());
        return dto;
    }

    public void updateEntity(Student student, StudentUpdateDTO dto) {
        student.setFirstname(dto.getFirstname());
        student.setLastname(dto.getLastname());
        student.setEmail(dto.getEmail());
        student.setPhone(dto.getPhone());
    }
}

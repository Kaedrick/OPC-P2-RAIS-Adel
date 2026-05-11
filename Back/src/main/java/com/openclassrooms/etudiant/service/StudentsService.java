package com.openclassrooms.etudiant.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.openclassrooms.etudiant.dto.StudentCreateDTO;
import com.openclassrooms.etudiant.dto.StudentResponseDTO;
import com.openclassrooms.etudiant.dto.StudentUpdateDTO;
import com.openclassrooms.etudiant.entities.Student;
import com.openclassrooms.etudiant.mapper.StudentDtoMapper;
import com.openclassrooms.etudiant.repository.StudentRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class StudentsService {

    private final StudentRepository studentRepository;
    private final StudentDtoMapper studentDtoMapper;

    public StudentResponseDTO create(StudentCreateDTO dto) {
        Student student = studentDtoMapper.toEntity(dto);
        Student savedStudent = studentRepository.save(student);
        return studentDtoMapper.toResponseDto(savedStudent);
    }

    public List<StudentResponseDTO> findAll() {
        return studentRepository.findAll()
                .stream()
                .map(studentDtoMapper::toResponseDto)
                .toList();
    }

    public StudentResponseDTO findById(Long id) {
        Student student = getStudentById(id);
        return studentDtoMapper.toResponseDto(student);
    }

    public StudentResponseDTO update(Long id, StudentUpdateDTO dto) {
        Student student = getStudentById(id);
        studentDtoMapper.updateEntity(student, dto);
        Student updatedStudent = studentRepository.save(student);
        return studentDtoMapper.toResponseDto(updatedStudent);
    }

    public void delete(Long id) {
        Student student = getStudentById(id);
        studentRepository.delete(student);
    }

    private Student getStudentById(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Student with id " + id + " not found"));
    }
}
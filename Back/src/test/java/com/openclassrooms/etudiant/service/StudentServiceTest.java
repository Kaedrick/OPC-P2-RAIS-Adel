package com.openclassrooms.etudiant.service;

import com.openclassrooms.etudiant.dto.StudentCreateDTO;
import com.openclassrooms.etudiant.dto.StudentResponseDTO;
import com.openclassrooms.etudiant.dto.StudentUpdateDTO;
import com.openclassrooms.etudiant.entities.Student;
import com.openclassrooms.etudiant.mapper.StudentDtoMapper;
import com.openclassrooms.etudiant.repository.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    private StudentDtoMapper studentDtoMapper;

    private StudentService studentService;

    @BeforeEach
    void setUp() {
        studentDtoMapper = new StudentDtoMapper();
        studentService = new StudentService(studentRepository, studentDtoMapper);
    }

    @Test
    void create_shouldCreateStudent() {
        // Given
        StudentCreateDTO dto = new StudentCreateDTO();
        dto.setFirstname("Adel");
        dto.setLastname("Rais");
        dto.setEmail("adel.rais@example.com");
        dto.setPhone("0600000000");

        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> {
            Student studentToSave = invocation.getArgument(0);
            studentToSave.setId(1L);
            return studentToSave;
        });

        // When
        StudentResponseDTO result = studentService.create(dto);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getFirstname()).isEqualTo("Adel");
        assertThat(result.getLastname()).isEqualTo("Rais");
        assertThat(result.getEmail()).isEqualTo("adel.rais@example.com");
        assertThat(result.getPhone()).isEqualTo("0600000000");

        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void findAll_shouldReturnStudents() {
        // Given
        Student student1 = new Student();
        student1.setId(1L);
        student1.setFirstname("Adel");
        student1.setLastname("Rais");
        student1.setEmail("adel.rais@example.com");
        student1.setPhone("0600000000");

        Student student2 = new Student();
        student2.setId(2L);
        student2.setFirstname("John");
        student2.setLastname("Doe");
        student2.setEmail("john.doe@example.com");
        student2.setPhone("0611111111");

        when(studentRepository.findAll()).thenReturn(List.of(student1, student2));

        // When
        List<StudentResponseDTO> result = studentService.findAll();

        // Then
        assertThat(result).hasSize(2);
        assertThat(result.get(0).getFirstname()).isEqualTo("Adel");
        assertThat(result.get(1).getFirstname()).isEqualTo("John");

        verify(studentRepository).findAll();
    }

    @Test
    void findById_shouldReturnStudent() {
        // Given
        Student student = new Student();
        student.setId(1L);
        student.setFirstname("Adel");
        student.setLastname("Rais");
        student.setEmail("adel.rais@example.com");
        student.setPhone("0600000000");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        // When
        StudentResponseDTO result = studentService.findById(1L);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getFirstname()).isEqualTo("Adel");

        verify(studentRepository).findById(1L);
    }

    @Test
    void update_shouldUpdateStudent() {
        // Given
        Student existingStudent = new Student();
        existingStudent.setId(1L);
        existingStudent.setFirstname("Old");
        existingStudent.setLastname("Name");
        existingStudent.setEmail("old.email@example.com");
        existingStudent.setPhone("0600000000");

        StudentUpdateDTO dto = new StudentUpdateDTO();
        dto.setFirstname("New");
        dto.setLastname("Name");
        dto.setEmail("new.email@example.com");
        dto.setPhone("0611111111");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(existingStudent));
        when(studentRepository.save(any(Student.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // When
        StudentResponseDTO result = studentService.update(1L, dto);

        // Then
        assertThat(result).isNotNull();
        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getFirstname()).isEqualTo("New");
        assertThat(result.getLastname()).isEqualTo("Name");
        assertThat(result.getEmail()).isEqualTo("new.email@example.com");
        assertThat(result.getPhone()).isEqualTo("0611111111");

        verify(studentRepository).findById(1L);
        verify(studentRepository).save(existingStudent);
    }

    @Test
    void delete_shouldDeleteStudent() {
        // Given
        Student student = new Student();
        student.setId(1L);
        student.setFirstname("Adel");
        student.setLastname("Rais");
        student.setEmail("adel.rais@example.com");
        student.setPhone("0600000000");

        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        // When
        studentService.delete(1L);

        // Then
        verify(studentRepository).findById(1L);
        verify(studentRepository).delete(student);
    }
}
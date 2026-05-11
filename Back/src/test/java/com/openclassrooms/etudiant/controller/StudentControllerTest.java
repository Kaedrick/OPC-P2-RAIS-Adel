package com.openclassrooms.etudiant.controller;

import java.util.List;

import org.junit.jupiter.api.Test;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.openclassrooms.etudiant.configuration.security.CustomUserDetailService;
import com.openclassrooms.etudiant.dto.StudentCreateDTO;
import com.openclassrooms.etudiant.dto.StudentResponseDTO;
import com.openclassrooms.etudiant.dto.StudentUpdateDTO;
import com.openclassrooms.etudiant.service.JwtService;
import com.openclassrooms.etudiant.service.StudentsService;

@WebMvcTest(StudentController.class)
@AutoConfigureMockMvc(addFilters = false)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private StudentsService StudentsService;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private CustomUserDetailService customUserDetailService;

    @Test
    void create_shouldReturnCreatedStudent() throws Exception {
        StudentCreateDTO request = new StudentCreateDTO();
        request.setFirstname("Adel");
        request.setLastname("Rais");
        request.setEmail("adel.rais@example.com");
        request.setPhone("0600000000");

        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setFirstname("Adel");
        response.setLastname("Rais");
        response.setEmail("adel.rais@example.com");
        response.setPhone("0600000000");

        when(StudentsService.create(any(StudentCreateDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstname").value("Adel"))
                .andExpect(jsonPath("$.lastname").value("Rais"))
                .andExpect(jsonPath("$.email").value("adel.rais@example.com"))
                .andExpect(jsonPath("$.phone").value("0600000000"));

        verify(StudentsService).create(any(StudentCreateDTO.class));
    }

    @Test
    void findAll_shouldReturnStudents() throws Exception {
        StudentResponseDTO student1 = new StudentResponseDTO();
        student1.setId(1L);
        student1.setFirstname("Adel");
        student1.setLastname("Rais");
        student1.setEmail("adel.rais@example.com");
        student1.setPhone("0600000000");

        StudentResponseDTO student2 = new StudentResponseDTO();
        student2.setId(2L);
        student2.setFirstname("John");
        student2.setLastname("Doe");
        student2.setEmail("john.doe@example.com");
        student2.setPhone("0611111111");

        when(StudentsService.findAll()).thenReturn(List.of(student1, student2));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].firstname").value("Adel"))
                .andExpect(jsonPath("$[0].lastname").value("Rais"))
                .andExpect(jsonPath("$[0].email").value("adel.rais@example.com"))
                .andExpect(jsonPath("$[0].phone").value("0600000000"))
                .andExpect(jsonPath("$[1].id").value(2))
                .andExpect(jsonPath("$[1].firstname").value("John"))
                .andExpect(jsonPath("$[1].lastname").value("Doe"))
                .andExpect(jsonPath("$[1].email").value("john.doe@example.com"))
                .andExpect(jsonPath("$[1].phone").value("0611111111"));

        verify(StudentsService).findAll();
    }

    @Test
    void findById_shouldReturnStudent() throws Exception {
        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setFirstname("Adel");
        response.setLastname("Rais");
        response.setEmail("adel.rais@example.com");
        response.setPhone("0600000000");

        when(StudentsService.findById(1L)).thenReturn(response);

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstname").value("Adel"))
                .andExpect(jsonPath("$.lastname").value("Rais"))
                .andExpect(jsonPath("$.email").value("adel.rais@example.com"))
                .andExpect(jsonPath("$.phone").value("0600000000"));

        verify(StudentsService).findById(1L);
    }

    @Test
    void update_shouldReturnUpdatedStudent() throws Exception {
        StudentUpdateDTO request = new StudentUpdateDTO();
        request.setFirstname("Updated");
        request.setLastname("Student");
        request.setEmail("updated.student@example.com");
        request.setPhone("0622222222");

        StudentResponseDTO response = new StudentResponseDTO();
        response.setId(1L);
        response.setFirstname("Updated");
        response.setLastname("Student");
        response.setEmail("updated.student@example.com");
        response.setPhone("0622222222");

        when(StudentsService.update(eq(1L), any(StudentUpdateDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.firstname").value("Updated"))
                .andExpect(jsonPath("$.lastname").value("Student"))
                .andExpect(jsonPath("$.email").value("updated.student@example.com"))
                .andExpect(jsonPath("$.phone").value("0622222222"));

        verify(StudentsService).update(eq(1L), any(StudentUpdateDTO.class));
    }

    @Test
    void delete_shouldReturnNoContent() throws Exception {
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isNoContent());

        verify(StudentsService).delete(1L);
    }
}
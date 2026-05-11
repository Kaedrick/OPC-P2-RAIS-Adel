package com.openclassrooms.etudiant.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentResponseDTO {

    private Long id;

    private String firstname;

    private String lastname;

    private String email;

    private String phone;
}

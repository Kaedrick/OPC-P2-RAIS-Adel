package com.openclassrooms.etudiant.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    private JwtService jwtService;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
    }

    @Test
    void generateToken_shouldReturnToken() {
        // Given
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername("adel112")
                .password("encoded-password")
                .authorities("ROLE_USER")
                .build();

        // When
        String token = jwtService.generateToken(userDetails);

        // Then
        assertThat(token).isNotNull();
        assertThat(token).isNotBlank();
        assertThat(token.split("\\.")).hasSize(3);
    }

    @Test
    void extractUsername_shouldReturnUsernameFromToken() {
        // Given
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername("adel112")
                .password("encoded-password")
                .authorities("ROLE_USER")
                .build();

        String token = jwtService.generateToken(userDetails);

        // When
        String username = jwtService.extractUsername(token);

        // Then
        assertThat(username).isEqualTo("adel112");
    }

    @Test
    void isTokenValid_shouldReturnTrueForValidToken() {
        // Given
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername("adel112")
                .password("encoded-password")
                .authorities("ROLE_USER")
                .build();

        String token = jwtService.generateToken(userDetails);

        // When
        boolean result = jwtService.isTokenValid(token, userDetails);

        // Then
        assertThat(result).isTrue();
    }
}
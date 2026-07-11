package com.pokedex.pokedex_api.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtServiceTest {

    private static final String TEST_SECRET = "UOn+p0CN0pwT6w6zVBFJ19Ws8o+trl5tRrKPD6ARAsM=";

    private JwtService jwtService;
    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        ReflectionTestUtils.setField(jwtService, "secret", TEST_SECRET);
        ReflectionTestUtils.setField(jwtService, "expirationMs", 3_600_000L);

        userDetails = org.springframework.security.core.userdetails.User
                .withUsername("trainer@gmail.com")
                .password("hashed")
                .roles("TRAINER")
                .build();
    }

    @Test
    void generateToken_producesNonEmptyToken() {
        String token = jwtService.generateToken(userDetails);

        assertThat(token).isNotBlank();
        assertThat(token.split("\\.")).hasSize(3);
    }

    @Test
    void extractUsername_returnsCorrectSubject() {
        String token = jwtService.generateToken(userDetails);

        String username = jwtService.extractUsername(token);

        assertThat(username).isEqualTo("trainer@gmail.com");
    }

    @Test
    void isTokenValid_whenSameUserAndNotExpired_returnsTrue() {
        String token = jwtService.generateToken(userDetails);

        boolean valid = jwtService.isTokenValid(token, userDetails);

        assertThat(valid).isTrue();
    }

    @Test
    void isTokenValid_whenDifferentUser_returnsFalse() {
        String token = jwtService.generateToken(userDetails);
        UserDetails otherUser = org.springframework.security.core.userdetails.User
                .withUsername("otro@gmail.com")
                .password("hashed")
                .roles("TRAINER")
                .build();

        boolean valid = jwtService.isTokenValid(token, otherUser);

        assertThat(valid).isFalse();
    }

    @Test
    void isTokenValid_whenExpired_throwsExpiredJwtException() {
        ReflectionTestUtils.setField(jwtService, "expirationMs", -1000L);
        String expiredToken = jwtService.generateToken(userDetails);

        assertThrows(io.jsonwebtoken.ExpiredJwtException.class,
                () -> jwtService.isTokenValid(expiredToken, userDetails));
    }
}
package com.pokedex.pokedex_api.core.service.impl;

import com.pokedex.pokedex_api.controller.dto.request.LoginRequest;
import com.pokedex.pokedex_api.controller.dto.request.RegisterRequest;
import com.pokedex.pokedex_api.controller.dto.response.TokenResponse;
import com.pokedex.pokedex_api.core.exception.DuplicateResourceException;
import com.pokedex.pokedex_api.core.model.User;
import com.pokedex.pokedex_api.core.port.UserPersistencePort;
import com.pokedex.pokedex_api.security.JwtService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock private UserPersistencePort userPort;
    @Mock private PasswordEncoder passwordEncoder;
    @Mock private JwtService jwtService;
    @Mock private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    private RegisterRequest registerRequest;
    private User savedUser;

    @BeforeEach
    void setUp() {
        registerRequest = new RegisterRequest("trainer@gmail.com", "clave123", "Ash");
        savedUser = User.builder()
                .id(1L)
                .email("trainer@gmail.com")
                .password("hashed")
                .name("Ash")
                .role("TRAINER")
                .enabled(true)
                .build();
    }

    @Test
    void register_whenEmailNotExists_createsUserAndReturnsToken() {
        when(userPort.existsByEmail("trainer@gmail.com")).thenReturn(false);
        when(passwordEncoder.encode("clave123")).thenReturn("hashed");
        when(userPort.save(any(User.class))).thenReturn(savedUser);
        when(jwtService.generateToken(any(UserDetails.class))).thenReturn("fake-jwt-token");

        TokenResponse response = authService.register(registerRequest);

        assertThat(response.token()).isEqualTo("fake-jwt-token");
        assertThat(response.email()).isEqualTo("trainer@gmail.com");
        assertThat(response.role()).isEqualTo("TRAINER");
        verify(userPort).save(any(User.class));
    }

    @Test
    void register_whenEmailAlreadyExists_throwsDuplicateResourceException() {
        when(userPort.existsByEmail("trainer@gmail.com")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> authService.register(registerRequest));
        verify(userPort, never()).save(any());
    }

    @Test
    void login_whenValidCredentials_returnsToken() {
        LoginRequest loginRequest = new LoginRequest("trainer@gmail.com", "clave123");
        Authentication authentication = mock(Authentication.class);
        UserDetails userDetails = org.springframework.security.core.userdetails.User
                .withUsername("trainer@gmail.com")
                .password("hashed")
                .roles("TRAINER")
                .build();

        when(authenticationManager.authenticate(any())).thenReturn(authentication);
        when(authentication.getPrincipal()).thenReturn(userDetails);
        when(jwtService.generateToken(userDetails)).thenReturn("fake-jwt-token");
        when(userPort.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(savedUser));

        TokenResponse response = authService.login(loginRequest);

        assertThat(response.token()).isEqualTo("fake-jwt-token");
        assertThat(response.email()).isEqualTo("trainer@gmail.com");
    }
}
package com.pokedex.pokedex_api.security;

import com.pokedex.pokedex_api.persistence.entity.relational.UserEntity;
import com.pokedex.pokedex_api.persistence.repository.relational.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserDetailsServiceImplTest {

    @Mock private UserJpaRepository userRepository;

    @InjectMocks
    private UserDetailsServiceImpl userDetailsService;

    @Test
    void loadUserByUsername_whenExists_returnsUserDetailsWithRolePrefix() {
        UserEntity entity = UserEntity.builder()
                .email("trainer@gmail.com").password("hashed")
                .role("TRAINER").enabled(true)
                .build();
        when(userRepository.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(entity));

        UserDetails result = userDetailsService.loadUserByUsername("trainer@gmail.com");

        assertThat(result.getUsername()).isEqualTo("trainer@gmail.com");
        assertThat(result.getPassword()).isEqualTo("hashed");
        assertThat(result.isEnabled()).isTrue();
        assertThat(result.getAuthorities()).extracting("authority").containsExactly("ROLE_TRAINER");
    }

    @Test
    void loadUserByUsername_whenNotFound_throwsUsernameNotFoundException() {
        when(userRepository.findByEmail("noexiste@gmail.com")).thenReturn(Optional.empty());

        assertThrows(UsernameNotFoundException.class,
                () -> userDetailsService.loadUserByUsername("noexiste@gmail.com"));
    }
}
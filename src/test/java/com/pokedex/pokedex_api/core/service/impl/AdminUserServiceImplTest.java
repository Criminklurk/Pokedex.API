package com.pokedex.pokedex_api.core.service.impl;

import com.pokedex.pokedex_api.core.model.User;
import com.pokedex.pokedex_api.core.port.UserPersistencePort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AdminUserServiceImplTest {

    @Mock private UserPersistencePort userPort;

    @InjectMocks
    private AdminUserServiceImpl adminUserService;

    @Test
    void findAll_returnsAllUsers() {
        User trainer = User.builder().id(1L).email("trainer@gmail.com").role("TRAINER").build();
        User admin = User.builder().id(2L).email("admin@gmail.com").role("ADMIN").build();
        when(userPort.findAll()).thenReturn(List.of(trainer, admin));

        List<User> result = adminUserService.findAll();

        assertThat(result).hasSize(2);
        assertThat(result.get(1).getRole()).isEqualTo("ADMIN");
    }
}
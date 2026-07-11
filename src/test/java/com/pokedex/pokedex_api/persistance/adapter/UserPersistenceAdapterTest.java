package com.pokedex.pokedex_api.persistence.adapter;

import com.pokedex.pokedex_api.core.model.User;
import com.pokedex.pokedex_api.persistence.entity.relational.UserEntity;
import com.pokedex.pokedex_api.persistence.mapper.UserPersistenceMapper;
import com.pokedex.pokedex_api.persistence.repository.relational.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserPersistenceAdapterTest {

    @Mock private UserJpaRepository repository;
    @Mock private UserPersistenceMapper mapper;

    @InjectMocks
    private UserPersistenceAdapter adapter;

    @Test
    void findByEmail_whenExists_returnsMappedUser() {
        UserEntity entity = UserEntity.builder().id(1L).email("trainer@gmail.com").build();
        User domain = User.builder().id(1L).email("trainer@gmail.com").build();

        when(repository.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        Optional<User> result = adapter.findByEmail("trainer@gmail.com");

        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("trainer@gmail.com");
    }

    @Test
    void existsByEmail_delegatesToRepository() {
        when(repository.existsByEmail("trainer@gmail.com")).thenReturn(true);

        assertThat(adapter.existsByEmail("trainer@gmail.com")).isTrue();
    }

    @Test
    void save_mapsAndPersistsUser() {
        User domain = User.builder().email("trainer@gmail.com").name("Ash").role("TRAINER").build();
        UserEntity entity = UserEntity.builder().email("trainer@gmail.com").name("Ash").role("TRAINER").build();
        UserEntity saved = UserEntity.builder().id(1L).email("trainer@gmail.com").name("Ash").role("TRAINER").build();
        User savedDomain = User.builder().id(1L).email("trainer@gmail.com").name("Ash").role("TRAINER").build();

        when(mapper.toEntity(domain)).thenReturn(entity);
        when(repository.save(entity)).thenReturn(saved);
        when(mapper.toDomain(saved)).thenReturn(savedDomain);

        User result = adapter.save(domain);

        assertThat(result.getId()).isEqualTo(1L);
    }

    @Test
    void findAll_returnsMappedUserList() {
        UserEntity entity = UserEntity.builder().id(1L).email("trainer@gmail.com").build();
        User domain = User.builder().id(1L).email("trainer@gmail.com").build();

        when(repository.findAll()).thenReturn(List.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        List<User> result = adapter.findAll();

        assertThat(result).hasSize(1);
    }
}
package com.pokedex.pokedex_api.persistence.mapper;

import com.pokedex.pokedex_api.core.model.User;
import com.pokedex.pokedex_api.persistence.entity.relational.UserEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = UserPersistenceMapperImpl.class)
class UserPersistenceMapperTest {

    @Autowired
    private UserPersistenceMapper mapper;

    @Test
    void toDomain_mapsAllFields() {
        UserEntity entity = UserEntity.builder()
                .id(1L).email("trainer@gmail.com").password("hashed")
                .name("Ash").role("TRAINER").enabled(true)
                .build();

        User result = mapper.toDomain(entity);

        assertThat(result.getId()).isEqualTo(1L);
        assertThat(result.getEmail()).isEqualTo("trainer@gmail.com");
        assertThat(result.getName()).isEqualTo("Ash");
        assertThat(result.getRole()).isEqualTo("TRAINER");
        assertThat(result.getEnabled()).isTrue();
    }

    @Test
    void toEntity_mapsFieldsAndIgnoresTimestamps() {
        User domain = User.builder()
                .email("trainer@gmail.com").password("hashed")
                .name("Ash").role("TRAINER").enabled(true)
                .build();

        UserEntity result = mapper.toEntity(domain);

        assertThat(result.getEmail()).isEqualTo("trainer@gmail.com");
        assertThat(result.getName()).isEqualTo("Ash");
        assertThat(result.getRole()).isEqualTo("TRAINER");
    }
}
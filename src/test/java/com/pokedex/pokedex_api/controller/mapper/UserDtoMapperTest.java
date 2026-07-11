package com.pokedex.pokedex_api.controller.mapper;

import com.pokedex.pokedex_api.controller.dto.response.UserResponse;
import com.pokedex.pokedex_api.core.model.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = UserDtoMapperImpl.class)
class UserDtoMapperTest {

    @Autowired
    private UserDtoMapper mapper;

    @Test
    void toResponse_mapsAllFields() {
        User user = User.builder()
                .id(1L).email("trainer@gmail.com").name("Ash")
                .role("TRAINER").enabled(true)
                .build();

        UserResponse result = mapper.toResponse(user);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.email()).isEqualTo("trainer@gmail.com");
        assertThat(result.name()).isEqualTo("Ash");
        assertThat(result.role()).isEqualTo("TRAINER");
        assertThat(result.enabled()).isTrue();
    }
}
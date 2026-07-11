package com.pokedex.pokedex_api.controller.mapper;

import com.pokedex.pokedex_api.controller.dto.request.PokemonRequest;
import com.pokedex.pokedex_api.controller.dto.request.PokemonStatsRequest;
import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonStats;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = PokemonDtoMapperImpl.class)
class PokemonDtoMapperTest {

    @Autowired
    private PokemonDtoMapper mapper;

    @Test
    void toResponse_mapsAllFields() {
        PokemonStats stats = PokemonStats.builder()
                .hp(35).attack(55).defense(40)
                .specialAttack(50).specialDefense(50).speed(90)
                .build();
        Pokemon pokemon = Pokemon.builder()
                .id(1L).nationalNumber(25).name("Pikachu")
                .types(List.of("Electrico")).region("Kanto")
                .generation(1).hasMega(false).stats(stats)
                .build();

        PokemonResponse result = mapper.toResponse(pokemon);

        assertThat(result.name()).isEqualTo("Pikachu");
        assertThat(result.region()).isEqualTo("Kanto");
        assertThat(result.stats().specialAttack()).isEqualTo(50);
    }

    @Test
    void toDomain_mapsRequestAndForcesHasMegaFalse() {
        PokemonStatsRequest statsRequest = new PokemonStatsRequest(35, 55, 40, 50, 50, 90);
        PokemonRequest request = new PokemonRequest(
                25, "Pikachu", "http://img.png", List.of("Electrico"), 1L, 1, statsRequest);

        Pokemon result = mapper.toDomain(request);

        assertThat(result.getId()).isNull();
        assertThat(result.getName()).isEqualTo("Pikachu");
        assertThat(result.getHasMega()).isFalse();
        assertThat(result.getRegion()).isNull();
        assertThat(result.getStats().getHp()).isEqualTo(35);
    }

    @Test
    void toDomain_whenStatsNull_returnsNullStats() {
        PokemonRequest request = new PokemonRequest(
                25, "Pikachu", "http://img.png", List.of("Electrico"), 1L, 1, null);

        Pokemon result = mapper.toDomain(request);

        assertThat(result.getStats()).isNull();
    }
}
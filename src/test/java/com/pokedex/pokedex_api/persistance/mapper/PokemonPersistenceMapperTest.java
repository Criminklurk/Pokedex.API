package com.pokedex.pokedex_api.persistence.mapper;

import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.persistence.entity.relational.PokemonEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.PokemonStatsEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.RegionEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.TypeEntity;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(classes = PokemonPersistenceMapperImpl.class)
class PokemonPersistenceMapperTest {

    @Autowired
    private PokemonPersistenceMapper mapper;

    @Test
    void toDomain_mapsRegionNameTypesAndStats() {
        RegionEntity region = RegionEntity.builder().id(1L).name("Kanto").build();
        TypeEntity electrico = TypeEntity.builder().id(1L).name("Electrico").build();
        PokemonStatsEntity stats = PokemonStatsEntity.builder()
                .hp(35).attack(55).defense(40)
                .specialAttack(50).specialDefense(50).speed(90)
                .build();
        PokemonEntity entity = PokemonEntity.builder()
                .id(1L).nationalNumber(25).name("Pikachu")
                .region(region).types(List.of(electrico)).stats(stats)
                .generation(1).hasMega(false)
                .build();

        Pokemon result = mapper.toDomain(entity);

        assertThat(result.getName()).isEqualTo("Pikachu");
        assertThat(result.getRegion()).isEqualTo("Kanto");
        assertThat(result.getTypes()).containsExactly("Electrico");
        assertThat(result.getStats().getHp()).isEqualTo(35);
        assertThat(result.getStats().getSpeed()).isEqualTo(90);
    }

    @Test
    void toDomain_whenStatsNull_returnsNullStats() {
        PokemonEntity entity = PokemonEntity.builder()
                .id(1L).name("Pikachu").types(List.of())
                .build();

        Pokemon result = mapper.toDomain(entity);

        assertThat(result.getStats()).isNull();
        assertThat(result.getTypes()).isEmpty();
    }

    @Test
    void toEntity_mapsBasicFieldsAndIgnoresRelations() {
        Pokemon pokemon = Pokemon.builder()
                .nationalNumber(25).name("Pikachu").generation(1).hasMega(false)
                .build();

        PokemonEntity result = mapper.toEntity(pokemon);

        assertThat(result.getName()).isEqualTo("Pikachu");
        assertThat(result.getNationalNumber()).isEqualTo(25);
        assertThat(result.getRegion()).isNull();
        assertThat(result.getStats()).isNull();
    }
}
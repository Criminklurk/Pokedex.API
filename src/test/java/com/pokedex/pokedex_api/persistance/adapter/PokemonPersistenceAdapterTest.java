package com.pokedex.pokedex_api.persistence.adapter;

import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonFilter;
import com.pokedex.pokedex_api.persistence.entity.relational.PokemonEntity;
import com.pokedex.pokedex_api.persistence.mapper.PokemonPersistenceMapper;
import com.pokedex.pokedex_api.persistence.repository.relational.PokemonJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PokemonPersistenceAdapterTest {

    @Mock private PokemonJpaRepository repository;
    @Mock private PokemonPersistenceMapper mapper;

    @InjectMocks
    private PokemonPersistenceAdapter adapter;

    @Test
    void findById_whenExists_returnsMappedPokemon() {
        PokemonEntity entity = PokemonEntity.builder().id(1L).name("Pikachu").build();
        Pokemon domain = Pokemon.builder().id(1L).name("Pikachu").build();

        when(repository.findById(1L)).thenReturn(Optional.of(entity));
        when(mapper.toDomain(entity)).thenReturn(domain);

        Optional<Pokemon> result = adapter.findById(1L);

        assertThat(result).isPresent();
        assertThat(result.get().getName()).isEqualTo("Pikachu");
    }

    @Test
    void findById_whenNotExists_returnsEmpty() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        Optional<Pokemon> result = adapter.findById(99L);

        assertThat(result).isEmpty();
    }

    @Test
    void existsById_delegatesToRepository() {
        when(repository.existsById(1L)).thenReturn(true);

        assertThat(adapter.existsById(1L)).isTrue();
    }

    @Test
    void existsByNationalNumber_delegatesToRepository() {
        when(repository.existsByNationalNumber(25)).thenReturn(true);

        assertThat(adapter.existsByNationalNumber(25)).isTrue();
    }

    @Test
    void search_delegatesToRepositoryWithFilterFields() {
        PokemonFilter filter = PokemonFilter.builder()
                .name("Pika").regionId(1L).type("Electrico")
                .generation(1).hasMega(false).minTotal(200).maxTotal(400)
                .build();
        Pageable pageable = PageRequest.of(0, 20);
        PokemonEntity entity = PokemonEntity.builder().id(1L).name("Pikachu").build();
        Pokemon domain = Pokemon.builder().id(1L).name("Pikachu").build();
        Page<PokemonEntity> entityPage = new PageImpl<>(List.of(entity));

        when(repository.search("Pika", 1L, "Electrico", 1, false, 200, 400, pageable))
                .thenReturn(entityPage);
        when(mapper.toDomain(entity)).thenReturn(domain);

        Page<Pokemon> result = adapter.search(filter, pageable);

        assertThat(result.getContent()).hasSize(1);
        assertThat(result.getContent().get(0).getName()).isEqualTo("Pikachu");
    }
}
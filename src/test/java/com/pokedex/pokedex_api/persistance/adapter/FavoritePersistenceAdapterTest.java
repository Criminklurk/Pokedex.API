package com.pokedex.pokedex_api.persistence.adapter;

import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.persistence.entity.relational.FavoriteEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.PokemonEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.UserEntity;
import com.pokedex.pokedex_api.persistence.mapper.PokemonPersistenceMapper;
import com.pokedex.pokedex_api.persistence.repository.relational.FavoriteJpaRepository;
import com.pokedex.pokedex_api.persistence.repository.relational.PokemonJpaRepository;
import com.pokedex.pokedex_api.persistence.repository.relational.UserJpaRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FavoritePersistenceAdapterTest {

    @Mock private FavoriteJpaRepository repository;
    @Mock private UserJpaRepository userJpaRepository;
    @Mock private PokemonJpaRepository pokemonJpaRepository;
    @Mock private PokemonPersistenceMapper pokemonMapper;

    @InjectMocks
    private FavoritePersistenceAdapter adapter;

    @Test
    void exists_delegatesToRepository() {
        when(repository.existsByUserIdAndPokemonId(1L, 1L)).thenReturn(true);

        assertThat(adapter.exists(1L, 1L)).isTrue();
    }

    @Test
    void save_buildsFavoriteWithReferences() {
        UserEntity userRef = UserEntity.builder().id(1L).build();
        PokemonEntity pokemonRef = PokemonEntity.builder().id(1L).build();

        when(userJpaRepository.getReferenceById(1L)).thenReturn(userRef);
        when(pokemonJpaRepository.getReferenceById(1L)).thenReturn(pokemonRef);

        adapter.save(1L, 1L);

        verify(repository).save(any(FavoriteEntity.class));
    }

    @Test
    void delete_delegatesToRepository() {
        adapter.delete(1L, 1L);

        verify(repository).deleteByUserIdAndPokemonId(1L, 1L);
    }

    @Test
    void findByUserId_returnsMappedPokemonList() {
        PokemonEntity pokemonEntity = PokemonEntity.builder().id(1L).name("Pikachu").build();
        FavoriteEntity favorite = FavoriteEntity.builder().id(1L).pokemon(pokemonEntity).build();
        Pokemon pikachu = Pokemon.builder().id(1L).name("Pikachu").build();

        when(repository.findByUserId(1L)).thenReturn(List.of(favorite));
        when(pokemonMapper.toDomain(pokemonEntity)).thenReturn(pikachu);

        List<Pokemon> result = adapter.findByUserId(1L);

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Pikachu");
    }
}
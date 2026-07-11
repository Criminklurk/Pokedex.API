package com.pokedex.pokedex_api.core.service.impl;

import com.pokedex.pokedex_api.core.exception.DuplicateResourceException;
import com.pokedex.pokedex_api.core.exception.ResourceNotFoundException;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.User;
import com.pokedex.pokedex_api.core.port.FavoritePersistencePort;
import com.pokedex.pokedex_api.core.port.PokemonPersistencePort;
import com.pokedex.pokedex_api.core.port.UserPersistencePort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FavoriteServiceImplTest {

    @Mock private FavoritePersistencePort favoritePort;
    @Mock private UserPersistencePort userPort;
    @Mock private PokemonPersistencePort pokemonPort;

    @InjectMocks
    private FavoriteServiceImpl favoriteService;

    private User trainer;

    @BeforeEach
    void setUp() {
        trainer = User.builder().id(1L).email("trainer@gmail.com").role("TRAINER").build();
    }

    @Test
    void addFavorite_whenValid_savesFavorite() {
        when(userPort.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(trainer));
        when(pokemonPort.existsById(1L)).thenReturn(true);
        when(favoritePort.exists(1L, 1L)).thenReturn(false);

        favoriteService.addFavorite("trainer@gmail.com", 1L);

        verify(favoritePort).save(1L, 1L);
    }

    @Test
    void addFavorite_whenPokemonNotFound_throwsResourceNotFoundException() {
        when(userPort.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(trainer));
        when(pokemonPort.existsById(99L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class,
                () -> favoriteService.addFavorite("trainer@gmail.com", 99L));
        verify(favoritePort, never()).save(any(), any());
    }

    @Test
    void addFavorite_whenAlreadyFavorite_throwsDuplicateResourceException() {
        when(userPort.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(trainer));
        when(pokemonPort.existsById(1L)).thenReturn(true);
        when(favoritePort.exists(1L, 1L)).thenReturn(true);

        assertThrows(DuplicateResourceException.class,
                () -> favoriteService.addFavorite("trainer@gmail.com", 1L));
        verify(favoritePort, never()).save(any(), any());
    }

    @Test
    void getFavorites_returnsListOfPokemon() {
        Pokemon pikachu = Pokemon.builder().id(1L).name("Pikachu").build();
        when(userPort.findByEmail("trainer@gmail.com")).thenReturn(Optional.of(trainer));
        when(favoritePort.findByUserId(1L)).thenReturn(List.of(pikachu));

        List<Pokemon> result = favoriteService.getFavorites("trainer@gmail.com");

        assertThat(result).hasSize(1);
        assertThat(result.get(0).getName()).isEqualTo("Pikachu");
    }
}
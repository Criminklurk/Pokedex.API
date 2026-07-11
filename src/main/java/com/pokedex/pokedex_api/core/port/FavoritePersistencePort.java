package com.pokedex.pokedex_api.core.port;

import com.pokedex.pokedex_api.core.model.Pokemon;

import java.util.List;

public interface FavoritePersistencePort {
    boolean exists(Long userId, Long pokemonId);
    void save(Long userId, Long pokemonId);
    void delete(Long userId, Long pokemonId);
    List<Pokemon> findByUserId(Long userId);
}
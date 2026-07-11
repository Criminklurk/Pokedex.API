package com.pokedex.pokedex_api.core.service.interfaces;

import com.pokedex.pokedex_api.core.model.Pokemon;

import java.util.List;

public interface FavoriteService {
    void addFavorite(String userEmail, Long pokemonId);
    void removeFavorite(String userEmail, Long pokemonId);
    List<Pokemon> getFavorites(String userEmail);
}
package com.pokedex.pokedex_api.core.service.impl;

import com.pokedex.pokedex_api.core.exception.DuplicateResourceException;
import com.pokedex.pokedex_api.core.exception.ResourceNotFoundException;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.port.FavoritePersistencePort;
import com.pokedex.pokedex_api.core.port.PokemonPersistencePort;
import com.pokedex.pokedex_api.core.port.UserPersistencePort;
import com.pokedex.pokedex_api.core.service.interfaces.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FavoriteServiceImpl implements FavoriteService {

    private final FavoritePersistencePort favoritePort;
    private final UserPersistencePort userPort;
    private final PokemonPersistencePort pokemonPort;

    @Override
    @Transactional
    public void addFavorite(String userEmail, Long pokemonId) {
        Long userId = resolveUserId(userEmail);

        if (!pokemonPort.existsById(pokemonId)) {
            throw new ResourceNotFoundException("Pokemon", "id", pokemonId);
        }
        if (favoritePort.exists(userId, pokemonId)) {
            throw new DuplicateResourceException("Favorite", "pokemonId", pokemonId);
        }
        favoritePort.save(userId, pokemonId);
    }

    @Override
    @Transactional
    public void removeFavorite(String userEmail, Long pokemonId) {
        Long userId = resolveUserId(userEmail);
        favoritePort.delete(userId, pokemonId);
    }

    @Override
    public List<Pokemon> getFavorites(String userEmail) {
        Long userId = resolveUserId(userEmail);
        return favoritePort.findByUserId(userId);
    }

    private Long resolveUserId(String email) {
        return userPort.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User", "email", email))
                .getId();
    }
}
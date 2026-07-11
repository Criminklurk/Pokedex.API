package com.pokedex.pokedex_api.controller.impl;

import com.pokedex.pokedex_api.controller.api.FavoriteApi;
import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import com.pokedex.pokedex_api.controller.mapper.PokemonDtoMapper;
import com.pokedex.pokedex_api.core.service.interfaces.FavoriteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class FavoriteController implements FavoriteApi {

    private final FavoriteService favoriteService;
    private final PokemonDtoMapper pokemonMapper;

    @Override
    public ResponseEntity<Void> addFavorite(Long pokemonId, Authentication authentication) {
        favoriteService.addFavorite(authentication.getName(), pokemonId);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @Override
    public ResponseEntity<Void> removeFavorite(Long pokemonId, Authentication authentication) {
        favoriteService.removeFavorite(authentication.getName(), pokemonId);
        return ResponseEntity.noContent().build();
    }

    @Override
    public ResponseEntity<List<PokemonResponse>> getFavorites(Authentication authentication) {
        List<PokemonResponse> favorites = favoriteService.getFavorites(authentication.getName())
                .stream().map(pokemonMapper::toResponse).toList();
        return ResponseEntity.ok(favorites);
    }
}
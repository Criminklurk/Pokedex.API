package com.pokedex.pokedex_api.controller.api;

import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Favoritos", description = "Gestión de Pokémon favoritos del entrenador")
@RequestMapping("/v1/favorites")
public interface FavoriteApi {

    @Operation(summary = "Agregar Pokémon a favoritos")
    @SecurityRequirement(name = "Bearer Authentication")
    @PostMapping("/{pokemonId}")
    ResponseEntity<Void> addFavorite(@PathVariable Long pokemonId,
                                      @Parameter(hidden = true) Authentication authentication);

    @Operation(summary = "Quitar Pokémon de favoritos")
    @SecurityRequirement(name = "Bearer Authentication")
    @DeleteMapping("/{pokemonId}")
    ResponseEntity<Void> removeFavorite(@PathVariable Long pokemonId,
                                         @Parameter(hidden = true) Authentication authentication);

    @Operation(summary = "Ver mis Pokémon favoritos")
    @SecurityRequirement(name = "Bearer Authentication")
    @GetMapping
    ResponseEntity<List<PokemonResponse>> getFavorites(@Parameter(hidden = true) Authentication authentication);
}
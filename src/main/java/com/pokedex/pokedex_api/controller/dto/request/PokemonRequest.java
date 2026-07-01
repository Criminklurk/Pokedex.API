package com.pokedex.pokedex_api.controller.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record PokemonRequest(
    @NotNull(message = "El número nacional es obligatorio")
    @Min(value = 1, message = "El número debe ser mayor a 0")
    Integer nationalNumber,

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre no puede exceder 100 caracteres")
    String name,

    @NotBlank
    String imageUrl,

    @NotEmpty(message = "Debe tener al menos un tipo")
    @Size(max = 2, message = "Un Pokémon puede tener máximo 2 tipos")
    List<String> types,

    @NotNull
    Long regionId,

    @NotNull
    @Min(1)
    Integer generation,

    @Valid
    @NotNull
    PokemonStatsRequest stats
) {}

public record PokemonStatsRequest(
    @Min(1) Integer hp,
    @Min(1) Integer attack,
    @Min(1) Integer defense,
    @Min(1) Integer specialAttack,
    @Min(1) Integer specialDefense,
    @Min(1) Integer speed
) {}
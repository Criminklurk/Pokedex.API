package com.pokedex.pokedex_api.controller.dto.request;

import jakarta.validation.constraints.Min;

public record PokemonStatsRequest(
    @Min(1) Integer hp,
    @Min(1) Integer attack,
    @Min(1) Integer defense,
    @Min(1) Integer specialAttack,
    @Min(1) Integer specialDefense,
    @Min(1) Integer speed
) {}
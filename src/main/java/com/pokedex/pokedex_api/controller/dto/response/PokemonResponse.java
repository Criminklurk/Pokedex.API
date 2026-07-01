package com.pokedex.pokedex_api.controller.dto.response;

import java.util.List;

public record PokemonResponse(
    Long id,
    Integer nationalNumber,
    String name,
    String imageUrl,
    List<String> types,
    String region,
    Integer generation,
    Boolean hasMega,
    PokemonStatsResponse stats
) {}

public record PokemonStatsResponse(
    Integer hp,
    Integer attack,
    Integer defense,
    Integer specialAttack,
    Integer specialDefense,
    Integer speed,
    Integer total
) {}
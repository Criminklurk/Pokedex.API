package com.pokedex.pokedex_api.core.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class PokemonFilter {
    String name;
    Long regionId;
    String type;
    Integer generation;
    Boolean hasMega;
    Integer minTotal;
    Integer maxTotal;
}
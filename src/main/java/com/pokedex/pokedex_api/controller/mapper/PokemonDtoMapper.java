package com.pokedex.pokedex_api.controller.mapper;

import com.pokedex.pokedex_api.controller.dto.request.PokemonRequest;
import com.pokedex.pokedex_api.controller.dto.request.PokemonStatsRequest;
import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import com.pokedex.pokedex_api.controller.dto.response.PokemonStatsResponse;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonStats;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.List;

@Mapper(componentModel = "spring")
public interface PokemonDtoMapper {

    @Mapping(source = "stats.specialAttack", target = "stats.specialAttack")
    PokemonResponse toResponse(Pokemon pokemon);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "hasMega", constant = "false")
    @Mapping(source = "stats", target = "stats", qualifiedByName = "toStatsDomain")
    @Mapping(target = "region", ignore = true)
    Pokemon toDomain(PokemonRequest request);

    @Named("toStatsDomain")
    default PokemonStats toStatsDomain(PokemonStatsRequest statsRequest) {
        if (statsRequest == null) return null;
        return PokemonStats.builder()
            .hp(statsRequest.hp())
            .attack(statsRequest.attack())
            .defense(statsRequest.defense())
            .specialAttack(statsRequest.specialAttack())
            .specialDefense(statsRequest.specialDefense())
            .speed(statsRequest.speed())
            .build();
    }

    List<PokemonResponse> toResponseList(List<Pokemon> pokemons);
}
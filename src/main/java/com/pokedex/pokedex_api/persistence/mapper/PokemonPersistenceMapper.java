package com.pokedex.pokedex_api.persistence.mapper;

import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonStats;
import com.pokedex.pokedex_api.persistence.entity.relational.PokemonEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.PokemonStatsEntity;
import com.pokedex.pokedex_api.persistence.entity.relational.TypeEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface PokemonPersistenceMapper {

    @Mapping(source = "region.name", target = "region")
    @Mapping(source = "types", target = "types", qualifiedByName = "typesToNames")
    @Mapping(source = "stats", target = "stats", qualifiedByName = "statsToDomain")
    Pokemon toDomain(PokemonEntity entity);

    @Mapping(target = "region", ignore = true)
    @Mapping(target = "types", ignore = true)
    @Mapping(target = "stats", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    PokemonEntity toEntity(Pokemon pokemon);

    @Named("typesToNames")
    default List<String> typesToNames(List<TypeEntity> types) {
        if (types == null) return List.of();
        return types.stream()
            .map(TypeEntity::getName)
            .collect(Collectors.toList());
    }

    @Named("statsToDomain")
    default PokemonStats statsToDomain(PokemonStatsEntity statsEntity) {
        if (statsEntity == null) return null;
        return PokemonStats.builder()
            .hp(statsEntity.getHp())
            .attack(statsEntity.getAttack())
            .defense(statsEntity.getDefense())
            .specialAttack(statsEntity.getSpecialAttack())
            .specialDefense(statsEntity.getSpecialDefense())
            .speed(statsEntity.getSpeed())
            .build();
    }
}
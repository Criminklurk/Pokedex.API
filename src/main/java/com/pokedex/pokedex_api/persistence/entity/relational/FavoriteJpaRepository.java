package com.pokedex.pokedex_api.persistence.repository.relational;

import com.pokedex.pokedex_api.persistence.entity.relational.FavoriteEntity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FavoriteJpaRepository extends JpaRepository<FavoriteEntity, Long> {

    boolean existsByUserIdAndPokemonId(Long userId, Long pokemonId);

    void deleteByUserIdAndPokemonId(Long userId, Long pokemonId);

    @EntityGraph(attributePaths = {"pokemon", "pokemon.types", "pokemon.stats", "pokemon.region"})
    List<FavoriteEntity> findByUserId(Long userId);
}
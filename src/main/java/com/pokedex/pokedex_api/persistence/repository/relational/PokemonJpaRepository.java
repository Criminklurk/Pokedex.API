package com.pokedex.pokedex_api.persistence.repository.relational;

import com.pokedex.pokedex_api.persistence.entity.relational.PokemonEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PokemonJpaRepository extends JpaRepository<PokemonEntity, Long> {

    @EntityGraph(attributePaths = {"types", "stats", "region"})
    Optional<PokemonEntity> findById(Long id);

    @EntityGraph(attributePaths = {"types"})
    @Query("SELECT p FROM PokemonEntity p")
    Page<PokemonEntity> findAllWithTypes(Pageable pageable);

    @EntityGraph(attributePaths = {"types", "stats", "region"})
    Optional<PokemonEntity> findByNationalNumber(Integer nationalNumber);

    boolean existsByNationalNumber(Integer nationalNumber);
}
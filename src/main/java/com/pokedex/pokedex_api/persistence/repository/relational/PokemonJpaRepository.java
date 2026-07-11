package com.pokedex.pokedex_api.persistence.repository.relational;

import com.pokedex.pokedex_api.persistence.entity.relational.PokemonEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PokemonJpaRepository extends JpaRepository<PokemonEntity, Long> {

    @EntityGraph(attributePaths = {"types", "stats", "region"})
    Optional<PokemonEntity> findById(Long id);

    @EntityGraph(attributePaths = {"types", "stats", "region"})
    @Query("SELECT p FROM PokemonEntity p")
    Page<PokemonEntity> findAllWithTypes(Pageable pageable);

    @EntityGraph(attributePaths = {"types", "stats", "region"})
    @Query("""
        SELECT p FROM PokemonEntity p
        WHERE (:name IS NULL OR LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')))
          AND (:regionId IS NULL OR p.region.id = :regionId)
          AND (:generation IS NULL OR p.generation = :generation)
          AND (:hasMega IS NULL OR p.hasMega = :hasMega)
          AND (:minTotal IS NULL OR p.stats.total >= :minTotal)
          AND (:maxTotal IS NULL OR p.stats.total <= :maxTotal)
          AND (:type IS NULL OR EXISTS (
                SELECT 1 FROM PokemonEntity p2 JOIN p2.types t2
                WHERE p2 = p AND LOWER(t2.name) = LOWER(:type)))
        """)
    Page<PokemonEntity> search(@Param("name") String name,
                                @Param("regionId") Long regionId,
                                @Param("type") String type,
                                @Param("generation") Integer generation,
                                @Param("hasMega") Boolean hasMega,
                                @Param("minTotal") Integer minTotal,
                                @Param("maxTotal") Integer maxTotal,
                                Pageable pageable);

    @EntityGraph(attributePaths = {"types", "stats", "region"})
    Optional<PokemonEntity> findByNationalNumber(Integer nationalNumber);

    boolean existsByNationalNumber(Integer nationalNumber);
}
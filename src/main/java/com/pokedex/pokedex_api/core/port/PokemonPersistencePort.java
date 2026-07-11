package com.pokedex.pokedex_api.core.port;

import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonFilter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

public interface PokemonPersistencePort {
    Optional<Pokemon> findById(Long id);
    Page<Pokemon> findAll(Pageable pageable);
    Page<Pokemon> search(PokemonFilter filter, Pageable pageable);
    boolean existsById(Long id);
    boolean existsByNationalNumber(Integer number);
    Pokemon save(Pokemon pokemon);
    void deleteById(Long id);
}
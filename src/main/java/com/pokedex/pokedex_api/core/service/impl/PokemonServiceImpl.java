package com.pokedex.pokedex_api.core.service.impl;

import com.pokedex.pokedex_api.core.exception.DuplicateResourceException;
import com.pokedex.pokedex_api.core.exception.ResourceNotFoundException;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonFilter;
import com.pokedex.pokedex_api.core.port.PokemonPersistencePort;
import com.pokedex.pokedex_api.core.service.interfaces.PokemonService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PokemonServiceImpl implements PokemonService {

    private final PokemonPersistencePort pokemonPort;

    @Override
    public Page<Pokemon> findAll(Pageable pageable) {
        return pokemonPort.findAll(pageable);
    }

    @Override
    public Page<Pokemon> search(PokemonFilter filter, Pageable pageable) {
        return pokemonPort.search(filter, pageable);
    }

    @Override
    public Pokemon findById(Long id) {
        return pokemonPort.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Pokemon", "id", id));
    }

    @Override
    @Transactional
    public Pokemon create(Pokemon pokemon) {
        if (pokemonPort.existsByNationalNumber(pokemon.getNationalNumber())) {
            throw new DuplicateResourceException("Pokemon", "nationalNumber", pokemon.getNationalNumber());
        }
        return pokemonPort.save(pokemon);
    }

    @Override
    @Transactional
    public Pokemon update(Long id, Pokemon pokemon) {
        findById(id);
        Pokemon updatedPokemon = pokemon.toBuilder().id(id).build();
        return pokemonPort.save(updatedPokemon);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        findById(id);
        pokemonPort.deleteById(id);
    }
}
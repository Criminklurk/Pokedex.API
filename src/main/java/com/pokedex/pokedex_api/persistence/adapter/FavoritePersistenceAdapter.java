package com.pokedex.pokedex_api.persistence.adapter;

import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.port.FavoritePersistencePort;
import com.pokedex.pokedex_api.persistence.entity.relational.FavoriteEntity;
import com.pokedex.pokedex_api.persistence.mapper.PokemonPersistenceMapper;
import com.pokedex.pokedex_api.persistence.repository.relational.FavoriteJpaRepository;
import com.pokedex.pokedex_api.persistence.repository.relational.PokemonJpaRepository;
import com.pokedex.pokedex_api.persistence.repository.relational.UserJpaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class FavoritePersistenceAdapter implements FavoritePersistencePort {

    private final FavoriteJpaRepository repository;
    private final UserJpaRepository userJpaRepository;
    private final PokemonJpaRepository pokemonJpaRepository;
    private final PokemonPersistenceMapper pokemonMapper;

    @Override
    public boolean exists(Long userId, Long pokemonId) {
        return repository.existsByUserIdAndPokemonId(userId, pokemonId);
    }

    @Override
    public void save(Long userId, Long pokemonId) {
        FavoriteEntity favorite = FavoriteEntity.builder()
                .user(userJpaRepository.getReferenceById(userId))
                .pokemon(pokemonJpaRepository.getReferenceById(pokemonId))
                .build();
        repository.save(favorite);
    }

    @Override
    public void delete(Long userId, Long pokemonId) {
        repository.deleteByUserIdAndPokemonId(userId, pokemonId);
    }

    @Override
    public List<Pokemon> findByUserId(Long userId) {
        return repository.findByUserId(userId).stream()
                .map(fav -> pokemonMapper.toDomain(fav.getPokemon()))
                .toList();
    }
}
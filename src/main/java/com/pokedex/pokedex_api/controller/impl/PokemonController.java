package com.pokedex.pokedex_api.controller.impl;

import com.pokedex.pokedex_api.controller.api.PokemonApi;
import com.pokedex.pokedex_api.controller.dto.request.PokemonRequest;
import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import com.pokedex.pokedex_api.controller.mapper.PokemonDtoMapper;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.model.PokemonFilter;
import com.pokedex.pokedex_api.core.service.interfaces.PokemonService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@RestController
@RequiredArgsConstructor
public class PokemonController implements PokemonApi {

    private final PokemonService pokemonService;
    private final PokemonDtoMapper mapper;

    @Override
    public ResponseEntity<Page<PokemonResponse>> findAll(Pageable pageable, String name, Long regionId,
                                                          String type, Integer generation, Boolean hasMega,
                                                          Integer minTotal, Integer maxTotal) {
        boolean hasFilters = name != null || regionId != null || type != null || generation != null
                || hasMega != null || minTotal != null || maxTotal != null;

        Page<Pokemon> result = hasFilters
                ? pokemonService.search(PokemonFilter.builder()
                        .name(name)
                        .regionId(regionId)
                        .type(type)
                        .generation(generation)
                        .hasMega(hasMega)
                        .minTotal(minTotal)
                        .maxTotal(maxTotal)
                        .build(), pageable)
                : pokemonService.findAll(pageable);

        return ResponseEntity.ok(result.map(mapper::toResponse));
    }

    @Override
    public ResponseEntity<PokemonResponse> findById(Long id) {
        return ResponseEntity.ok(mapper.toResponse(pokemonService.findById(id)));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PokemonResponse> create(PokemonRequest request) {
        Pokemon created = pokemonService.create(mapper.toDomain(request));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(created.getId()).toUri();
        return ResponseEntity.created(location).body(mapper.toResponse(created));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PokemonResponse> update(Long id, PokemonRequest request) {
        Pokemon updated = pokemonService.update(id, mapper.toDomain(request));
        return ResponseEntity.ok(mapper.toResponse(updated));
    }

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(Long id) {
        pokemonService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
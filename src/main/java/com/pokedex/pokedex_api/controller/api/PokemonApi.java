package com.pokedex.pokedex_api.controller.api;

import com.pokedex.pokedex_api.controller.dto.request.PokemonRequest;
import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Pokemon", description = "Gestión del catálogo de Pokémon")
@RequestMapping("/v1/pokemon")
public interface PokemonApi {

    @Operation(summary = "Listar o filtrar Pokémon",
               description = "Retorna lista paginada. Acceso público. Si se envía algún parámetro de filtro, se aplica sobre el listado.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Lista obtenida",
                     content = @Content(schema = @Schema(implementation = PokemonResponse.class))),
        @ApiResponse(responseCode = "400", description = "Parámetros inválidos")
    })
    @GetMapping
    ResponseEntity<Page<PokemonResponse>> findAll(
        @PageableDefault(size = 20, sort = "nationalNumber") Pageable pageable,
        @Parameter(description = "Buscar por nombre (coincidencia parcial)")
        @RequestParam(required = false) String name,
        @Parameter(description = "Filtrar por ID de región")
        @RequestParam(required = false) Long regionId,
        @Parameter(description = "Filtrar por tipo, ej: Fuego, Agua")
        @RequestParam(required = false) String type,
        @Parameter(description = "Filtrar por generación")
        @RequestParam(required = false) Integer generation,
        @Parameter(description = "Filtrar por si tiene Mega Evolución")
        @RequestParam(required = false) Boolean hasMega,
        @Parameter(description = "Puntaje total mínimo de estadísticas")
        @RequestParam(required = false) Integer minTotal,
        @Parameter(description = "Puntaje total máximo de estadísticas")
        @RequestParam(required = false) Integer maxTotal);

    @Operation(summary = "Obtener Pokémon por ID")
    @ApiResponse(responseCode = "404", description = "Pokémon no encontrado")
    @GetMapping("/{id}")
    ResponseEntity<PokemonResponse> findById(@PathVariable Long id);

    @Operation(summary = "Crear Pokémon", description = "Solo ADMIN")
    @SecurityRequirement(name = "Bearer Authentication")
    @PostMapping
    ResponseEntity<PokemonResponse> create(@Valid @RequestBody PokemonRequest request);

    @Operation(summary = "Actualizar Pokémon", description = "Solo ADMIN")
    @SecurityRequirement(name = "Bearer Authentication")
    @PutMapping("/{id}")
    ResponseEntity<PokemonResponse> update(@PathVariable Long id,
                                           @Valid @RequestBody PokemonRequest request);

    @Operation(summary = "Eliminar Pokémon", description = "Solo ADMIN")
    @SecurityRequirement(name = "Bearer Authentication")
    @DeleteMapping("/{id}")
    ResponseEntity<Void> delete(@PathVariable Long id);
}
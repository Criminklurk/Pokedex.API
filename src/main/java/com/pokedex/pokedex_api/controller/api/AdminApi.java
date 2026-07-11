package com.pokedex.pokedex_api.controller.api;

import com.pokedex.pokedex_api.controller.dto.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Tag(name = "Administración", description = "Gestión de usuarios por el administrador")
@RequestMapping("/v1/admin/users")
public interface AdminApi {

    @Operation(summary = "Listar todos los usuarios", description = "Solo ADMIN")
    @SecurityRequirement(name = "Bearer Authentication")
    @GetMapping
    ResponseEntity<List<UserResponse>> findAll();
}
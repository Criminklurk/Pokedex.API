package com.pokedex.pokedex_api.controller.impl;

import com.pokedex.pokedex_api.controller.api.AdminApi;
import com.pokedex.pokedex_api.controller.dto.response.UserResponse;
import com.pokedex.pokedex_api.controller.mapper.UserDtoMapper;
import com.pokedex.pokedex_api.core.service.interfaces.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AdminController implements AdminApi {

    private final AdminUserService adminUserService;
    private final UserDtoMapper mapper;

    @Override
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> findAll() {
        List<UserResponse> users = adminUserService.findAll().stream()
                .map(mapper::toResponse)
                .toList();
        return ResponseEntity.ok(users);
    }
}
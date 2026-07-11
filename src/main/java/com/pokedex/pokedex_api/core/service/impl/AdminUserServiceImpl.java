package com.pokedex.pokedex_api.core.service.impl;

import com.pokedex.pokedex_api.core.model.User;
import com.pokedex.pokedex_api.core.port.UserPersistencePort;
import com.pokedex.pokedex_api.core.service.interfaces.AdminUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminUserServiceImpl implements AdminUserService {

    private final UserPersistencePort userPort;

    @Override
    public List<User> findAll() {
        return userPort.findAll();
    }
}
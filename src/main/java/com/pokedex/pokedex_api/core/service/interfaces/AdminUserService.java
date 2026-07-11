package com.pokedex.pokedex_api.core.service.interfaces;

import com.pokedex.pokedex_api.core.model.User;

import java.util.List;

public interface AdminUserService {
    List<User> findAll();
}
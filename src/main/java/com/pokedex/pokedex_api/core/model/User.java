package com.pokedex.pokedex_api.core.model;

import lombok.Builder;
import lombok.Value;

@Value
@Builder(toBuilder = true)
public class User {
    Long id;
    String email;
    String password;
    String name;
    String role;
    Boolean enabled;
}
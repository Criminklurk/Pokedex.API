package com.pokedex.pokedex_api.controller.impl;

import com.pokedex.pokedex_api.controller.dto.response.PokemonResponse;
import com.pokedex.pokedex_api.controller.mapper.PokemonDtoMapper;
import com.pokedex.pokedex_api.core.model.Pokemon;
import com.pokedex.pokedex_api.core.service.interfaces.FavoriteService;
import com.pokedex.pokedex_api.security.JwtService;
import com.pokedex.pokedex_api.security.UserDetailsServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FavoriteController.class)
@AutoConfigureMockMvc(addFilters = false)
class FavoriteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FavoriteService favoriteService;

    @MockitoBean
    private PokemonDtoMapper pokemonMapper;

    @MockitoBean
    private JwtService jwtService;

    @MockitoBean
    private UserDetailsServiceImpl userDetailsServiceImpl;

    private static final Authentication TRAINER_AUTH =
            new UsernamePasswordAuthenticationToken("trainer@gmail.com", null);

    @Test
    void addFavorite_returns201() throws Exception {
        mockMvc.perform(post("/v1/favorites/1").principal(TRAINER_AUTH))
                .andExpect(status().isCreated());
    }

    @Test
    void removeFavorite_returns204() throws Exception {
        mockMvc.perform(delete("/v1/favorites/1").principal(TRAINER_AUTH))
                .andExpect(status().isNoContent());
    }

    @Test
    void getFavorites_returns200WithList() throws Exception {
        Pokemon pikachu = Pokemon.builder().id(1L).name("Pikachu").build();
        PokemonResponse response = new PokemonResponse(
                1L, 25, "Pikachu", null, List.of("Electrico"), "Kanto", 1, false, null);

        when(favoriteService.getFavorites("trainer@gmail.com")).thenReturn(List.of(pikachu));
        when(pokemonMapper.toResponse(pikachu)).thenReturn(response);

        mockMvc.perform(get("/v1/favorites").principal(TRAINER_AUTH))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Pikachu"));
    }
}
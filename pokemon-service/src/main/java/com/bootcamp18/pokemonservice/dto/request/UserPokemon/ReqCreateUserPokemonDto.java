package com.bootcamp18.pokemonservice.dto.request.UserPokemon;

import lombok.Data;

@Data
public class ReqCreateUserPokemonDto {
    private Long userId;
    private String pokemonId;
}

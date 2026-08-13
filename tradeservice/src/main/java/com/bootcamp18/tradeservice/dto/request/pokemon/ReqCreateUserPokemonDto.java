package com.bootcamp18.tradeservice.dto.request.pokemon;

import lombok.Data;

@Data
public class ReqCreateUserPokemonDto {
    private Long userId;
    private String pokemonId;
}

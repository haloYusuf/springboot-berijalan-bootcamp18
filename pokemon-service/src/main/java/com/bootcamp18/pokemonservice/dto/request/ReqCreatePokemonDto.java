package com.bootcamp18.pokemonservice.dto.request;

import lombok.Data;

@Data
public class ReqCreatePokemonDto {
    private String name;
    private String rarity;
}

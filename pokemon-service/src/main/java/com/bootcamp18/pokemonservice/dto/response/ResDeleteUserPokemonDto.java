package com.bootcamp18.pokemonservice.dto.response;

import lombok.Data;

@Data
public class ResDeleteUserPokemonDto {
    private Long userId;
    private String pokemonId;
}

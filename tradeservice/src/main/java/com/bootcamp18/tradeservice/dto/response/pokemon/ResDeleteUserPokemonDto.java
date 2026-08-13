package com.bootcamp18.tradeservice.dto.response.pokemon;

import lombok.Data;

@Data
public class ResDeleteUserPokemonDto {
    private Long userId;
    private String pokemonId;
}

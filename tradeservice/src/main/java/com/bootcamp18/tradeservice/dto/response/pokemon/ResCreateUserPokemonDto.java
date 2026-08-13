package com.bootcamp18.tradeservice.dto.response.pokemon;

import lombok.Data;

@Data
public class ResCreateUserPokemonDto extends ResDeleteUserPokemonDto{
    private String pokemonName;
    private String pokemonRarity;
}

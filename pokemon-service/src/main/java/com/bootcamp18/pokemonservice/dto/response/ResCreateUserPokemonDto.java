package com.bootcamp18.pokemonservice.dto.response;

import lombok.Data;

@Data
public class ResCreateUserPokemonDto extends ResDeleteUserPokemonDto{
    private String pokemonName;
    private String pokemonRarity;
}

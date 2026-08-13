package com.bootcamp18.pokemonservice.dto.request.UserPokemon;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class ReqClaimPokemonDto {
    @NotNull(message = "Data pokemon wajib diisi")
    @Size(min = 1, max = 3, message = "Data yang dimasukkan maksimal 3")
    private List<String> pokemonId;
}

package com.bootcamp18.pokemonservice.service;

import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqClaimPokemonDto;
import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqCreateUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqDeleteUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResClaimPokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResCreateUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResDeleteUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResUserPokemonDto;

import java.util.List;

public interface UserPokemonService {
    List<ResClaimPokemonDto> claimsPokemon(Long userId, ReqClaimPokemonDto reqClaimPokemonDto);
    List<ResUserPokemonDto> getPokemonByUserId(Long userId, String rarity);
    Boolean checkUserHasPokemon(Long userId, String pokemonId);
    ResCreateUserPokemonDto addPokemon(ReqCreateUserPokemonDto request);
    ResDeleteUserPokemonDto removePokemon(ReqDeleteUserPokemonDto request);
}

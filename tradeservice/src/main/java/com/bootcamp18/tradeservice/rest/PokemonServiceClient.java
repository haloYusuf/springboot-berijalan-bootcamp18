package com.bootcamp18.tradeservice.rest;

import com.bootcamp18.tradeservice.dto.request.pokemon.ReqCreateUserPokemonDto;
import com.bootcamp18.tradeservice.dto.request.pokemon.ReqDeleteUserPokemonDto;
import com.bootcamp18.tradeservice.dto.response.BaseResponse;
import com.bootcamp18.tradeservice.dto.response.pokemon.ResCreateUserPokemonDto;
import com.bootcamp18.tradeservice.dto.response.pokemon.ResDeleteUserPokemonDto;
import com.bootcamp18.tradeservice.dto.response.pokemon.ResPokemonDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "pokemon-service")
public interface PokemonServiceClient {
    @GetMapping("/pokemon/rest/v1/pokemon/{id}")
    BaseResponse<ResPokemonDto> getPokemonById(@PathVariable String id);

    @GetMapping("/pokemon/rest/v1/user/{userId}/pokemon/{pokemonId}/check")
    BaseResponse<Boolean> checkuserPokemon(@PathVariable Long userId, @PathVariable String pokemonId);

    @PostMapping("/pokemon/rest/v1/user/pokemon")
    BaseResponse<ResCreateUserPokemonDto> addPokemon(@RequestBody ReqCreateUserPokemonDto request);

    @DeleteMapping("/pokemon/rest/v1/user/pokemon")
    BaseResponse<ResDeleteUserPokemonDto> removePokemon(@RequestBody ReqDeleteUserPokemonDto request);
}

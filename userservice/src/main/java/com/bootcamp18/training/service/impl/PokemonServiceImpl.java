package com.bootcamp18.training.service.impl;

import com.bootcamp18.training.dto.response.BaseResponse;
import com.bootcamp18.training.dto.response.ResPokemonDto;
import com.bootcamp18.training.rest.PokemonServiceClient;
import com.bootcamp18.training.service.PokemonService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.stereotype.Service;

@Service
public class PokemonServiceImpl implements PokemonService {
    private final PokemonServiceClient pokemonClient;

    public PokemonServiceImpl(PokemonServiceClient pokemonClient) {
        this.pokemonClient = pokemonClient;
    }

    @Override
    public BaseResponse<ResPokemonDto> getPokemonById(String id) {
//        JsonNode node = pokemonClient.getPokemonById(id);
        return pokemonClient.getPokemonById(id);
    }
}

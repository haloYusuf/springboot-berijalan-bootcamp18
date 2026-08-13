package com.bootcamp18.training.service;


import com.bootcamp18.training.dto.response.BaseResponse;
import com.bootcamp18.training.dto.response.ResPokemonDto;
import com.fasterxml.jackson.databind.JsonNode;

public interface PokemonService {
    BaseResponse<ResPokemonDto> getPokemonById(String id);
}

package com.bootcamp18.training.rest;

import com.bootcamp18.training.dto.response.BaseResponse;
import com.bootcamp18.training.dto.response.ResPokemonDto;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "pokemon-service")
public interface PokemonServiceClient {
    @GetMapping("/pokemon/rest/v1/pokemon/{id}")
    BaseResponse<ResPokemonDto> getPokemonById(@PathVariable String id);
}

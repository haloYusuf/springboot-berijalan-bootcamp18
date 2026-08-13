package com.bootcamp18.training.controller;

import com.bootcamp18.training.dto.response.BaseResponse;
import com.bootcamp18.training.dto.response.ResPokemonDto;
import com.bootcamp18.training.service.PokemonService;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/v1/userP")
public class PokemonController {
    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ResPokemonDto>> getPokemonById(@PathVariable String id) {
        BaseResponse<ResPokemonDto> resDetailUserDto = pokemonService.getPokemonById(id);
        BaseResponse<ResPokemonDto> response = new BaseResponse<>();
        response.setMessage("Success get pokemon by id");
        response.setData(resDetailUserDto.getData());
        return ResponseEntity.ok(response);
    }
}

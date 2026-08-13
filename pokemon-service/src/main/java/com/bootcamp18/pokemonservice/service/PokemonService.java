package com.bootcamp18.pokemonservice.service;

import com.bootcamp18.pokemonservice.dto.request.ReqCreatePokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResCreatePokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResPokemonDto;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface PokemonService {
    ResCreatePokemonDto createPokemon(ReqCreatePokemonDto reqCreatePokemonDto);
    List<ResPokemonDto> getAllPokemon();
    ResPokemonDto getPokemonById(String id);
    void createPokemonByThirdParty();
    String getUrlImageByIdAndSize(String id, String size);
    void uploadPokemonImage(MultipartFile file, String pokemonId);
    void downloadPokemonImage(String pokemonId, HttpServletResponse response);
}

package com.bootcamp18.pokemonservice.controller;

import com.bootcamp18.pokemonservice.dto.request.ReqCreatePokemonDto;
import com.bootcamp18.pokemonservice.dto.response.BaseResponse;
import com.bootcamp18.pokemonservice.dto.response.ResCreatePokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResPokemonDto;
import com.bootcamp18.pokemonservice.service.PokemonService;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/rest/v1/pokemon")
public class PokemonController {
    private final PokemonService pokemonService;

    public PokemonController(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ResCreatePokemonDto>> addPokemon(@RequestBody ReqCreatePokemonDto reqCreatePokemonDto){
        ResCreatePokemonDto resCreateUserDto = pokemonService.createPokemon(reqCreatePokemonDto);
        BaseResponse<ResCreatePokemonDto> response = new BaseResponse<>();
        response.setData(resCreateUserDto);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<BaseResponse<List<ResPokemonDto>>> getAll() {
        List<ResPokemonDto> data = pokemonService.getAllPokemon();
        BaseResponse<List<ResPokemonDto>> response = new BaseResponse<>();
        response.setData(data);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BaseResponse<ResPokemonDto>> getPokemonById(@PathVariable String id) {
        ResPokemonDto resDetailUserDto = pokemonService.getPokemonById(id);
        BaseResponse<ResPokemonDto> response = new BaseResponse<>();
        response.setMessage("Success get user by id");
        response.setData(resDetailUserDto);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/sync")
    public ResponseEntity<BaseResponse<Object>> syncData(){
        pokemonService.createPokemonByThirdParty();
        BaseResponse<Object> response = new BaseResponse<>();
        response.setMessage("Success sync data");
        response.setData(null);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/image")
    public ResponseEntity<BaseResponse<String>> getImageUrl(@RequestParam(name = "id") String id, @RequestParam(name = "size") String size) {
        String data = pokemonService.getUrlImageByIdAndSize(id, size);
        BaseResponse<String> response = new BaseResponse<>();
        response.setMessage("Image URL Berhasil Diambil");
        response.setData(data);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/image/upload/{pokemonId}")
    public ResponseEntity<BaseResponse<String>> uploadImage(
            @PathVariable String pokemonId,
            @RequestParam("file")MultipartFile file
            ){
        pokemonService.uploadPokemonImage(file, pokemonId);
        BaseResponse<String> response = new BaseResponse<>();
        response.setMessage("Images Uploaded");
        response.setData(pokemonId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/image/download/{pokemonId}")
    public void downloadImage(
            @PathVariable String pokemonId,
            HttpServletResponse response
    ){
        pokemonService.downloadPokemonImage(pokemonId, response);
    }
}

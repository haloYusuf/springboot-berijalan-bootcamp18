package com.bootcamp18.pokemonservice.controller;

import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqClaimPokemonDto;
import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqCreateUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqDeleteUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.response.*;
import com.bootcamp18.pokemonservice.service.UserPokemonService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/v1/user")
public class UserPokemonController {
    private final UserPokemonService userPokemonService;

    public UserPokemonController(UserPokemonService userPokemonService) {
        this.userPokemonService = userPokemonService;
    }

    @PostMapping("/claim")
    public ResponseEntity<BaseResponse<List<ResClaimPokemonDto>>> claimPokemons(
            @Valid @RequestBody ReqClaimPokemonDto request,
            @RequestHeader("X-User-Id") Long currentId
    ) {
        List<ResClaimPokemonDto> claimsPokemon = userPokemonService.claimsPokemon(currentId, request);
        BaseResponse<List<ResClaimPokemonDto>> response = new BaseResponse<>();
        response.setMessage("Success claims pokemon");
        response.setData(claimsPokemon);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/my-pokemon")
    public ResponseEntity<BaseResponse<List<ResUserPokemonDto>>> getAllMyPokemon(
            @RequestParam(required = false) String rarity,
            @RequestHeader("X-User-Id") Long currentId
    ) {
        List<ResUserPokemonDto> dataPokemon = userPokemonService.getPokemonByUserId(currentId, rarity);
        BaseResponse<List<ResUserPokemonDto>> response = new BaseResponse<>();
        response.setMessage("Success fetch pokemon");
        response.setData(dataPokemon);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/list/{id}")
    public ResponseEntity<BaseResponse<List<ResUserPokemonDto>>> getAllUserPokemon(
            @RequestParam(required = false) String rarity,
            @PathVariable Long id
    ) {
        List<ResUserPokemonDto> dataPokemon = userPokemonService.getPokemonByUserId(id, rarity);
        BaseResponse<List<ResUserPokemonDto>> response = new BaseResponse<>();
        response.setMessage("Success fetch pokemon");
        response.setData(dataPokemon);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{userId}/pokemon/{pokemonId}/check")
    public ResponseEntity<BaseResponse<Boolean>> checkUserPokemon(
            @PathVariable Long userId,
            @PathVariable String pokemonId
    ) {
        boolean isOwned = userPokemonService.checkUserHasPokemon(userId, pokemonId);
        BaseResponse<Boolean> response = new BaseResponse<>();
        response.setMessage("Success check owning pokemon");
        response.setData(isOwned);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/pokemon")
    public ResponseEntity<BaseResponse<ResCreateUserPokemonDto>> addPokemon(@RequestBody ReqCreateUserPokemonDto request) {
        ResCreateUserPokemonDto createUserPokemonDto = userPokemonService.addPokemon(request);
        BaseResponse<ResCreateUserPokemonDto> response = new BaseResponse<>();
        response.setMessage("Data berhasil ditambah");
        response.setData(createUserPokemonDto);

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/pokemon")
    public ResponseEntity<BaseResponse<ResDeleteUserPokemonDto>> removePokemon(@RequestBody ReqDeleteUserPokemonDto request) {
        ResDeleteUserPokemonDto deleteUserPokemonDto = userPokemonService.removePokemon(request);
        BaseResponse<ResDeleteUserPokemonDto> response = new BaseResponse<>();
        response.setMessage("Data berhasil dihapus");
        response.setData(deleteUserPokemonDto);

        return ResponseEntity.ok(response);
    }
}

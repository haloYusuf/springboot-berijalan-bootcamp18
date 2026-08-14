package com.bootcamp18.pokemonservice.service.impl;

import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqClaimPokemonDto;
import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqCreateUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.request.UserPokemon.ReqDeleteUserPokemonDto;
import com.bootcamp18.pokemonservice.dto.response.*;
import com.bootcamp18.pokemonservice.entity.PokemonEntity;
import com.bootcamp18.pokemonservice.entity.UserPokemonEntity;
import com.bootcamp18.pokemonservice.exception.BadRequestException;
import com.bootcamp18.pokemonservice.exception.NotFoundException;
import com.bootcamp18.pokemonservice.repository.PokemonRepository;
import com.bootcamp18.pokemonservice.repository.UserPokemonRepository;
import com.bootcamp18.pokemonservice.service.UserPokemonService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class UserPokemonServiceImpl implements UserPokemonService {
    private final PokemonRepository pokemonRepository;
    private final UserPokemonRepository userPokemonRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    public UserPokemonServiceImpl(PokemonRepository pokemonRepository, UserPokemonRepository userPokemonRepository, RedisTemplate<String, Object> redisTemplate) {
        this.pokemonRepository = pokemonRepository;
        this.userPokemonRepository = userPokemonRepository;
        this.redisTemplate = redisTemplate;
    }

    @Override
    public List<ResClaimPokemonDto> claimsPokemon(Long userId, ReqClaimPokemonDto reqClaimPokemonDto) {
        if(reqClaimPokemonDto.getPokemonId().isEmpty() || reqClaimPokemonDto.getPokemonId().size() > 3) {
            throw new BadRequestException("Data pokemon wajib diisi dan maksimal 3 data!");
        }

        if(userPokemonRepository.existsByUserId(userId)){
            throw new BadRequestException("User sudah melakukan claim pokemon!");
        }

        List<PokemonEntity> validPokemon = pokemonRepository.findByIdIn(reqClaimPokemonDto.getPokemonId());

        if(validPokemon.isEmpty()){
            throw new NotFoundException("Tidak ada data pokemon yang valid!");
        }

        List<UserPokemonEntity> savingData = validPokemon.stream().map(v -> {
            UserPokemonEntity entity = new UserPokemonEntity();
            entity.setUserId(userId);
            entity.setPokemonId(v.getId());
            entity.setAcquiredAt(LocalDateTime.now());

            return entity;
        }).toList();

        userPokemonRepository.saveAll(savingData);

        List<ResClaimPokemonDto> response = new ArrayList<>();
        for (PokemonEntity v : validPokemon){
            ResClaimPokemonDto data = new ResClaimPokemonDto();
            data.setPokemonId(v.getId());
            data.setPokemonRarity(v.getRarity());
            data.setPokemonName(v.getName());

            response.add(data);
        }
        return response;
    }

    @Override
    public List<ResUserPokemonDto> getPokemonByUserId(Long userId, String rarity) {
        String key = "user:pokemon:" + userId;
        Object cached = redisTemplate.opsForValue().get(key);
        if(cached != null){
            List<ResUserPokemonDto> data = (List<ResUserPokemonDto>) cached;
            if(rarity != null) {
                List<ResUserPokemonDto> filtered = data.stream()
                        .filter(v -> v.getPokemonRarity().equals(rarity))
                        .toList();

                if(filtered.isEmpty()) {
                    throw new NotFoundException("Data tidak ditemukan!");
                }
                return filtered;
            }
            return data;
        }

        if(userId == null){
            throw new BadRequestException("user tidak valid!");
        }

        List<String> allPokemonIds = userPokemonRepository.findPokemonIdsByUserId(userId);
        if(allPokemonIds.isEmpty()) {
            throw new NotFoundException("Data tidak ditemukan!");
        }

        List<PokemonEntity> dataPokemon;
        if(rarity == null || rarity.isEmpty()){
            dataPokemon = pokemonRepository.findByIdIn(allPokemonIds);
        } else {
            dataPokemon = pokemonRepository.findByIdInAndRarity(allPokemonIds, rarity);
        }

        if(dataPokemon.isEmpty()){
            throw new NotFoundException("Data tidak ditemukan!");
        }
        List<ResUserPokemonDto> response = new ArrayList<>();
        for(PokemonEntity v : dataPokemon){
            ResUserPokemonDto data = new ResClaimPokemonDto();
            data.setPokemonId(v.getId());
            data.setPokemonName(v.getName());
            data.setPokemonRarity(v.getRarity());

            response.add(data);
        }

        redisTemplate.opsForValue().set(key, response, 5, TimeUnit.MINUTES);

        return response;
    }

    @Override
    public Boolean checkUserHasPokemon(Long userId, String pokemonId) {
        return userPokemonRepository.existsByUserIdAndPokemonId(userId, pokemonId);
    }

    @Override
    @Transactional
    public ResCreateUserPokemonDto addPokemon(ReqCreateUserPokemonDto request) {
        if (userPokemonRepository.existsByUserIdAndPokemonId(request.getUserId(), request.getPokemonId())) {
            throw new BadRequestException("User sudah memiliki pokemon ini!");
        }

        UserPokemonEntity newEntity = new UserPokemonEntity();
        newEntity.setUserId(request.getUserId());
        newEntity.setPokemonId(request.getPokemonId());
        newEntity.setAcquiredAt(LocalDateTime.now());
        userPokemonRepository.save(newEntity);

        PokemonEntity entity = pokemonRepository.getById(request.getPokemonId());
        ResCreateUserPokemonDto response = new ResCreateUserPokemonDto();
        response.setPokemonName(entity.getName());
        response.setPokemonId(entity.getId());
        response.setUserId(request.getUserId());
        response.setPokemonRarity(entity.getRarity());
        return response;
    }

    @Override
    @Transactional
    public ResDeleteUserPokemonDto removePokemon(ReqDeleteUserPokemonDto request) {
        if (!userPokemonRepository.existsByUserIdAndPokemonId(request.getUserId(), request.getPokemonId())) {
            throw new NotFoundException("Data tidak ditemukan!");
        }
        userPokemonRepository.deleteByUserIdAndPokemonId(request.getUserId(), request.getPokemonId());
        ResDeleteUserPokemonDto response = new ResDeleteUserPokemonDto();
        response.setUserId(request.getUserId());
        response.setPokemonId(request.getPokemonId());
        return response;
    }
}

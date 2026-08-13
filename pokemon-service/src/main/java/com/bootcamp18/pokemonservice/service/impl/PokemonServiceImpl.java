package com.bootcamp18.pokemonservice.service.impl;

import com.bootcamp18.pokemonservice.dto.request.ReqCreatePokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResCreatePokemonDto;
import com.bootcamp18.pokemonservice.dto.response.ResPokemonDto;
import com.bootcamp18.pokemonservice.entity.PokemonEntity;
import com.bootcamp18.pokemonservice.exception.BadRequestException;
import com.bootcamp18.pokemonservice.exception.NotFoundException;
import com.bootcamp18.pokemonservice.repository.PokemonRepository;
import com.bootcamp18.pokemonservice.rest.PokemonClient;
import com.bootcamp18.pokemonservice.service.PokemonService;
import com.bootcamp18.pokemonservice.util.MinioUtil;
import com.fasterxml.jackson.databind.JsonNode;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Slf4j
@Service
public class PokemonServiceImpl implements PokemonService {
    private final PokemonRepository pokemonRepository;
    private final PokemonClient pokemonClient;
    private final RedisTemplate<String, Object> redisTemplate;
    private final MinioUtil minioUtil;

    public PokemonServiceImpl(PokemonRepository pokemonRepository, PokemonClient pokemonClient, RedisTemplate<String, Object> redisTemplate, MinioUtil minioUtil) {
        this.pokemonRepository = pokemonRepository;
        this.pokemonClient = pokemonClient;
        this.redisTemplate = redisTemplate;
        this.minioUtil = minioUtil;
    }

    @Override
    public ResCreatePokemonDto createPokemon(ReqCreatePokemonDto reqCreatePokemonDto) {
        PokemonEntity entity = new PokemonEntity();
        entity.setName(reqCreatePokemonDto.getName());
        entity.setRarity(reqCreatePokemonDto.getRarity());

        PokemonEntity result = pokemonRepository.save(entity);

        ResCreatePokemonDto response = new ResCreatePokemonDto();
        response.setName(result.getName());
        response.setRarity(result.getRarity());

        return response;
    }

    @Override
    public List<ResPokemonDto> getAllPokemon() {
        List<PokemonEntity> pokemonOpt = pokemonRepository.findAll();

        List<ResPokemonDto> response = new ArrayList<>();
        for(PokemonEntity p : pokemonOpt) {
            ResPokemonDto dataTemp = new ResPokemonDto();
            dataTemp.setId(p.getId());
            dataTemp.setName(p.getName());
            dataTemp.setRarity(p.getRarity());
            response.add(dataTemp);
        }

        return response;
    }

//    @Override
//    @Cacheable(value = "pokemon", key = "#id")
//    public ResPokemonDto getPokemonById(String id) {
//        log.info("ini query di db");
//        Optional<PokemonEntity> pokemonOpt = pokemonRepository.findById(id);
//        if(pokemonOpt.isEmpty()){
//            throw new NotFoundException("Pokemon tidak ditemukan!");
//        }
//        PokemonEntity pokemonEntity = pokemonOpt.get();
//
//        ResPokemonDto response = new ResPokemonDto();
//        response.setId(pokemonEntity.getId());
//        response.setName(pokemonEntity.getName());
//        response.setRarity(pokemonEntity.getRarity());
//
//        return response;
//    }

    //Tanpa Cacheable
    @Override
    public ResPokemonDto getPokemonById(String id) {
        String key = "pokemon:" + id;

        Object cached = redisTemplate.opsForValue().get(key);
        if(cached != null){
            log.info("ini dari redis");
            return (ResPokemonDto) cached;
        }
        log.info("ini query di db");
        Optional<PokemonEntity> pokemonOpt = pokemonRepository.findById(id);
        if(pokemonOpt.isEmpty()){
            throw new NotFoundException("Pokemon tidak ditemukan!");
        }
        PokemonEntity pokemonEntity = pokemonOpt.get();

        ResPokemonDto response = new ResPokemonDto();
        response.setId(pokemonEntity.getId());
        response.setName(pokemonEntity.getName());
        response.setRarity(pokemonEntity.getRarity());

        redisTemplate.opsForValue().set(key, response, 2, TimeUnit.MINUTES);

        return response;
    }

    @Override
    public void createPokemonByThirdParty() {
        JsonNode responsePokemon = pokemonClient.searchCard(null);
        JsonNode dataList = responsePokemon.get("data");

        if(dataList == null) {
            throw new NotFoundException("Pokemon not found!");
        }
        List<PokemonEntity> allPokemon = new ArrayList<>();
        dataList.forEach(v -> allPokemon.add(mapToEntity(v)));

        pokemonRepository.saveAll(allPokemon);
    }

    @Override
    public String getUrlImageByIdAndSize(String id, String size) {
        if(!size.equalsIgnoreCase("large") && !size.equalsIgnoreCase("small")){
            throw new BadRequestException("Size not valid");
        }
        Optional<String> imageUrl = pokemonRepository.findImageUrlByIdAndSize(id, size);
        if(imageUrl.isEmpty()){
            throw new NotFoundException("Image Url Cant be Found!");
        }
        return imageUrl.get();
    }

    @Override
    public void uploadPokemonImage(MultipartFile file, String pokemonId) {
        try {
            minioUtil.uploadMultipart(file, pokemonId);
        }catch (Exception e){
            throw new BadRequestException("Failed to upload iamge: " + e.getMessage());
        }
    }

    @Override
    public void downloadPokemonImage(String pokemonId, HttpServletResponse response) {
        try {
            minioUtil.downloadFile(pokemonId, response);
        }catch (Exception e){
            throw new BadRequestException("Failed to download iamge: " + e.getMessage());
        }
    }

    private PokemonEntity mapToEntity(JsonNode node){
        PokemonEntity pokemonEntity = new PokemonEntity();
        pokemonEntity.setId(node.get("id").asText());
        pokemonEntity.setName(node.get("name").asText("-"));
        pokemonEntity.setRarity(node.path("rarity").asText("-"));
        pokemonEntity.setRawData(node);

        return pokemonEntity;
    }
}

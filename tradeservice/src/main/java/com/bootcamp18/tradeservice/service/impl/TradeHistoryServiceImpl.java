package com.bootcamp18.tradeservice.service.impl;

import com.bootcamp18.tradeservice.dto.request.pokemon.ReqCreateUserPokemonDto;
import com.bootcamp18.tradeservice.dto.request.pokemon.ReqDeleteUserPokemonDto;
import com.bootcamp18.tradeservice.dto.request.trade.ReqTradePokemonDto;
import com.bootcamp18.tradeservice.dto.response.ResTradeHistoryDto;
import com.bootcamp18.tradeservice.dto.response.pokemon.ResPokemonDto;
import com.bootcamp18.tradeservice.entity.TradeHistoryEntity;
import com.bootcamp18.tradeservice.exception.BadRequestException;
import com.bootcamp18.tradeservice.exception.NotFoundException;
import com.bootcamp18.tradeservice.repository.TradeHistoryRepository;
import com.bootcamp18.tradeservice.rest.PokemonServiceClient;
import com.bootcamp18.tradeservice.rest.UserServiceClient;
import com.bootcamp18.tradeservice.service.TradeHistoryService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TradeHistoryServiceImpl implements TradeHistoryService {

    private final TradeHistoryRepository tradeHistoryRepository;
    private final UserServiceClient userServiceClient;
    private final PokemonServiceClient pokemonServiceClient;

    public TradeHistoryServiceImpl(TradeHistoryRepository tradeHistoryRepository, UserServiceClient userServiceClient, PokemonServiceClient pokemonServiceClient) {
        this.tradeHistoryRepository = tradeHistoryRepository;
        this.userServiceClient = userServiceClient;
        this.pokemonServiceClient = pokemonServiceClient;
    }

    @Override
    @Transactional
    public ResTradeHistoryDto executeTrade(Long userId, ReqTradePokemonDto request) {
        Long receiverId = request.getReceiverId();
        String myPokemonId = request.getMyPokemonId();
        String receiverPokemonId = request.getReceiverPokemonId();

        if (userId.equals(receiverId)) {
            throw new BadRequestException("Tidak boleh trade dengan diri sendiri!");
        }

        boolean receiverExists = userServiceClient.checkExistUser(receiverId).getData();
        if (!receiverExists) {
            throw new BadRequestException("Data user tidak ditemukan");
        }

        ResPokemonDto myPokemon = pokemonServiceClient.getPokemonById(myPokemonId).getData();
        ResPokemonDto receiverPokemon = pokemonServiceClient.getPokemonById(receiverPokemonId).getData();

        if (myPokemon == null || receiverPokemon == null) {
            throw new NotFoundException("Pokemon tidak ditemukan");
        }

        if (!myPokemon.getRarity().equals(receiverPokemon.getRarity())) {
            throw new BadRequestException("Rarity berbeda");
        }

        boolean requesterOwns = pokemonServiceClient.checkuserPokemon(userId, myPokemonId).getData();
        if (!requesterOwns) {
            throw new BadRequestException("Pokemon tidak tersedia dalam inventory");
        }
        boolean receiverOwns = pokemonServiceClient.checkuserPokemon(receiverId, receiverPokemonId).getData();
        if (!receiverOwns) {
            throw new BadRequestException("Pokemon tidak tersedia dalam inventory");
        }

        //Hapus data
        ReqDeleteUserPokemonDto reqDelete1 = new ReqDeleteUserPokemonDto();
        reqDelete1.setUserId(userId);
        reqDelete1.setPokemonId(myPokemonId);
        pokemonServiceClient.removePokemon(reqDelete1);

        ReqDeleteUserPokemonDto reqDelete2 = new ReqDeleteUserPokemonDto();
        reqDelete2.setUserId(receiverId);
        reqDelete2.setPokemonId(receiverPokemonId);
        pokemonServiceClient.removePokemon(reqDelete2);

        //Tambah data
        ReqCreateUserPokemonDto reqCreate1 = new ReqCreateUserPokemonDto();
        reqCreate1.setUserId(userId);
        reqCreate1.setPokemonId(receiverPokemonId);
        pokemonServiceClient.addPokemon(reqCreate1);

        ReqCreateUserPokemonDto reqCreate2 = new ReqCreateUserPokemonDto();
        reqCreate2.setUserId(receiverId);
        reqCreate2.setPokemonId(myPokemonId);
        pokemonServiceClient.addPokemon(reqCreate2);

        TradeHistoryEntity history = new TradeHistoryEntity();
        history.setRequesterId(userId);
        history.setReceiverId(receiverId);
        history.setRequesterPokemonId(myPokemonId);
        history.setReceiverPokemonId(receiverPokemonId);
        history.setStatus("Completed");
        history.setTradedAt(LocalDateTime.now());

        tradeHistoryRepository.save(history);

        ResTradeHistoryDto response = new ResTradeHistoryDto();
        response.setReceiverId(receiverId);
        response.setMyPokemonIdUpdated(receiverPokemonId);
        response.setReceiverPokemonIdUpdated(myPokemonId);
        return response;
    }

}

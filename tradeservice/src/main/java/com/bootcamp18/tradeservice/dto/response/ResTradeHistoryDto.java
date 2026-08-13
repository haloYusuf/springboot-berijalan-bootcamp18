package com.bootcamp18.tradeservice.dto.response;

import lombok.Data;

@Data
public class ResTradeHistoryDto {
    private Long receiverId;
    private String myPokemonIdUpdated;
    private String receiverPokemonIdUpdated;
}

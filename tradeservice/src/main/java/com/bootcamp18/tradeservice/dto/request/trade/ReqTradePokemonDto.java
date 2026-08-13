package com.bootcamp18.tradeservice.dto.request.trade;

import lombok.Data;

@Data
public class ReqTradePokemonDto {
    private Long receiverId;
    private String myPokemonId;
    private String receiverPokemonId;
}

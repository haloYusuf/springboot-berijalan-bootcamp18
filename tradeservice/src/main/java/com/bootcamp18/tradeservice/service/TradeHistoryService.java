package com.bootcamp18.tradeservice.service;

import com.bootcamp18.tradeservice.dto.request.trade.ReqTradePokemonDto;
import com.bootcamp18.tradeservice.dto.response.ResTradeHistoryDto;

public interface TradeHistoryService {
    ResTradeHistoryDto executeTrade(Long userId, ReqTradePokemonDto request);
}

package com.bootcamp18.tradeservice.controller;

import com.bootcamp18.tradeservice.dto.request.trade.ReqTradePokemonDto;
import com.bootcamp18.tradeservice.dto.response.BaseResponse;
import com.bootcamp18.tradeservice.dto.response.ResTradeHistoryDto;
import com.bootcamp18.tradeservice.service.TradeHistoryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/rest/v1/trade")
public class TradeController {
    private final TradeHistoryService tradeHistoryService;

    public TradeController(TradeHistoryService tradeHistoryService) {
        this.tradeHistoryService = tradeHistoryService;
    }

    @PostMapping
    public ResponseEntity<BaseResponse<ResTradeHistoryDto>> doTrade(
            @RequestHeader("X-User-Id") Long currentId,
            @RequestBody ReqTradePokemonDto request
    ) {
        ResTradeHistoryDto data = tradeHistoryService.executeTrade(currentId, request);

        BaseResponse<ResTradeHistoryDto> response = new BaseResponse<>();
        response.setMessage("Berhasil melakukan trade");
        response.setData(data);

        return ResponseEntity.ok(response);
    }
}

package com.alphasync.trade_system.controller;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;
import com.alphasync.trade_system.entity.TradeRecordPO;
import com.alphasync.trade_system.service.TradeRecordService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/trades")
public class TradeRecordController {

    private final TradeRecordService tradeRecordService;

    // 依賴注入
    public TradeRecordController(TradeRecordService tradeRecordService) {
        this.tradeRecordService = tradeRecordService;
    }

    @PostMapping
    public ResponseEntity<String> createTradeRecord(@Valid @RequestBody TradeRecordCreateDTO createDTO) {
        tradeRecordService.createTrade(createDTO);
        return ResponseEntity.ok("交易紀錄新增成功 (模擬成功)");
    }

    // 新增的 GET API
    @GetMapping
    public ResponseEntity<List<TradeRecordPO>> getAllTrades(){
        List<TradeRecordPO> trades = tradeRecordService.getAllTrades();
        return ResponseEntity.ok(trades);
    }
}
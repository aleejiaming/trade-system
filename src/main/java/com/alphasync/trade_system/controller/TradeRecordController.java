package com.alphasync.trade_system.controller;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;
import com.alphasync.trade_system.entity.TradeRecordPO;
import com.alphasync.trade_system.service.TradeRecordService;
import org.springframework.http.HttpStatus;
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

    /**
     * @PostMapping 標籤：代表這個方法只接收 HTTP POST 的請求，通常用於「新增」資料。
     * 因為我們在類別上已經寫了 @RequestMapping("/api/v1/trades")，
     * 所以這個方法的完整路徑就是 POST /api/v1/trades
     *
     * @RequestBody 標籤：告訴 Spring Boot，請把前端傳來的 JSON 資料，
     * 自動解析並轉換成 CreateTradeRequest 這個 Java 物件。
     */

    @PostMapping
    public ResponseEntity<String> createTradeRecord(@RequestBody TradeRecordCreateDTO request) {
        // 1. 把請求交給主廚 (Service) 處理
        tradeRecordService.createTrade(request);

        // 2. 回傳 201 Created 狀態碼，告訴前端「新增成功！」
        return ResponseEntity.status(HttpStatus.CREATED).body("交易紀錄新增成功！");
    }

    // 新增的 GET API
    @GetMapping
    public ResponseEntity<List<TradeRecordPO>> getAllTrades(){
        List<TradeRecordPO> trades = tradeRecordService.getAllTrades();
        return ResponseEntity.ok(trades);
    }
}
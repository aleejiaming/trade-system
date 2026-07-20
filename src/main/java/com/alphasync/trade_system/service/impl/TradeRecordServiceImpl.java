package com.alphasync.trade_system.service.impl;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;
import com.alphasync.trade_system.entity.TradeRecordPO;
import com.alphasync.trade_system.mapper.TradeRecordMapper;
import com.alphasync.trade_system.service.TradeRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List; // 💡 確保有 import List


@Slf4j
@Service
public class TradeRecordServiceImpl implements TradeRecordService {

    // 💡 注入剛寫好的 Mapper
    private final TradeRecordMapper tradeMapper;

    public TradeRecordServiceImpl(TradeRecordMapper tradeMapper) {
        this.tradeMapper = tradeMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 加上交易控制，發生錯誤就復原 DB
    public void createTrade(TradeRecordCreateDTO dto) {
        // 這裡就是我們模擬寫入資料庫的地方
        log.info("【系統日誌】收到交易請求！使用者: {}, 標的: {}, 方向: {}, 進場點位: {}",
                dto.getUserId(), dto.getSymbol(), dto.getDirection(), dto.getEntryPrice());
        log.info("【系統日誌】當下情緒: {}", dto.getEmotionState());

        if (dto.getEntryPrice().doubleValue() <= 0) {
            throw new IllegalArgumentException("進場點位必須大於零");
        }

        // 1. 建立一個要放進資料庫的實體物件 (PO)
        TradeRecordPO po = new TradeRecordPO();
        // 2. 將前端傳來的資料 (DTO) 塞進去 (PO)
        po.setSymbol(dto.getSymbol());
        po.setActionType(dto.getDirection()); // 注意：DTO叫direction，資料庫叫actionType
        po.setEntryPrice(dto.getEntryPrice());
        po.setEntryReason(dto.getEntryReason());
        po.setEntryEmotion(dto.getEmotionState()); // 注意：DTO叫emotionState，資料庫叫entryEmotion
        po.setRiskRewardRatio(dto.getRiskRewardRatio());
        // po.setRiskRewardRatio(...) 如果DTO有傳也可以接起來

        // 3. 呼叫 Mapper 寫入資料庫！
        tradeMapper.insertTrade(po);

        log.info("【系統日誌】成功寫入資料庫！資料庫自動生成的 ID 為: {}", po.getId());
    }

    @Override
    public void calculateMonthlyStats(Long userId, String yearMonth) {
        log.info("【系統日誌】執行月底結算！使用者: {}, 月份: {}", userId, yearMonth);
    }

    // 💡 修正 1：回傳型態改為 List<TradeRecordPO>
    // 💡 修正 2：方法名稱改為 getAllTrades (加上 s，與介面对齊)
    @Override
    public List<TradeRecordPO> getAllTrades() {
        return tradeMapper.getAllTrades();
    }
} // 💡 修正 3：刪除這裡原本多出來的一個右括號
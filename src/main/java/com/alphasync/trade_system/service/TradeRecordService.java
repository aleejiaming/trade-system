package com.alphasync.trade_system.service;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;
import com.alphasync.trade_system.entity.TradeRecordPO;

import java.util.List;

public interface TradeRecordService {
    void createTrade(TradeRecordCreateDTO dto);
    void calculateMonthlyStats(Long userId, String yearMonth);
    // 新增讀取全部紀錄的方法
    List<TradeRecordPO> getAllTrades();
}
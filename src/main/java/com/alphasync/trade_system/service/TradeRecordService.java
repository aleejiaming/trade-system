package com.alphasync.trade_system.service;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;
import com.alphasync.trade_system.entity.TradeRecordPO;

import java.util.List;

public interface TradeRecordService {
    // 參數要放進 從資料庫拉出來的 Entity 資料
    void createTrade(TradeRecordCreateDTO dto);
    void calculateMonthlyStats(Long userId, String yearMonth);
    // 新增讀取全部紀錄的方法
    List<TradeRecordPO> getAllTrades();
}
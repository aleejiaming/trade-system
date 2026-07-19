package com.alphasync.trade_system.service;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;

public interface TradeRecordService {
    void createTrade(TradeRecordCreateDTO dto);
    void calculateMonthlyStats(Long userId, String yearMonth);
}
package com.alphasync.trade_system.entity;

import lombok.Data; // 👉 這裡一定是 Data (a結尾)

import java.math.BigDecimal;
import java.time.LocalDateTime; // 👉 日期時間我們用 Java 內建的 LocalDateTime

@Data // 👉 這裡也是 Data
public class TradeRecordPO {
    // 對應資料庫的 ID (Primary Key)
    private Long id;

    private String symbol;
    private String actionType;
    private BigDecimal entryPrice;
    private String entryReason;
    private String entryEmotion;
    private BigDecimal riskRewardRatio;

    // 交易時間
    private LocalDateTime tradeTime;
}
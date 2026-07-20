package com.alphasync.trade_system.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class TradeRecordCreateDTO {

    private Long userId; // 你實作檔裡有用到這個
    private String direction;
    private String symbol;
    private BigDecimal entryPrice;
    private BigDecimal exitPrice;
    private String entryReason;
    private BigDecimal riskRewardRatio;
    private String emotionState;
    private Integer pnlPoints;
}
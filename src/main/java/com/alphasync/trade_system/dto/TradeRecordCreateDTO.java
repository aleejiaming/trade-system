package com.alphasync.trade_system.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class TradeRecordCreateDTO {

    @NotNull(message = "使用者ID不能為空")
    private Long userId;

    @NotBlank(message = "交易標的不能為空")
    private String symbol;

    @NotBlank(message = "方向不能為空 (LONG/SHORT)")
    private String direction;

    @NotNull(message = "進場點位不能為空")
    private BigDecimal entryPrice;

    private String entryReason;
    private String emotionState;
}
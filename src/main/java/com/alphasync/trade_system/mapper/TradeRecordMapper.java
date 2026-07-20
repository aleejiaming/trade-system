package com.alphasync.trade_system.mapper;

import com.alphasync.trade_system.entity.TradeRecordPO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface TradeRecordMapper{

    // 告訴 MyBatis 如何把 Entity 的資料對應到 Oracle 資料表中
    @Insert("INSERT INTO TRADE_RECORD (SYMBOL,ACTION_TYPE, ENTRY_PRICE, ENTRY_REASON, ENTRY_EMOTION, RISK_REWARD_RATIO) "+
            "VALUES (#{symbol},#{actionType},#{entryPrice},#{entryReason},#{entryEmotion}, #{riskRewardRatio})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "ID") // 讓資料庫自動產生的 ID 可以回填到 Java 物件中

    void insertTrade(TradeRecordPO tradeRecord);
    // 2. 負責「查詢」的方法，頭頂上只能有 @Select
    // 【查詢方法】的標註群組
    @Select("SELECT * FROM TRADE_RECORD ORDER BY ID DESC")
    List<TradeRecordPO> getAllTrades();




    //呼叫 Oracle Stored Procedure 進行月底結算
    void callCalculateMonthlyStatueSP(Long userId,String yearMonth);
}

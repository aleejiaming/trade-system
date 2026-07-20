package com.alphasync.trade_system.service.impl;

import com.alphasync.trade_system.dto.TradeRecordCreateDTO;
import com.alphasync.trade_system.entity.TradeRecordPO;
import com.alphasync.trade_system.mapper.TradeRecordMapper;
import com.alphasync.trade_system.service.TradeRecordService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class TradeRecordServiceImpl implements TradeRecordService {

    // 💡 注入剛寫好的 Mapper
    private final TradeRecordMapper tradeMapper;

    // 統一使用建構子注入，並移除 @Autowired
    public TradeRecordServiceImpl(TradeRecordMapper tradeMapper) {
        this.tradeMapper = tradeMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class) // 加上交易控制，發生錯誤就復原 DB
    public void createTrade(TradeRecordCreateDTO dto) {

        // 1. 建立一個要放進資料庫的實體物件 (PO)
        TradeRecordPO po = new TradeRecordPO();

        // 2. 將前端傳來的資料 (DTO) 塞進去 (PO)
        po.setSymbol(dto.getSymbol());
        po.setActionType(dto.getDirection()); // 注意：DTO叫direction，資料庫叫actionType
        po.setEntryPrice(dto.getEntryPrice());
        po.setEntryReason(dto.getEntryReason());
        po.setEntryEmotion(dto.getEmotionState()); // 注意：DTO叫emotionState，資料庫叫entryEmotion
        // po.setRiskRewardRatio(...) 如果DTO有傳也可以接起來

        // 3. 呼叫 Mapper 寫入資料庫！
        tradeMapper.insertTrade(po);

        log.info("【系統日誌】成功寫入資料庫！資料庫自動生成的 ID 為: {}", po.getId());
    }

    @Override
    public void calculateMonthlyStats(Long userId, String yearMonth) {
        log.info("【系統日誌】執行月底結算！使用者: {}, 月份: {}", userId, yearMonth);
    }

    @Override
    public List<TradeRecordPO> getAllTrades(){
        // 直接呼叫 Mapper 把資料倒出來
        return tradeMapper.getAllTrades();
        }
    }
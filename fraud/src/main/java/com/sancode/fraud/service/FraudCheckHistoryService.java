package com.sancode.fraud.service;

import com.sancode.fraud.dto.FraudCheckHistoryDto;
import com.sancode.fraud.mapper.FraudCheckHistoryMapper;
import com.sancode.fraud.model.FraudCheckHistory;
import com.sancode.fraud.repository.FraudCheckHistoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class FraudCheckHistoryService {

    private final FraudCheckHistoryRepository fraudCheckHistoryRepository;
    private final FraudCheckHistoryMapper fraudCheckHistoryMapper;

    public boolean isFraudelentCutomer(Long customerId) {
//        FraudCheckHistory  fraudCheckHistory= fraudCheckHistoryRepository.findByCustomerId(customerId);
//        return fraudCheckHistoryMapper.toDto(fraudCheckHistory);
        return false;
    }

    public FraudCheckHistoryDto createFraudRecord(FraudCheckHistoryDto checkHistoryDto) {
        FraudCheckHistory fraudCheckHistory = fraudCheckHistoryMapper.toEntity(checkHistoryDto);
        return  fraudCheckHistoryMapper.toDto(fraudCheckHistoryRepository.save(fraudCheckHistory));
    }
}

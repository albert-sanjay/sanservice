package com.sancode.fraud.mapper;

import com.sancode.fraud.dto.FraudCheckHistoryDto;
import com.sancode.fraud.model.FraudCheckHistory;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FraudCheckHistoryMapper {
    FraudCheckHistoryDto toDto(FraudCheckHistory fraudCheckHistory);
    FraudCheckHistory toEntity(FraudCheckHistoryDto checkHistoryDto);
}

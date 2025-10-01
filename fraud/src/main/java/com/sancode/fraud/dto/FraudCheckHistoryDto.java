package com.sancode.fraud.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.mapstruct.Mapper;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraudCheckHistoryDto {
    private Long id;
    @NotBlank(message = "Customer field required")
    private Long customerId;

    @NotNull(message = "Set isFraudster to True/Flase")
    private Boolean isFraudster;

    private LocalDateTime createdAt;
}

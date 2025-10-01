package com.sancode.fraud.controller;

import com.sancode.fraud.dto.response.FraudCheckResponse;
import com.sancode.fraud.service.FraudCheckHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/fraud-check")
@RequiredArgsConstructor
public class FraudCheckHistoryController {

    private final FraudCheckHistoryService fraudCheckHistoryService;

    @GetMapping(path = "{customerId}")
    public ResponseEntity<FraudCheckResponse> isFruadster(@PathVariable("customerId") Long customerId) {
        boolean isFraudulenCustomer = fraudCheckHistoryService.isFraudelentCutomer(customerId);
        return ResponseEntity.ok().body(new FraudCheckResponse(isFraudulenCustomer));
    }
}

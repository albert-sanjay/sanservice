package com.sancode.fraud.repository;

import com.sancode.fraud.model.FraudCheckHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FraudCheckHistoryRepository extends JpaRepository<FraudCheckHistory, Long> {
    FraudCheckHistory findByCustomerId(Long customerId);
    FraudCheckHistory save(FraudCheckHistory checkHistory);
}

package com.sancode.fraud.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "fraud")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class FraudCheckHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long customerId;

    @Column(nullable = false)
    private Boolean isFraudster;

    private LocalDateTime createdAt;
}

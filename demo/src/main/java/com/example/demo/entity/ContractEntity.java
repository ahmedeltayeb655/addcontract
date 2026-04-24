package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "contracts")
@Data
public class ContractEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)  // ← شيل unique
    private String contractId;

    @Column(nullable = false)
    private String contractNumber;

    @Column(nullable = false)
    private String contractName;

    private String contractType;

    @Column(nullable = false)
    private String contractStartDate;

    @Column(nullable = false)
    private String contractEndDate;

    private String creationDate;
    private String createdBy;
    private String lastUpdateDate;
    private String lastUpdatedBy;

    // بيانات إضافية من الـ Headers
    private String clientMsgRef;
    private String timestamp;
    private String systemId;

    @Column(updatable = false)
    private LocalDateTime receivedAt;
}
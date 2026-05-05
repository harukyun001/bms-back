package com.maharu.bms_back.entity;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class TransactionEntity extends BaseEntity {
    int transactionId;
    LocalDate transactionDate;
    int transactionType;
    BigDecimal amount;
    int paymentType;
    String description;
}

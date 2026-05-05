package com.maharu.bms_back.repository;

import com.maharu.bms_back.entity.TransactionEntity;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface TransactionRepository {
    int getLatestTransactionId();
    int registerTransaction(TransactionEntity transactionEntity);
}

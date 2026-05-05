package com.maharu.bms_back.service.Impl;

import com.maharu.bms_back.entity.TransactionEntity;
import com.maharu.bms_back.repository.TransactionRepository;
import com.maharu.bms_back.request.RegisterTransactionRequest;
import com.maharu.bms_back.response.RegisterTransactionResponse;
import com.maharu.bms_back.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class TransactionServiceImpl implements TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Override
    public RegisterTransactionResponse registerTransaction(RegisterTransactionRequest request) {
        TransactionEntity transactionEntity = getTransactionEntity(request);
        int result = transactionRepository.registerTransaction(transactionEntity);
        RegisterTransactionResponse response = new RegisterTransactionResponse();
        if (result > 0) {
            response.setStatus(200);
            response.setMessage("Transaction registered successfully");
        } else {
            response.setStatus(500);
            response.setMessage("Failed to register transaction");
        }
        return response;
    }

    private TransactionEntity getTransactionEntity(RegisterTransactionRequest request) {
        TransactionEntity transactionEntity = new TransactionEntity();
        int latestId = transactionRepository.getLatestTransactionId();
        transactionEntity.setTransactionId(latestId + 1);
        transactionEntity.setTransactionDate(request.getTransactionDate());
        transactionEntity.setTransactionType(request.getTransactionType());
        transactionEntity.setAmount(request.getAmount());
        transactionEntity.setPaymentType(request.getPaymentType());
        transactionEntity.setDescription(request.getDescription());
        transactionEntity.setCreatedAt(LocalDateTime.now());
        transactionEntity.setCreatedAt(LocalDateTime.now());
        return transactionEntity;
    }
}

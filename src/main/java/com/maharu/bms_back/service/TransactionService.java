package com.maharu.bms_back.service;

import com.maharu.bms_back.request.RegisterTransactionRequest;
import com.maharu.bms_back.response.RegisterTransactionResponse;

public interface TransactionService {
    RegisterTransactionResponse registerTransaction(RegisterTransactionRequest request);
}

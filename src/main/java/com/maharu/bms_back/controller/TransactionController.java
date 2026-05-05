package com.maharu.bms_back.controller;

import com.maharu.bms_back.request.RegisterTransactionRequest;
import com.maharu.bms_back.response.RegisterTransactionResponse;
import com.maharu.bms_back.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/register")
    public RegisterTransactionResponse registerTransaction(@RequestBody @Valid RegisterTransactionRequest request, Errors error) {
        RegisterTransactionResponse response = new RegisterTransactionResponse();
        if (error.hasErrors()) {
            response.setStatus(400);
            response.setMessage(error.getAllErrors().get(0).getDefaultMessage());
            return response;
        }
        return transactionService.registerTransaction(request);
    }
}

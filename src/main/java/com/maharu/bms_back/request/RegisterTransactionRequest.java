package com.maharu.bms_back.request;

import com.maharu.bms_back.constant.Message;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
public class RegisterTransactionRequest {
    @NotNull(message = Message.INVALID_INPUT)
    LocalDate transactionDate;
    @NotNull(message = Message.INVALID_INPUT)
    int transactionType;
    @NotNull(message = Message.INVALID_INPUT)
    @Positive(message = Message.INVALID_INPUT)
    BigDecimal amount;
    @NotNull(message = Message.INVALID_INPUT)
    int paymentType;
    String description;
}

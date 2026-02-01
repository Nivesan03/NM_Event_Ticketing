package com.ticketing.payment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private String transactionId;
    private String status; // SUCCESS, FAILED, PENDING
    private BigDecimal amount;
    private String message;
    private Long bookingId;
}


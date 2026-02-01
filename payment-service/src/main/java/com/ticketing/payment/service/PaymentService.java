package com.ticketing.payment.service;

import com.ticketing.payment.dto.PaymentRequest;
import com.ticketing.payment.dto.PaymentResponse;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PaymentService {

    public PaymentResponse processPayment(PaymentRequest request) {
        // Mock payment processing
        // In real scenario, this would integrate with payment gateway like Stripe, PayPal, Razorpay etc.

        try {
            // Simulate payment processing delay
            Thread.sleep(1000);

            // Mock validation
            if (request.getAmount().doubleValue() <= 0) {
                return new PaymentResponse(
                        null,
                        "FAILED",
                        request.getAmount(),
                        "Invalid payment amount",
                        request.getBookingId()
                );
            }

            // Generate transaction ID
            String transactionId = "TXN-" + UUID.randomUUID().toString();

            // Mock successful payment
            return new PaymentResponse(
                    transactionId,
                    "SUCCESS",
                    request.getAmount(),
                    "Payment processed successfully",
                    request.getBookingId()
            );

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return new PaymentResponse(
                    null,
                    "FAILED",
                    request.getAmount(),
                    "Payment processing failed: " + e.getMessage(),
                    request.getBookingId()
            );
        }
    }

    public PaymentResponse getPaymentStatus(String transactionId) {
        // Mock payment status check
        return new PaymentResponse(
                transactionId,
                "SUCCESS",
                null,
                "Payment status retrieved",
                null
        );
    }
}


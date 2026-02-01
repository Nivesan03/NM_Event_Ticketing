package com.ticketing.notification.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingNotification implements Serializable {
    private Long bookingId;
    private Long userId;
    private String userEmail;
    private Long eventId;
    private String eventName;
    private Integer numberOfTickets;
    private String transactionId;
    private String message;
}


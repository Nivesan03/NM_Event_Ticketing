package com.ticketing.booking.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingNotification {
    private Long bookingId;
    private Long userId;
    private String userEmail;
    private Long eventId;
    private String eventName;
    private Integer numberOfTickets;
    private String transactionId;
    private String message;
}


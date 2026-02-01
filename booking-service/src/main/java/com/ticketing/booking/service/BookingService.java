package com.ticketing.booking.service;

import com.ticketing.booking.client.EventClient;
import com.ticketing.booking.client.PaymentClient;
import com.ticketing.booking.config.RabbitMQConfig;
import com.ticketing.booking.dto.*;
import com.ticketing.booking.entity.Booking;
import com.ticketing.booking.entity.Ticket;
import com.ticketing.booking.repository.BookingRepository;
import com.ticketing.booking.repository.TicketRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class BookingService {

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private EventClient eventClient;

    @Autowired
    private PaymentClient paymentClient;

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Transactional
    public Booking createBooking(BookingRequest request, Long userId) {
        // Step 1: Get event details using Feign Client
        EventDTO event = eventClient.getEventById(request.getEventId());

        if (event == null) {
            throw new RuntimeException("Event not found");
        }

        if (event.getAvailableSeats() < request.getNumberOfTickets()) {
            throw new RuntimeException("Not enough seats available");
        }

        // Step 2: Calculate total amount
        BigDecimal totalAmount = event.getPrice().multiply(BigDecimal.valueOf(request.getNumberOfTickets()));

        // Step 3: Create booking with PENDING status
        Booking booking = new Booking();
        booking.setUserId(userId);
        booking.setEventId(request.getEventId());
        booking.setNumberOfTickets(request.getNumberOfTickets());
        booking.setTotalAmount(totalAmount);
        booking.setStatus("PENDING");

        Booking savedBooking = bookingRepository.save(booking);

        // Step 4: Process payment using Feign Client
        PaymentRequest paymentRequest = new PaymentRequest(
                savedBooking.getId(),
                userId,
                totalAmount,
                request.getPaymentMethod(),
                request.getCardNumber(),
                request.getCardHolderName(),
                request.getCvv(),
                request.getExpiryDate()
        );

        PaymentResponse paymentResponse = paymentClient.processPayment(paymentRequest);

        if (!"SUCCESS".equals(paymentResponse.getStatus())) {
            savedBooking.setStatus("CANCELLED");
            bookingRepository.save(savedBooking);
            throw new RuntimeException("Payment failed: " + paymentResponse.getMessage());
        }

        // Step 5: Update booking with transaction ID and CONFIRMED status
        savedBooking.setTransactionId(paymentResponse.getTransactionId());
        savedBooking.setStatus("CONFIRMED");
        savedBooking = bookingRepository.save(savedBooking);

        // Step 6: Update available seats in Event Service
        Integer newAvailableSeats = event.getAvailableSeats() - request.getNumberOfTickets();
        eventClient.updateAvailableSeats(request.getEventId(), newAvailableSeats);

        // Step 7: Generate tickets
        List<Ticket> tickets = generateTickets(savedBooking);
        ticketRepository.saveAll(tickets);

        // Step 8: Send notification via RabbitMQ (Asynchronous)
        BookingNotification notification = new BookingNotification(
                savedBooking.getId(),
                userId,
                "user@example.com", // In real app, fetch from User Service
                event.getId(),
                event.getName(),
                request.getNumberOfTickets(),
                paymentResponse.getTransactionId(),
                "Your booking has been confirmed!"
        );

        rabbitTemplate.convertAndSend(RabbitMQConfig.BOOKING_QUEUE, notification);

        return savedBooking;
    }

    private List<Ticket> generateTickets(Booking booking) {
        List<Ticket> tickets = new ArrayList<>();

        for (int i = 0; i < booking.getNumberOfTickets(); i++) {
            Ticket ticket = new Ticket();
            ticket.setTicketNumber("TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
            ticket.setBookingId(booking.getId());
            ticket.setUserId(booking.getUserId());
            ticket.setEventId(booking.getEventId());
            ticket.setSeatNumber("SEAT-" + (i + 1));
            ticket.setStatus("ACTIVE");
            tickets.add(ticket);
        }

        return tickets;
    }

    public Booking getBookingById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
    }

    public List<Booking> getBookingsByUserId(Long userId) {
        return bookingRepository.findByUserId(userId);
    }

    public List<Ticket> getTicketsByBookingId(Long bookingId) {
        return ticketRepository.findByBookingId(bookingId);
    }

    public List<Ticket> getTicketsByUserId(Long userId) {
        return ticketRepository.findByUserId(userId);
    }

    @Transactional
    public Booking cancelBooking(Long bookingId) {
        Booking booking = getBookingById(bookingId);

        if (!"CONFIRMED".equals(booking.getStatus())) {
            throw new RuntimeException("Only confirmed bookings can be cancelled");
        }

        booking.setStatus("CANCELLED");

        // Update tickets
        List<Ticket> tickets = ticketRepository.findByBookingId(bookingId);
        tickets.forEach(ticket -> ticket.setStatus("CANCELLED"));
        ticketRepository.saveAll(tickets);

        // Restore seats (in real app, add refund logic)
        EventDTO event = eventClient.getEventById(booking.getEventId());
        eventClient.updateAvailableSeats(
                booking.getEventId(),
                event.getAvailableSeats() + booking.getNumberOfTickets()
        );

        return bookingRepository.save(booking);
    }
}


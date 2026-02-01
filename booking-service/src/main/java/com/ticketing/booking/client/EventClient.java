package com.ticketing.booking.client;

import com.ticketing.booking.dto.EventDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "event-service")
public interface EventClient {

    @GetMapping("/api/events/{id}")
    EventDTO getEventById(@PathVariable("id") Long id);

    @PutMapping("/api/events/{id}/seats")
    EventDTO updateAvailableSeats(@PathVariable("id") Long id, @RequestParam("seats") Integer seats);
}


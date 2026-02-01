package com.ticketing.event.service;

import com.ticketing.event.entity.Event;
import com.ticketing.event.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Cacheable(value = "events")
    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    @Cacheable(value = "event", key = "#id")
    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    @CacheEvict(value = "events", allEntries = true)
    public Event createEvent(Event event) {
        event.setCreatedAt(LocalDateTime.now());
        if (event.getAvailableSeats() == null) {
            event.setAvailableSeats(event.getTotalSeats());
        }
        return eventRepository.save(event);
    }

    @CachePut(value = "event", key = "#id")
    @CacheEvict(value = "events", allEntries = true)
    public Event updateEvent(Long id, Event eventDetails) {
        Event event = getEventById(id);

        event.setName(eventDetails.getName());
        event.setDescription(eventDetails.getDescription());
        event.setLocation(eventDetails.getLocation());
        event.setEventDate(eventDetails.getEventDate());
        event.setTotalSeats(eventDetails.getTotalSeats());
        event.setAvailableSeats(eventDetails.getAvailableSeats());
        event.setPrice(eventDetails.getPrice());
        event.setCategory(eventDetails.getCategory());
        event.setOrganizerName(eventDetails.getOrganizerName());
        event.setUpdatedAt(LocalDateTime.now());

        return eventRepository.save(event);
    }

    @CacheEvict(value = {"event", "events"}, allEntries = true)
    public void deleteEvent(Long id) {
        Event event = getEventById(id);
        eventRepository.delete(event);
    }

    public List<Event> getUpcomingEvents() {
        return eventRepository.findByEventDateAfter(LocalDateTime.now());
    }

    public List<Event> getEventsByCategory(String category) {
        return eventRepository.findByCategory(category);
    }

    public List<Event> getEventsByLocation(String location) {
        return eventRepository.findByLocation(location);
    }

    @CachePut(value = "event", key = "#id")
    public Event updateAvailableSeats(Long id, Integer seats) {
        Event event = getEventById(id);
        event.setAvailableSeats(seats);
        return eventRepository.save(event);
    }
}


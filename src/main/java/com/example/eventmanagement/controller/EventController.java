package com.example.eventmanagement.controller;


import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.service.EventService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    // CREATE
    @PostMapping
    public Event createEvent(@Valid @RequestBody Event event) {
        return eventService.createEvent(event);
    }

    @PutMapping("/{id}")
    public Event updateEvent(@PathVariable Long id,
                             @Valid @RequestBody Event event) {
        return eventService.updateEvent(id, event);
    }


    // READ ALL
    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Event getEventById(@PathVariable Long id) {
        return eventService.getEventById(id);
    }

    // UPDATE
//    @PutMapping("/{id}")
//    public Event updateEvent(@PathVariable Long id, @RequestBody Event event) {
//        return eventService.updateEvent(id, event);
//    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }
}

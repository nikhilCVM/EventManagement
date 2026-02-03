package com.example.eventmanagement.service;

import com.example.eventmanagement.exception.EventNotFoundException;
import com.example.eventmanagement.model.Event;
import com.example.eventmanagement.repository.EventRepository;
import com.example.eventmanagement.service.impl.EventServiceImpl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @InjectMocks
    private EventServiceImpl eventService;

    @Test
    void createEvent_shouldSaveAndReturnEvent() {
        Event event = new Event(
                "Java Meetup",
                "Bangalore",
                LocalDate.now(),
                "Testing event"
        );

        when(eventRepository.save(event)).thenReturn(event);

        Event savedEvent = eventService.createEvent(event);

        assertNotNull(savedEvent);
        assertEquals("Java Meetup", savedEvent.getName());
        verify(eventRepository, times(1)).save(event);
    }

    @Test
    void getEventById_whenEventExists_shouldReturnEvent() {
        Event event = new Event(
                "Spring Boot Conf",
                "Hyderabad",
                LocalDate.now(),
                "Conference"
        );
        event.setId(1L);

        when(eventRepository.findById(1L))
                .thenReturn(Optional.of(event));

        Event found = eventService.getEventById(1L);

        assertEquals(1L, found.getId());
        assertEquals("Spring Boot Conf", found.getName());
    }

    @Test
    void getEventById_whenEventDoesNotExist_shouldThrowException() {
        when(eventRepository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(EventNotFoundException.class,
                () -> eventService.getEventById(99L));
    }
}


package com.eventos.service;

import com.eventos.entities.Event;
import com.eventos.repository.InMemoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica para gestionar eventos.
@Service
public class EventService {
    private final InMemoryRepository repo;

    public EventService(InMemoryRepository repo) {
        this.repo = repo;
    }

    public Event registrarEvento(Event e) {
        return repo.guardarEvento(e);
    }

    public List<Event> listarEventos() {
        return repo.listarEventos();
    }
}

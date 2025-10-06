package com.eventos.repository;

import com.eventos.entities.Event;
import com.eventos.entities.Student;
import org.springframework.stereotype.Repository;

import java.util.*;

// Almacena datos en memoria (sin base de datos).
@Repository
public class InMemoryRepository {

    private final List<Event> eventos = new ArrayList<>();
    private final List<Student> estudiantes = new ArrayList<>();

    // ---- Eventos ----
    public Event guardarEvento(Event e) {
        eventos.add(e);
        return e;
    }

    public List<Event> listarEventos() {
        return eventos;
    }

    public Optional<Event> buscarEvento(Long id) {
        return eventos.stream().filter(e -> e.getId().equals(id)).findFirst();
    }

    // ---- Estudiantes ----
    public Student guardarEstudiante(Student s) {
        estudiantes.add(s);
        return s;
    }

    public List<Student> listarEstudiantes() {
        return estudiantes;
    }

    public Optional<Student> buscarEstudiante(Long id) {
        return estudiantes.stream().filter(s -> s.getId().equals(id)).findFirst();
    }
}

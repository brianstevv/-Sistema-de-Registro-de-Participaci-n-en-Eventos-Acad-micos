package com.eventos.service;

import com.eventos.entities.Event;
import com.eventos.entities.Student;
import com.eventos.repository.InMemoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

// Lógica para estudiantes e inscripciones.
@Service
public class StudentService {
    private final InMemoryRepository repo;

    public StudentService(InMemoryRepository repo) {
        this.repo = repo;
    }

    public Student registrarEstudiante(Student s) {
        return repo.guardarEstudiante(s);
    }

    public List<Student> listarEstudiantes() {
        return repo.listarEstudiantes();
    }

    public String inscribirEstudiante(Long idEstudiante, Long idEvento) {
        var estudiante = repo.buscarEstudiante(idEstudiante);
        var evento = repo.buscarEvento(idEvento);

        if (estudiante.isPresent() && evento.isPresent()) {
            estudiante.get().agregarEvento(evento.get());
            return "Inscripción realizada correctamente";
        }
        return "Error: estudiante o evento no encontrado";
    }

    public List<Event> eventosDeEstudiante(Long idEstudiante) {
        return repo.buscarEstudiante(idEstudiante)
                   .map(Student::getEventos)
                   .orElse(List.of());
    }
}

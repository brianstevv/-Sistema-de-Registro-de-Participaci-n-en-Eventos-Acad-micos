package com.eventos.controller;

import com.eventos.entities.Event;
import com.eventos.entities.Student;
import com.eventos.service.EventService;
import com.eventos.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Endpoints del sistema (REST).
@RestController
@RequestMapping("/api")
public class EventController {

    private final EventService eventService;
    private final StudentService studentService;

    public EventController(EventService eventService, StudentService studentService) {
        this.eventService = eventService;
        this.studentService = studentService;
    }

    // Registrar evento
    @PostMapping("/eventos")
    public ResponseEntity<Event> registrarEvento(@RequestBody Event e) {
        return ResponseEntity.ok(eventService.registrarEvento(e));
    }

    // Registrar estudiante
    @PostMapping("/estudiantes")
    public ResponseEntity<Student> registrarEstudiante(@RequestBody Student s) {
        return ResponseEntity.ok(studentService.registrarEstudiante(s));
    }

    // Inscribir estudiante a evento
    @PostMapping("/inscribir/{idEstudiante}/{idEvento}")
    public ResponseEntity<String> inscribir(@PathVariable Long idEstudiante, @PathVariable Long idEvento) {
        return ResponseEntity.ok(studentService.inscribirEstudiante(idEstudiante, idEvento));
    }

    // Eventos por estudiante
    @GetMapping("/estudiantes/{id}/eventos")
    public ResponseEntity<List<Event>> eventosDeEstudiante(@PathVariable Long id) {
        return ResponseEntity.ok(studentService.eventosDeEstudiante(id));
    }

    // Listar todos los eventos
    @GetMapping("/eventos")
    public ResponseEntity<List<Event>> listarEventos() {
        return ResponseEntity.ok(eventService.listarEventos());
    }
}

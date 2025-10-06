package com.eventos.entities;

import java.util.ArrayList;
import java.util.List;

// Representa un estudiante y sus participaciones.
public class Student {
    private Long id;
    private String nombre;
    private String correo;
    private List<Event> eventos = new ArrayList<>();

    public Student() {}

    public Student(Long id, String nombre, String correo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public List<Event> getEventos() { return eventos; }
    public void agregarEvento(Event e) { eventos.add(e); }
}

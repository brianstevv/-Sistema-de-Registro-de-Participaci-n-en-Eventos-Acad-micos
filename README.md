# Sistema de Registro de Participación en Eventos Académicos (Problema 2)

Proyecto anónimo (sin autor). Java + Spring Boot. Almacena datos en memoria (sin base de datos).

## Estructura
- **entities**: `Event`, `Student`
- **repository**: `InMemoryRepository`
- **service**: `EventService`, `StudentService`
- **controller**: `EventController`

## Endpoints
- POST `/api/eventos` — Registrar evento
- POST `/api/estudiantes` — Registrar estudiante
- POST `/api/inscribir/{idEstudiante}/{idEvento}` — Inscribir estudiante en evento
- GET `/api/estudiantes/{id}/eventos` — Consultar eventos de un estudiante
- GET `/api/eventos` — Listar todos los eventos

## Ejecución
```bash
mvn spring-boot:run
# Servidor: http://localhost:8080
```

## POO
Encapsulamiento: atributos privados y getters/setters.  
Abstracción: servicios ocultan detalles; controlador solo invoca.  
Herencia: posible clase base y subclases (no implementado).  
Polimorfismo: subclases podrían redefinir métodos comunes.

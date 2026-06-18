package cl.duocuc.tareaspendientes.controller;

import cl.duocuc.tareaspendientes.model.Tarea;
import cl.duocuc.tareaspendientes.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tareas")
@Validated
public class TareaController {

    @Autowired
    private TareaService service;

    @GetMapping
    public List<Tarea> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Tarea> agregar(@Valid @RequestBody Tarea t) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.agregar(t));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminar(@PathVariable int id) {
        service.eliminar(id);
        return ResponseEntity.ok("Tarea eliminada");
    }
}

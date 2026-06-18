package cl.duocuc.bibliotecaduoc.controller;

import cl.duocuc.bibliotecaduoc.model.Libro;
import cl.duocuc.bibliotecaduoc.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libro")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<Libro> listarLibro() {
        return libroService.listarLibro();
    }

    @PostMapping
    public ResponseEntity<?> agregarLibro(@RequestBody Libro Libro){
        Libro LibroNuevo = libroService.saveLibro(Libro);

        return ResponseEntity.status(HttpStatus.CREATED).body("libro nuevo");
    }
}
package com.example.sistemagestionproductos.controller;

import com.example.sistemagestionproductos.model.Producto;
import com.example.sistemagestionproductos.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
@Validated
public class ProductoController {

    @Autowired
    private ProductoService service;

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity<Producto> agregar(@Valid @RequestBody Producto p) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.agregar(p));
    }

    @DeleteMapping("/{nombre}")
    public ResponseEntity<String> eliminar(@PathVariable String nombre) {
        service.eliminar(nombre);
        return ResponseEntity.ok("Producto eliminado");
    }


}
package com.example.sistemagestionproductos.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class Producto {

    @NotBlank(message = "El nombre no puede estar vacio")
    private String nombre;

    @NotNull(message = "El precio es obligatorio")
    private Double precio;

    @NotBlank(message = "La categoría no puede estar vacia")
    private String categoria;
}


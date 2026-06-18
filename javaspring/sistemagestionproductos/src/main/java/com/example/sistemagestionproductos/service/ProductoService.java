package com.example.sistemagestionproductos.service;

import com.example.sistemagestionproductos.model.Producto;
import com.example.sistemagestionproductos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository repo;

    public List<Producto> listar() {
        return repo.obtenerProductos();
    }

    public Producto agregar(Producto p) {
        return repo.guardar(p);
    }

    public void eliminar(String nombre) {
        repo.eliminar(nombre);
    }
}
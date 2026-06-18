package com.example.sistemagestionproductos.repository;
import com.example.sistemagestionproductos.model.Producto;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepository {

    private List<Producto> lista = new ArrayList<>();

    public List<Producto> obtenerProductos() {
        return lista;
    }

    public Producto guardar(Producto p) {
        lista.add(p);
        return p;
    }

    public void eliminar(String nombre) {
        lista.removeIf(p -> p.getNombre().equals(nombre));
    }
}

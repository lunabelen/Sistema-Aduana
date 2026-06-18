

package cl.duocuc.bibliotecaduoc.service;

import cl.duocuc.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibroService {

    public List<Libro> listarLibro() {
        List<Libro> libros = new ArrayList<>();

        libros.add(new Libro(1L, "El Principito", "Antoine de Saint-Exupéry"));
        libros.add(new Libro(2L, "Harry Potter", "J.K. Rowling"));

        return libros;
    }
    public Libro saveLibro(Libro libro) {
        return libro;
    }

}

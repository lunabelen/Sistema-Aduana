package cl.duocuc.tareaspendientes.repository;

import cl.duocuc.tareaspendientes.model.Tarea;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class TareaRepository {

    private List<Tarea> listaTareas = new ArrayList<>();

    public List<Tarea> getListaTareas() {
        return listaTareas;
    }
    public Tarea addTarea(Tarea t){
        listaTareas.add(t);
        return t;
    }

    public void delListaTareas(int id) {
        listaTareas.removeIf( t -> t.getId() == id);
    }
}

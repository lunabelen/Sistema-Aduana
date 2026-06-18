package cl.duocuc.tareaspendientes.service;

import cl.duocuc.tareaspendientes.model.Tarea;
import cl.duocuc.tareaspendientes.repository.TareaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TareaService {
    @Autowired
    private TareaRepository repo;
    public List<Tarea> listar(){
        return repo.getListaTareas();
    }
    public Tarea agregar(Tarea t){
        return  repo.addTarea(t);
    }
    public void eliminar(int id){
        repo.delListaTareas(id);
    }

}
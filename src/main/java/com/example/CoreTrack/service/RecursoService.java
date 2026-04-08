package com.example.CoreTrack.service;

import com.example.CoreTrack.model.Recurso;
import com.example.CoreTrack.repository.RecursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecursoService {

    @Autowired
    private RecursoRepository recursoRepository;

    public Recurso saveRecurso(Recurso recurso) {
        return recursoRepository.registrarRecurso(recurso);
    }

    public List<Recurso> getRecurso() {
        return recursoRepository.consultarTodos();
    }

    public Boolean updateRecurso(String nombre, int cantidad, boolean disponible) {
        return recursoRepository.modificarRecurso(nombre, cantidad, disponible);
    }

    public Boolean deleteRecurso(String nombre) {
        return recursoRepository.eliminarRecurso(nombre);
    }
}

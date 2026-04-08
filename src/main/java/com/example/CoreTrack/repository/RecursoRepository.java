package com.example.CoreTrack.repository;

import com.example.CoreTrack.model.Recurso;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class RecursoRepository {

    private List<Recurso> listaRecursos = new ArrayList<>();

    public Recurso registrarRecurso(Recurso recurso) {
        listaRecursos.add(recurso);
        return recurso;
    }

    public List<Recurso> consultarTodos() {
        return listaRecursos;
    }

    public Recurso buscarPorNombre(String nombre) {
        for (Recurso recurso : listaRecursos) {
            if (recurso.getNombre().equalsIgnoreCase(nombre)) {
                return recurso;
            }
        }
        return null;
    }

    public boolean modificarRecurso(String nombreBuscar, int nuevaCantidad, boolean nuevaDisponibilidad) {
        Recurso recursoEncontrado = buscarPorNombre(nombreBuscar);

        if (recursoEncontrado != null) {
            recursoEncontrado.setCantidad(nuevaCantidad);
            recursoEncontrado.setDisponible(nuevaDisponibilidad);
            return true;
        }
        return false;
    }

    public boolean eliminarRecurso(String nombreAEliminar) {
        Recurso recursoEncontrado = buscarPorNombre(nombreAEliminar);

        if (recursoEncontrado != null) {
            listaRecursos.remove(recursoEncontrado);
            return true;
        }
        return false;
    }
}

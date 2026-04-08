package com.example.CoreTrack.controller;

import com.example.CoreTrack.model.Recurso;
import com.example.CoreTrack.service.RecursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/recursos")
public class RecursoController {

    @Autowired
    private RecursoService recursoService;

    @PostMapping
    public Recurso registrarRecurso(@RequestBody Recurso recurso) {
        return recursoService.saveRecurso(recurso);
    }

    @GetMapping
    public List<Recurso> consultarTodos() {
        return recursoService.getRecurso();
    }

    @PutMapping
    public Boolean modificarRecurso(@RequestParam String nombre,
                                    @RequestParam int cantidad,
                                    @RequestParam boolean disponible) {
        return recursoService.updateRecurso(nombre, cantidad, disponible);
    }

    @DeleteMapping
    public Boolean eliminarRecurso(@PathVariable String nombre) {
        return recursoService.deleteRecurso(nombre);
    }
}

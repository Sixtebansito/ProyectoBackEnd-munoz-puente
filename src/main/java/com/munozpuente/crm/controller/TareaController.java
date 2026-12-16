package com.munozpuente.crm.controller;

import com.munozpuente.crm.model.Tarea;
import com.munozpuente.crm.service.TareaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tareas")
public class TareaController {
    private final TareaService service;

    @GetMapping
    public List<Tarea> verTodos() {
        return service.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarea> traerUno(@PathVariable int id) {
        return ResponseEntity.of(service.traerUno(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Tarea guardar(@RequestBody Tarea datos) {
        return service.guardar(datos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarea> editar(@PathVariable int id, @RequestBody Tarea datos) {
        return ResponseEntity.of(service.editar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/usuario/{usuarioId}")
    public List<Tarea> porUsuario(@PathVariable int usuarioId) {
        return service.porUsuario(usuarioId);
    }

    @GetMapping("/vencidas")
    public List<Tarea> vencidas() {
        return service.vencidas();
    }
}

package com.munozpuente.crm.controller;

import com.munozpuente.crm.model.Nota;
import com.munozpuente.crm.service.NotaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/notas")
public class NotaController {
    private final NotaService service;

    @GetMapping
    public List<Nota> verTodos() {
        return service.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Nota> traerUno(@PathVariable int id) {
        return ResponseEntity.of(service.traerUno(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Nota guardar(@RequestBody Nota datos) {
        return service.guardar(datos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Nota> editar(@PathVariable int id, @RequestBody Nota datos) {
        return ResponseEntity.of(service.editar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/contacto/{contactoId}")
    public List<Nota> porContacto(@PathVariable int contactoId) {
        return service.porContacto(contactoId);
    }

    @GetMapping("/negocio/{negocioId}")
    public List<Nota> porNegocio(@PathVariable int negocioId) {
        return service.porNegocio(negocioId);
    }
}

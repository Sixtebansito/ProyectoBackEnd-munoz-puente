package com.munozpuente.crm.controller;

import com.munozpuente.crm.model.Negocio;
import com.munozpuente.crm.model.EtapaNegocio;
import com.munozpuente.crm.service.NegocioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/negocios")
public class NegocioController {
    private final NegocioService service;

    @GetMapping
    public List<Negocio> verTodos() {
        return service.traerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Negocio> traerUno(@PathVariable int id) {
        return ResponseEntity.of(service.traerUno(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Negocio guardar(@RequestBody Negocio datos) {
        return service.guardar(datos);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Negocio> editar(@PathVariable int id, @RequestBody Negocio datos) {
        return ResponseEntity.of(service.editar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        return service.eliminar(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/etapa/{etapa}")
    public List<Negocio> porEtapa(@PathVariable EtapaNegocio etapa) {
        return service.porEtapa(etapa);
    }

    @PatchMapping("/{id}/etapa/{etapa}")
    public ResponseEntity<Negocio> cambiarEtapa(@PathVariable int id, @PathVariable EtapaNegocio etapa) {
        return ResponseEntity.of(service.cambiarEtapa(id, etapa));
    }

    @GetMapping("/pipeline")
    public Map<EtapaNegocio, Long> pipeline() {
        return service.pipeline();
    }
}

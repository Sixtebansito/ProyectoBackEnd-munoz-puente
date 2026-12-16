package com.munozpuente.crm.controller;

import com.munozpuente.crm.model.Empresa;
import com.munozpuente.crm.service.EmpresaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/empresas")
public class EmpresaController {

    private final EmpresaService empresaService;

    public EmpresaController(EmpresaService empresaService) {
        this.empresaService = empresaService;
    }

    // LISTAR TODOS
    @GetMapping
    public List<Empresa> verTodos() {
        return empresaService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Empresa> traerUno(@PathVariable int id) {
        return empresaService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREAR UNO
    @PostMapping
    public ResponseEntity<Empresa> guardar(@RequestBody Empresa empresa) {
        Empresa nueva = empresaService.guardar(empresa);
        return new ResponseEntity<>(nueva, HttpStatus.CREATED);
    }

    // EDITAR UNO
    @PutMapping("/{id}")
    public ResponseEntity<Empresa> editar(@PathVariable int id, @RequestBody Empresa empresa) {
        return empresaService.editar(id, empresa)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR UNO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (empresaService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CASO: BUSCAR EMPRESAS POR NOMBRE
    @GetMapping("/buscar")
    public List<Empresa> buscar(@RequestParam String nombre) {
        return empresaService.buscarPorNombre(nombre);
    }
}

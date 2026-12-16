package com.munozpuente.crm.controller;

import com.munozpuente.crm.model.Contacto;
import com.munozpuente.crm.service.ContactoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
public class ContactoController {

    private final ContactoService contactoService;

    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }

    // LISTAR TODOS
    @GetMapping
    public List<Contacto> verTodos() {
        return contactoService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Contacto> traerUno(@PathVariable int id) {
        return contactoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREAR UNO
    @PostMapping
    public ResponseEntity<Contacto> guardar(@RequestBody Contacto contacto) {
        Contacto nuevo = contactoService.guardar(contacto);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    // EDITAR UNO
    @PutMapping("/{id}")
    public ResponseEntity<Contacto> editar(@PathVariable int id, @RequestBody Contacto contacto) {
        return contactoService.editar(id, contacto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR UNO
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (contactoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // CASO: CONTACTOS EN UN ESTADO DEL CICLO DE VIDA
    @GetMapping("/estado/{estado}")
    public List<Contacto> porEstado(@PathVariable String estado) {
        return contactoService.porEstado(estado);
    }

    // CASO: CONTACTOS DE UNA EMPRESA
    @GetMapping("/empresa/{empresaId}")
    public List<Contacto> porEmpresa(@PathVariable int empresaId) {
        return contactoService.porEmpresa(empresaId);
    }
}

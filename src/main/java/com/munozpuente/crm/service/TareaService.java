package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Tarea;
import com.munozpuente.crm.model.EstadoTarea;
import com.munozpuente.crm.repository.TareaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TareaService {
    private final TareaRepository repository;

    public List<Tarea> traerTodos() {
        return repository.findAll();
    }

    public Optional<Tarea> traerUno(int id) {
        return repository.findById(id);
    }

    public Tarea guardar(Tarea nuevo) {
        nuevo.setId(0);
        return repository.save(nuevo);
    }

    @Transactional
    public Optional<Tarea> editar(int id, Tarea datos) {
        return repository.findById(id).map(actual -> {
            actual.setTitulo(datos.getTitulo());
            actual.setDescripcion(datos.getDescripcion());
            actual.setTipo(datos.getTipo());
            actual.setEstado(datos.getEstado());
            actual.setPrioridad(datos.getPrioridad());
            actual.setFechaVencimiento(datos.getFechaVencimiento());
            actual.setAsignadoA(datos.getAsignadoA());
            actual.setContacto(datos.getContacto());
            actual.setNegocio(datos.getNegocio());
            return actual;
        });
    }

    @Transactional
    public boolean eliminar(int id) {
        return repository.findById(id).map(actual -> {
            repository.delete(actual);
            return true;
        }).orElse(false);
    }

    public List<Tarea> porUsuario(int usuarioId) {
        return repository.findByAsignadoAId(usuarioId);
    }

    public List<Tarea> vencidas() {
        return repository.findByFechaVencimientoBeforeAndEstadoNot(LocalDate.now(), EstadoTarea.COMPLETADA);
    }
}

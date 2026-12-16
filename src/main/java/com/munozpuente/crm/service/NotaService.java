package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Nota;
import com.munozpuente.crm.repository.NotaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NotaService {
    private final NotaRepository repository;

    public List<Nota> traerTodos() {
        return repository.findAll();
    }

    public Optional<Nota> traerUno(int id) {
        return repository.findById(id);
    }

    public Nota guardar(Nota nuevo) {
        nuevo.setId(0);
        return repository.save(nuevo);
    }

    @Transactional
    public Optional<Nota> editar(int id, Nota datos) {
        return repository.findById(id).map(actual -> {
            actual.setContenido(datos.getContenido());
            actual.setAutor(datos.getAutor());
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

    public List<Nota> porContacto(int contactoId) {
        return repository.findByContactoIdOrderByFechaCreacionDesc(contactoId);
    }

    public List<Nota> porNegocio(int negocioId) {
        return repository.findByNegocioIdOrderByFechaCreacionDesc(negocioId);
    }
}

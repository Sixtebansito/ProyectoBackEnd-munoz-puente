package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Negocio;
import com.munozpuente.crm.repository.NegocioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NegocioService {
    private static final List<String> ETAPAS = List.of("CALIFICACION", "REUNION_AGENDADA",
            "PROPUESTA_ENVIADA", "NEGOCIACION", "GANADO", "PERDIDO");

    private void validarEtapa(String etapa) {
        if (etapa == null || !ETAPAS.contains(etapa)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Etapa inválida");
        }
    }

    private final NegocioRepository repository;

    public List<Negocio> traerTodos() {
        return repository.findAll();
    }

    public Optional<Negocio> traerUno(int id) {
        return repository.findById(id);
    }

    public Negocio guardar(Negocio nuevo) {
        validarEtapa(nuevo.getEtapa());
        nuevo.setId(0);
        return repository.save(nuevo);
    }

    @Transactional
    public Optional<Negocio> editar(int id, Negocio datos) {
        validarEtapa(datos.getEtapa());
        return repository.findById(id).map(actual -> {
            actual.setNombre(datos.getNombre());
            actual.setMonto(datos.getMonto());
            actual.setEtapa(datos.getEtapa());
            actual.setFechaCierreEstimada(datos.getFechaCierreEstimada());
            actual.setContacto(datos.getContacto());
            actual.setEmpresa(datos.getEmpresa());
            actual.setPropietario(datos.getPropietario());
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

    public List<Negocio> porEtapa(String etapa) {
        validarEtapa(etapa);
        return repository.findByEtapa(etapa);
    }

    @Transactional
    public Optional<Negocio> cambiarEtapa(int id, String etapa) {
        validarEtapa(etapa);
        return repository.findById(id).map(negocio -> {
            negocio.setEtapa(etapa);
            return negocio;
        });
    }

    public Map<String, Long> pipeline() {
        Map<String, Long> resumen = new LinkedHashMap<>();
        for (String etapa : ETAPAS) {
            resumen.put(etapa, 0L);
        }
        repository.contarPorEtapa().forEach(c -> resumen.put(c.getEtapa(), c.getCantidad()));
        return resumen;
    }
}

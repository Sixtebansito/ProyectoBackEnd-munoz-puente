package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Negocio;
import com.munozpuente.crm.model.EtapaNegocio;
import com.munozpuente.crm.repository.NegocioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumMap;
import java.util.Map;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class NegocioService {
    private final NegocioRepository repository;

    public List<Negocio> traerTodos() {
        return repository.findAll();
    }

    public Optional<Negocio> traerUno(int id) {
        return repository.findById(id);
    }

    public Negocio guardar(Negocio nuevo) {
        nuevo.setId(0);
        return repository.save(nuevo);
    }

    @Transactional
    public Optional<Negocio> editar(int id, Negocio datos) {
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

    public List<Negocio> porEtapa(EtapaNegocio etapa) {
        return repository.findByEtapa(etapa);
    }

    @Transactional
    public Optional<Negocio> cambiarEtapa(int id, EtapaNegocio etapa) {
        return repository.findById(id).map(negocio -> {
            negocio.setEtapa(etapa);
            return negocio;
        });
    }

    public Map<EtapaNegocio, Long> pipeline() {
        Map<EtapaNegocio, Long> resumen = new EnumMap<>(EtapaNegocio.class);
        for (EtapaNegocio etapa : EtapaNegocio.values()) {
            resumen.put(etapa, 0L);
        }
        repository.contarPorEtapa().forEach(c -> resumen.put(c.getEtapa(), c.getCantidad()));
        return resumen;
    }
}

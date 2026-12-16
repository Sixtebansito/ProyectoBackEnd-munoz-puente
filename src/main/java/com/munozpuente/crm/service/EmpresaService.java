package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Empresa;
import com.munozpuente.crm.repository.EmpresaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmpresaService {
    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }

    // LISTAR TODOS
    public List<Empresa> traerTodos() {
        return empresaRepository.findAll();
    }

    // TRAER UNO
    public Optional<Empresa> traerUno(int id) {
        return empresaRepository.findById(id);
    }

    // GUARDAR
    public Empresa guardar(Empresa empresa) {
        return empresaRepository.save(empresa);
    }

    // EDITAR
    public Optional<Empresa> editar(int id, Empresa empresaActualizada) {
        return empresaRepository.findById(id)
                .map(e -> {
                    e.setNombre(empresaActualizada.getNombre());
                    e.setDominio(empresaActualizada.getDominio());
                    e.setIndustria(empresaActualizada.getIndustria());
                    e.setTelefono(empresaActualizada.getTelefono());
                    e.setCiudad(empresaActualizada.getCiudad());
                    e.setPais(empresaActualizada.getPais());
                    e.setNumeroEmpleados(empresaActualizada.getNumeroEmpleados());
                    e.setPropietario(empresaActualizada.getPropietario());
                    return empresaRepository.save(e);
                });
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (empresaRepository.existsById(id)) {
            empresaRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    // CASO: Buscar empresas por nombre
    public List<Empresa> buscarPorNombre(String nombre) {
        return empresaRepository.findByNombreContainingIgnoreCase(nombre);
    }
}

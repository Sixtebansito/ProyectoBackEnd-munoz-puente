package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Contacto;
import com.munozpuente.crm.repository.ContactoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ContactoService {
    private final ContactoRepository contactoRepository;

    public ContactoService(ContactoRepository contactoRepository) {
        this.contactoRepository = contactoRepository;
    }

    // LISTAR TODOS
    public List<Contacto> traerTodos() {
        return contactoRepository.findAll();
    }

    // TRAER UNO
    public Optional<Contacto> traerUno(int id) {
        return contactoRepository.findById(id);
    }

    // GUARDAR
    public Contacto guardar(Contacto contacto) {
        return contactoRepository.save(contacto);
    }

    // EDITAR
    public Optional<Contacto> editar(int id, Contacto contactoActualizado) {
        return contactoRepository.findById(id)
                .map(c -> {
                    c.setNombre(contactoActualizado.getNombre());
                    c.setApellido(contactoActualizado.getApellido());
                    c.setEmail(contactoActualizado.getEmail());
                    c.setTelefono(contactoActualizado.getTelefono());
                    c.setCargo(contactoActualizado.getCargo());
                    c.setEstado(contactoActualizado.getEstado());
                    c.setEmpresa(contactoActualizado.getEmpresa());
                    c.setPropietario(contactoActualizado.getPropietario());
                    return contactoRepository.save(c);
                });
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (contactoRepository.existsById(id)) {
            contactoRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    // CASO: Contactos en un estado del ciclo de vida
    public List<Contacto> porEstado(String estado) {
        return contactoRepository.findByEstadoIgnoreCase(estado);
    }

    // CASO: Contactos de una empresa
    public List<Contacto> porEmpresa(int empresaId) {
        return contactoRepository.findByEmpresaId(empresaId);
    }
}

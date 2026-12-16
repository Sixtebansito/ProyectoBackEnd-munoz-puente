package com.munozpuente.crm.repository;

import com.munozpuente.crm.model.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ContactoRepository extends JpaRepository<Contacto, Integer> {

    // Contactos en un estado del ciclo de vida (LEAD, CLIENTE, ...)
    List<Contacto> findByEstadoIgnoreCase(String estado);

    // Contactos de una empresa
    List<Contacto> findByEmpresaId(int empresaId);
}

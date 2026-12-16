package com.munozpuente.crm.repository;

import com.munozpuente.crm.model.Empresa;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EmpresaRepository extends JpaRepository<Empresa, Integer> {

    // Empresas cuyo nombre contiene el texto (sin importar mayusculas)
    List<Empresa> findByNombreContainingIgnoreCase(String nombre);
}

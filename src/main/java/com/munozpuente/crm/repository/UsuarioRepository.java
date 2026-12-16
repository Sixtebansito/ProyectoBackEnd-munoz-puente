package com.munozpuente.crm.repository;

import com.munozpuente.crm.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    // Usuarios con activo = true
    List<Usuario> findByActivoTrue();
}

package com.munozpuente.crm.service;

import com.munozpuente.crm.model.Usuario;
import com.munozpuente.crm.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {
    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // LISTAR TODOS
    public List<Usuario> traerTodos() {
        return usuarioRepository.findAll();
    }

    // TRAER UNO
    public Optional<Usuario> traerUno(int id) {
        return usuarioRepository.findById(id);
    }

    // GUARDAR
    public Usuario guardar(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    // EDITAR
    public Optional<Usuario> editar(int id, Usuario usuarioActualizado) {
        return usuarioRepository.findById(id)
                .map(u -> {
                    u.setNombre(usuarioActualizado.getNombre());
                    u.setEmail(usuarioActualizado.getEmail());
                    u.setRol(usuarioActualizado.getRol());
                    u.setActivo(usuarioActualizado.isActivo());
                    return usuarioRepository.save(u);
                });
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }

    // CASO: Usuarios activos
    public List<Usuario> activos() {
        return usuarioRepository.findByActivoTrue();
    }
}

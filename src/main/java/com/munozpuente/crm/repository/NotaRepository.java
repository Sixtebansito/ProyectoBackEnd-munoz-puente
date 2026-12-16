package com.munozpuente.crm.repository;

import com.munozpuente.crm.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotaRepository extends JpaRepository<Nota, Integer> {
    List<Nota> findByContactoIdOrderByFechaCreacionDesc(int contactoId);

    List<Nota> findByNegocioIdOrderByFechaCreacionDesc(int negocioId);
}

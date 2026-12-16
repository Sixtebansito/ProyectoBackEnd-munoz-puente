package com.munozpuente.crm.repository;

import com.munozpuente.crm.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Integer> {
    List<Tarea> findByAsignadoAId(int usuarioId);

    List<Tarea> findByFechaVencimientoBeforeAndEstadoNot(LocalDate fecha, String estado);
}

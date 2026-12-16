package com.munozpuente.crm.repository;

import com.munozpuente.crm.model.Negocio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface NegocioRepository extends JpaRepository<Negocio, Integer> {
    List<Negocio> findByEtapa(String etapa);

    interface Conteo {
        String getEtapa();
        long getCantidad();
    }

    @Query("select n.etapa as etapa, count(n) as cantidad from Negocio n group by n.etapa")
    List<Conteo> contarPorEtapa();
}

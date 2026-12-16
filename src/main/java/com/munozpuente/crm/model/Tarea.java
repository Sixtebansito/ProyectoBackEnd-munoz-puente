package com.munozpuente.crm.model;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "tareas")
public class Tarea {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String titulo;

    @Column(columnDefinition = "text")
    private String descripcion;

    private String tipo;

    @Column(nullable = false)
    private String estado = "PENDIENTE";

    @Column(nullable = false)
    private String prioridad = "MEDIA";

    private LocalDate fechaVencimiento;

    @ManyToOne
    private Usuario asignadoA;

    @ManyToOne
    private Contacto contacto;

    @ManyToOne
    private Negocio negocio;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime fechaCreacion;

    @UpdateTimestamp
    private LocalDateTime fechaActualizacion;
}

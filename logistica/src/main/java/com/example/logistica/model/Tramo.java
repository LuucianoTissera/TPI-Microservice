package com.example.logistica.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Tramo {

    @Id
    private Integer id;
    @Embedded
    private Ubicacion origen;
    @Embedded
    private Ubicacion destino;
    @Enumerated(EnumType.STRING)
    private TipoTramo tipo;
    @Enumerated(EnumType.STRING)
    private EstadoTramo estado;
    private BigDecimal costoAproximado;
    private BigDecimal costoReal;
    private LocalDateTime fHInicio;
    private LocalDateTime fHFin;
    private LocalDateTime fHFinReal;
    
    @ManyToOne
    private Ruta ruta;

    @ManyToOne
    private Camion camion;
}

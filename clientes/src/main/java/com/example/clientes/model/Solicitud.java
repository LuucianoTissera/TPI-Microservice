package com.example.clientes.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Solicitud {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer nro;

    @OneToOne
    private Contenedor contenedor;

    @ManyToOne
    private Cliente cliente;

    private BigDecimal costoEstimado;
    private BigDecimal tiempoEstimado;
    private BigDecimal costoFinal;
    private BigDecimal tiempoFinal;

    @Enumerated(EnumType.STRING)
    private EstadoSolicitud estado;

    private String dirOrigen;
    private BigDecimal latOrigen;
    private BigDecimal lonOrigen;

    private String dirDestino;
    private BigDecimal latDestino;
    private BigDecimal lonDestino;
    
}

package com.example.clientes.model;

import java.math.BigDecimal;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.AttributeOverrides;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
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

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "direccion", column = @Column(name = "origen_direccion")),
        @AttributeOverride(name = "latitud", column = @Column(name = "origen_latitud")),
        @AttributeOverride(name = "longitud", column = @Column(name = "origen_longitud"))
    })
    private Ubicacion origen;

    @Embedded
    @AttributeOverrides({
        @AttributeOverride(name = "direccion", column = @Column(name = "destino_direccion")),
        @AttributeOverride(name = "latitud", column = @Column(name = "destino_latitud")),
        @AttributeOverride(name = "destino", column = @Column(name = "destino_longitud"))
    })
    private Ubicacion destino;

}

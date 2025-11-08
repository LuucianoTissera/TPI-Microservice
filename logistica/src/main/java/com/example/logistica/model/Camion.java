package com.example.logistica.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Camion {

    @Id
    private String dominio;
    private String nombreTransportista;
    private String telefono;
    private BigDecimal capVolumen;
    private BigDecimal capPeso;
    private Boolean disponibilidad;
    private BigDecimal costo;
    
}

package com.example.logistica.model;

import java.math.BigDecimal;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class Ubicacion {
    
    private String direccion;
    private BigDecimal latitud;
    private BigDecimal longitud;
    
}

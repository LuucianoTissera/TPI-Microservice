package com.example.solicitudes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Solicitud {
    
    @Id
    private Integer nro;
    private Integer idContenedor;
    private Integer dniCliente;
    private Float costoEstimado;
    private Float tiempoEstimado;  // ver que tipo de dato
    private Float costoFinal;
    private Float tiempoReal; // ver que tipo de dato
}

package com.example.solicitudes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Ruta {

    @ManyToOne
    private Solicitud solicitud;
    private Integer cantTramos;
    private Integer cantDepositos;
    
}

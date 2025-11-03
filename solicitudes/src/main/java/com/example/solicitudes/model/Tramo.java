package com.example.solicitudes.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Tramo {
    
    private double latOrigen;
    private double longOrigen;
    private double latDestino;
    private double longDestino;
    private String destino;
    private String tipo;
    private String estado;
    private Float costoAproximado;
    private Float costoReal;
    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String domCamion;

    @ManyToOne
    private Ruta ruta;

}

package com.example.camiones.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Camion {
    @Id
    private String dominio;
    private String nombreTransportista;
    private String telefono;
    private float capPeso;
    private Float capVolumen;
    private Boolean disponibilidad;
    private Float costo;
}

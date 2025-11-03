package com.example.solicitudes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Deposito {
    @Id
    private Integer id;
    private String nombre;
    private String direccion;
    private double latitud;
    private double longitud; 
}

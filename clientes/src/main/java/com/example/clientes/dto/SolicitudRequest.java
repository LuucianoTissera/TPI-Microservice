package com.example.clientes.dto;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class SolicitudRequest {
    private Integer dni;
    private String nombre;
    private String apellido;
    private String correo;
    private BigDecimal peso;
    private BigDecimal volumen;
    private BigDecimal costoEstimado;
    private BigDecimal tiempoEstimado;
    private String dirOrigen;
    private String dirDestino;
}


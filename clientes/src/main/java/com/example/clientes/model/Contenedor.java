package com.example.clientes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Contenedor {
    @Id
    private Integer id;
    private Float peso;
    private Float volumen;
    private String estado;

    @ManyToOne
    private Cliente cliente;
}

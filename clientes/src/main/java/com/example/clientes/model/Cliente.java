package com.example.clientes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity
public class Cliente {
    @Id
    private Integer dni;
    private String nombre;
    private String apellido;
    private String correo;
}

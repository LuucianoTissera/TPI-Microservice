package com.example.logistica.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Ruta {

    @Id
    private Integer id;
    private Integer idSolicitud;
    @Embedded
    private Ubicacion origen;
    @Embedded
    private Ubicacion destino;
    private Integer cantTramos;
    private Integer cantDepositos;

    @OneToMany(mappedBy = "ruta", cascade = CascadeType.ALL)
    private List<Tramo> tramos;
    
}

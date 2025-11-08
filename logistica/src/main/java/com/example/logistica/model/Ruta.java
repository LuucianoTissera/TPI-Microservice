package com.example.logistica.model;

import jakarta.persistence.Entity;
import lombok.Builder;
import lombok.Data;

@Data
@Entity
@Builder
@NoArgsConstructor

public class Ruta {
    private Integer id;

}

package com.example.camiones.repository;

import com.example.camiones.model.Camion;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CamionRepository extends JpaRepository<Camion,String> {
    
    List<Camion> findByDisponibilidadTrue();

}

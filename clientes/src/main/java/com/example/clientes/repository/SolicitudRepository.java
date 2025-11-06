package com.example.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientes.model.Solicitud;

public interface SolicitudRepository extends JpaRepository<Solicitud, Integer>{
    
}

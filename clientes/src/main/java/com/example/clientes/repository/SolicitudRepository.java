package com.example.clientes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientes.model.Solicitud;

public interface SolicitudRepository extends JpaRepository<Solicitud, Integer>{
    
    List<Solicitud> findByCliente_Dni(Integer dni);

    Solicitud findByNro(Integer nro);
}

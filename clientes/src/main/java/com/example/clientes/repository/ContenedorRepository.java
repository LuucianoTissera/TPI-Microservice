package com.example.clientes.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.clientes.model.Contenedor;

public interface ContenedorRepository extends JpaRepository<Contenedor, Integer>{

    public List<Contenedor> findAll(); 
}

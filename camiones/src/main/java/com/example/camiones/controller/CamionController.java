package com.example.camiones.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.camiones.model.Camion;
import com.example.camiones.repository.CamionRepository;

@RestController
@RequestMapping("/camiones")
public class CamionController {
    
    private CamionRepository repoCamion;

    public CamionController(CamionRepository repoCamion){
        this.repoCamion = repoCamion;
    }

    @GetMapping
    public List<Camion> listar(){
        return repoCamion.findAll();
    }

    @PostMapping
    public void crear(@RequestBody Camion camion){
        repoCamion.save(camion);
    }

    @GetMapping("/disponibles")
    public List<Camion> listarDisponibles(){
        return repoCamion.findByDisponibilidadTrue();
    }

}

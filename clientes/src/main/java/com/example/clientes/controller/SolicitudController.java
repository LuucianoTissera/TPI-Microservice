package com.example.clientes.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.clientes.dto.SolicitudRequest;
import com.example.clientes.model.Cliente;
import com.example.clientes.model.Solicitud;
import com.example.clientes.service.Servicio;

@RestController
@RequestMapping("/solicitudes")
public class SolicitudController {

    private final Servicio servicio;

    public SolicitudController(Servicio servicio) {
        this.servicio = servicio;
    }

    @PostMapping("/crear")
    public ResponseEntity<Solicitud> crearSolicitud(@RequestBody SolicitudRequest request) {
 
        Cliente cliente = servicio.crearCliente(request.getDni(), request.getNombre(), 
                                                request.getApellido(), request.getCorreo());

        Solicitud solicitud = servicio.regSolicitud(cliente, request.getPeso(), request.getVolumen(),
                                                      request.getCostoEstimado(), request.getTiempoEstimado(),
                                                      request.getDirOrigen(), request.getDirDestino());

        return ResponseEntity.ok(solicitud);
    }

    @GetMapping("/{nro}")
    public ResponseEntity<Solicitud> getByNro(@PathVariable Integer nro){
        return ResponseEntity.ok(servicio.getByNro(nro));
    }

    @GetMapping("/cliente/{dni}")
    public ResponseEntity<List<Solicitud>> getByDni(@PathVariable Integer dni){
        return ResponseEntity.ok(servicio.getByDni(dni));
    }
}

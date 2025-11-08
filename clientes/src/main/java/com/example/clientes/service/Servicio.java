package com.example.clientes.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.clientes.model.Cliente;
import com.example.clientes.model.Contenedor;
import com.example.clientes.model.EstadoContenedor;
import com.example.clientes.model.EstadoSolicitud;
import com.example.clientes.model.Solicitud;
import com.example.clientes.model.Ubicacion;
import com.example.clientes.repository.ClienteRepository;
import com.example.clientes.repository.ContenedorRepository;
import com.example.clientes.repository.SolicitudRepository;

@Service
public class Servicio {

    private final ClienteRepository repoCliente;
    private final ContenedorRepository repoContenedor;
    private final SolicitudRepository repoSolicitud;
    private final ServicioGeo servicioGeo;

    public Servicio(ClienteRepository repoCliente, ContenedorRepository repoContenedor, SolicitudRepository repoSolicitud, ServicioGeo servicioGeo) {
        this.repoCliente = repoCliente;
        this.repoContenedor = repoContenedor;
        this.repoSolicitud = repoSolicitud;
        this.servicioGeo = servicioGeo;
    }
    
    public Cliente crearCliente(Integer dni, String nombre, String apellido, String correo) {

        Cliente c = repoCliente.findById(dni).orElseGet(() -> 
            repoCliente.save(
                Cliente.builder()
                       .dni(dni)
                       .nombre(nombre)
                       .apellido(apellido)
                       .correo(correo)
                       .build()
            )
        );
        return c;
    }

    public Solicitud regSolicitud(Cliente cl, BigDecimal peso, BigDecimal volumen,  BigDecimal costoEstimado, BigDecimal tiempoEstimado,
    String dirOrigen, String dirDestino){

        Ubicacion origen = servicioGeo.obtenerUbicacion(dirOrigen);
        Ubicacion destino = servicioGeo.obtenerUbicacion(dirDestino);

        Contenedor cont = repoContenedor.save(
            Contenedor.builder()
            .volumen(volumen)
            .peso(peso)
            .cliente(cl)
            .estado(EstadoContenedor.REGISTRADO)
            .build()
        );

        Solicitud soli = repoSolicitud.save(
            Solicitud.builder()
            .contenedor(cont)
            .cliente(cl)
            .costoEstimado(costoEstimado)
            .tiempoEstimado(tiempoEstimado)
            .estado(EstadoSolicitud.BORRADOR)
            .origen(origen)
            .destino(destino)
            .build()
        );
        return soli;
    }

    public List<Solicitud> getByDni(Integer dni){
        return repoSolicitud.findByCliente_Dni(dni);
    }

    public Solicitud getByNro(Integer nro){
        return repoSolicitud.findByNro(nro);
    }

}

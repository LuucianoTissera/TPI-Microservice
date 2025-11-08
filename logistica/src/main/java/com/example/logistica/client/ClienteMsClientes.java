package com.example.logistica.client;

import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ClienteMsClientes {

    private final RestClient restClient;

    public ClienteMsClientes() {
        this.restClient = RestClient.builder()
                .baseUrl("http://localhost:8120/solicitudes")
                .build();
    }

    public Map<String, Object> obtenerSolicitud(Integer nroSolicitud){
        return restClient.get()
                .uri("/{nro}", nroSolicitud)
                .retrieve()
                .body(Map.class);
    }
}


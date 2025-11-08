package com.example.clientes.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.example.clientes.model.Ubicacion;

@Service
public class ServicioGeo {

    public Ubicacion obtenerUbicacion(String direccion) {

        // Coordenadas aleatorias dentro de Argentina aproximadas
        double lat = ThreadLocalRandom.current().nextDouble(-55.0, -21.0);
        double lng = ThreadLocalRandom.current().nextDouble(-73.0, -53.0);

        return Ubicacion.builder()
                .direccion(direccion)
                .latitud(BigDecimal.valueOf(lat))
                .longitud(BigDecimal.valueOf(lng))
                .build();
    }

/*     private final RestClient googleClient;
    private final String apiKey;

    public ServicioGeo(
        @Value("${google.api-key}") String apiKey
    ) {
        this.apiKey = apiKey;
        this.googleClient = RestClient.builder()
                .baseUrl("https://maps.googleapis.com/maps/api/geocode/json")
                .build();
    }

    public Ubicacion obtenerUbicacion(String direccion) {
        var response = googleClient.get()
            .uri(uri -> uri.queryParam("address", direccion)
                           .queryParam("key", apiKey)
                           .build())
            .retrieve()
            .body(Map.class);

        var results = (List<Map<String, Object>>) response.get("results");
        var geometry = (Map<String, Object>) results.get(0).get("geometry");
        var location = (Map<String, Object>) geometry.get("location");

        return Ubicacion.builder()
                .direccion(direccion)
                .latitud(BigDecimal.valueOf((Double) location.get("lat")))
                .longitud(BigDecimal.valueOf((Double) location.get("lng")))
                .build();
    }
                */
}

package com.precioservice.controller;



import com.precioservice.model.PrecioInventario;
import com.precioservice.service.PrecioInventarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/precios")
@RequiredArgsConstructor // Genera el constructor para la inyección de dependencias
public class PrecioController {

    private final PrecioInventarioService precioService;

    /**
     * Busca los precios más económicos para un producto específico
     * dentro de un radio de coordenadas (PostGIS).
     */
    @GetMapping("/buscar")
    public ResponseEntity<List<PrecioInventario>> buscarMasBaratos(
            @RequestParam(name = "productoId") Long productoId,
            @RequestParam(name = "lat") Double lat,
            @RequestParam(name = "lon") Double lon,
            @RequestParam(name = "radio", defaultValue = "5000") Double radio) {

        // Llamada al servicio que maneja la lógica de PostGIS
        List<PrecioInventario> resultados = precioService.buscarCercanos(productoId, lat, lon, radio);

        // Si no hay resultados, devolvemos un 204 (No Content) o una lista vacía
        if (resultados.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(resultados);
    }

    /**
     * Endpoint de salud para verificar que el microservicio responde.
     */
    @GetMapping("/status")
    public ResponseEntity<String> getStatus() {
        return ResponseEntity.ok("Microservicio de Precios activo y operando en el puerto 8081");
    }
}
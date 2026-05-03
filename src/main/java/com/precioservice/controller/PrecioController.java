package com.precioservice.controller;

import com.precioservice.model.PrecioInventario;
import com.precioservice.repository.PrecioInventarioRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/precios")
public class PrecioController {

    private final PrecioInventarioRepository repository;

    public PrecioController(PrecioInventarioRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/buscar")
    public List<PrecioInventario> obtenerMasBaratos(
            @RequestParam Long productoId,
            @RequestParam Double lat,
            @RequestParam Double lon,
            @RequestParam(defaultValue = "2000") Double radio) {

        return repository.buscarMasBaratosEnZona(productoId, lat, lon, radio);
    }
}

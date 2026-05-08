package com.precioservice.service;

import com.precioservice.model.PrecioInventario;
import com.precioservice.repository.PrecioInventarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PrecioInventarioService {

    private final PrecioInventarioRepository precioRepository;

    // ESTE ES EL MÉTODO QUE BUSCÁS
    public List<PrecioInventario> buscarCercanos(Long productoId, Double lat, Double lon, Double radio) {
        return precioRepository.buscarMasBaratosEnZona(productoId, lat, lon, radio);
    }
}
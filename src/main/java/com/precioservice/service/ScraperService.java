package com.precioservice.service;

import com.precioservice.model.PrecioInventario;
import com.precioservice.model.ScrapingConfig;
import com.precioservice.repository.PrecioInventarioRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Slf4j
@Service
public class ScraperService {

    private final PrecioInventarioRepository precioRepository;

    public ScraperService(PrecioInventarioRepository precioRepository) {
        this.precioRepository = precioRepository;
    }

    public BigDecimal capturarPrecio(String url, String selector) {
        try {
            // User Agent para evitar que los supers de Argentina te bloqueen el bot
            String precioRaw = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36")
                    .timeout(10000)
                    .get()
                    .select(selector)
                    .text();

            return limpiarPrecio(precioRaw);
        } catch (Exception e) {
            log.error("Error de Jsoup en URL {}: {}", url, e.getMessage());
            return null;
        }
    }

    @Transactional
    public void actualizarOCrearPrecio(ScrapingConfig config, BigDecimal valor) {
        // Buscamos si existe o creamos uno nuevo vacío
        PrecioInventario precio = precioRepository
                .findByComercioIdAndProductoId(config.getComercio().getId(), config.getProducto().getId())
                .orElse(new PrecioInventario());

        // Seteamos los datos (ahora setDisponible SI existe)
        precio.setComercio(config.getComercio());
        precio.setProducto(config.getProducto());
        precio.setPrecio(valor);
        precio.setUltimaActualizacion(LocalDateTime.now());
        precio.setDisponible(true); // <--- ¡Listo!

        precioRepository.save(precio);
    }

    private BigDecimal limpiarPrecio(String texto) {
        if (texto == null || texto.isEmpty()) return null;
        // Limpia caracteres como $, puntos de miles y espacios
        String limpio = texto.replaceAll("[^0-9,]", "").replace(",", ".");
        return new BigDecimal(limpio);
    }
}
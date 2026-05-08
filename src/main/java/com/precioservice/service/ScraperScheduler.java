package com.precioservice.service;

import com.precioservice.model.ScrapingConfig;
import com.precioservice.repository.ScrapingConfigRepository;
import com.precioservice.service.ScraperService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;
import java.util.List;

@Slf4j
@Component
public class ScraperScheduler {

    private final ScrapingConfigRepository configRepository;
    private final ScraperService scraperService;

    public ScraperScheduler(ScrapingConfigRepository configRepository, ScraperService scraperService) {
        this.configRepository = configRepository;
        this.scraperService = scraperService;
    }

    // Se ejecuta cada 12 horas. También podés usar cron = "0 0 */12 * * *"
    @Scheduled(fixedRate = 43200000)
    public void ejecutarTareaDeScraping() {
        log.info("Iniciando tarea programada de scraping...");

        List<ScrapingConfig> configs = configRepository.findByActivoTrueConRelaciones();
        log.info("Se encontraron {} configuraciones activas", configs.size());


        for (ScrapingConfig config : configs) {
            try {
                // VALIDACIÓN DE SEGURIDAD
                if (config.getProducto() == null) {
                    log.error("La configuración ID {} no tiene un producto asociado. Saltando...", config.getId());
                    continue; // Pasa al siguiente sin romper el bucle
                }

                log.info("Procesando: {} en {}", config.getProducto().getNombre(), config.getComercio().getNombre());

                BigDecimal precioWeb = scraperService.capturarPrecio(
                        config.getUrlEspecificaProducto(),
                        config.getSelectorCssPrecio()
                );

                if (precioWeb != null) {
                    scraperService.actualizarOCrearPrecio(config, precioWeb);
                }
            } catch (Exception e) {
                log.error("Error procesando config ID {}: {}", config.getId(), e.getMessage());
            }
        }
        log.info("Tarea de scraping finalizada.");
    }
}

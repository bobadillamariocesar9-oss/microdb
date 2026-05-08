package com.precioservice.repository;

import com.precioservice.model.ScrapingConfig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ScrapingConfigRepository extends JpaRepository<ScrapingConfig, Long> {

    @Query("SELECT sc FROM ScrapingConfig sc JOIN FETCH sc.producto JOIN FETCH sc.comercio WHERE sc.activo = true")
    List<ScrapingConfig> findByActivoTrueConRelaciones();
}

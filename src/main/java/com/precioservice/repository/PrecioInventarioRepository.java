package com.precioservice.repository;

import com.precioservice.model.PrecioInventario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface PrecioInventarioRepository extends JpaRepository<PrecioInventario, Long> {

    @Query(value = """
        SELECT pi.* FROM precios_inventario pi
        JOIN comercios c ON pi.comercio_id = c.id
        WHERE pi.producto_id = :productoId
          AND ST_DWithin(c.ubicacion, ST_SetSRID(ST_MakePoint(:lon, :lat), 4326), :radio)
        ORDER BY pi.precio ASC
        LIMIT 5
        """, nativeQuery = true)
    List<PrecioInventario> buscarMasBaratosEnZona(
            @Param("productoId") Long productoId,
            @Param("lat") Double lat,
            @Param("lon") Double lon,
            @Param("radio") Double radioMetros);
}

package com.precioservice.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Data;
import org.locationtech.jts.geom.Point;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "comercios")
@Data
public class Comercio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;

    @Column(columnDefinition = "geography(Point, 4326)")
    private Point ubicacion;

    @JsonIgnore // <--- AGREGÁ ESTO
    @OneToMany(mappedBy = "comercio")
    private List<PrecioInventario> precios;
}

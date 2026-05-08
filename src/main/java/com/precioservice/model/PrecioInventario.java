package com.precioservice.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "precios_inventario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder // El Builder es muy útil para crear el objeto desde el Scraper
public class PrecioInventario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;




    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id")
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Producto producto;

    private BigDecimal precio;

    @Column(name = "ultima_actualizacion")
    private LocalDateTime ultimaActualizacion;


    private Boolean disponible;
    @ManyToOne
    @JoinColumn(name = "comercio_id")
    @JsonBackReference // Evita que al serializar el precio se vuelva a disparar el comercio infinitamente
    @JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
    private Comercio comercio;
}
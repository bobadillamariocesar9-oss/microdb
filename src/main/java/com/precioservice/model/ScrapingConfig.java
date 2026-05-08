package com.precioservice.model;

import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "scraping_config")
@Data // Si no usás Lombok, generá el Getter y Setter de 'producto' a mano
public class ScrapingConfig {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comercio_id")
    private Comercio comercio;

    // ESTA ES LA PIEZA QUE FALTA:
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id")
    private Producto producto;

    private String urlEspecificaProducto;
    private String selectorCssPrecio;
    private Boolean activo;
}


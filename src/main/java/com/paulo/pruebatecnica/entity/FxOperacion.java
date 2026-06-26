package com.paulo.pruebatecnica.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fx_operacion")
@Data
public class FxOperacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false)
    private String moneda_origen;

    @Column(nullable = false)
    private String moneda_destino;

    @Column(nullable = false)
    private BigDecimal monto_origen;

    @Column(nullable = false)
    private BigDecimal tipo_cambio;

    @Column(name = "monto_destino", insertable = false, updatable = false)
    private BigDecimal monto_destino;

    @Column(name = "fecha_operacion", insertable = false, updatable = false)
    private LocalDate fecha_operacion;

    @Column(nullable = false)
    private String estado;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDate created_at;
}

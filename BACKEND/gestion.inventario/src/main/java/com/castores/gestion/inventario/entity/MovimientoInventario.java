package com.castores.gestion.inventario.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@Table(name = "movimientoinventario")
public class MovimientoInventario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idMovimientoInventario;
    private int idMovimiento;
    private int idProducto;
    private int idUsuario;
    private int cantidad;
    private LocalDateTime fecha;
}

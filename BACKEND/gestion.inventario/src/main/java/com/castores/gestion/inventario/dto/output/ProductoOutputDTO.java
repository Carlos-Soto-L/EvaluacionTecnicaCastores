package com.castores.gestion.inventario.dto.output;

import java.math.BigDecimal;

public record ProductoOutputDTO(
        int idProducto,
        String nombre,
        BigDecimal precio,
        int cantidad,
        boolean estatus
) {}

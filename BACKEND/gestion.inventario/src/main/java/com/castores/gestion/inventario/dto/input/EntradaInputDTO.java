package com.castores.gestion.inventario.dto.input;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record EntradaInputDTO(
        @NotNull(message = "El producto es obligatorio")
        Integer idProducto,

        @Min(value = 1, message = "La cantidad debe ser mayor a 0")
        int cantidad
) {}

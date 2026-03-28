package com.castores.gestion.inventario.exception;

import com.castores.gestion.inventario.dto.output.ErrorDTO;
import lombok.Getter;

import java.util.List;

@Getter
public class BusinessValidationException extends RuntimeException {
    private final List<ErrorDTO> errores;

    public BusinessValidationException(List<ErrorDTO> errores) {
        super("Errores de validación de negocio");
        this.errores = errores;
    }
}

package com.castores.gestion.inventario.exception;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) {
        super("Recurso no encontrado: " + message);
    }
}

package com.castores.gestion.inventario.exception;

public class ForbiddenException extends RuntimeException {
    public ForbiddenException() {
        super("No tienes permisos para realizar esta acción");
    }
}

package com.castores.gestion.inventario.config;

import com.castores.gestion.inventario.dto.output.ErrorDTO;
import com.castores.gestion.inventario.dto.output.RespuestaDTO;
import com.castores.gestion.inventario.exception.BusinessValidationException;
import com.castores.gestion.inventario.exception.ForbiddenException;
import com.castores.gestion.inventario.exception.NotFoundException;
import com.castores.gestion.inventario.exception.UnauthorizedException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<RespuestaDTO<Void>> onBeanValidation(MethodArgumentNotValidException ex) {
        List<ErrorDTO> errs = ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> new ErrorDTO(fe.getField(), fe.getDefaultMessage()))
                .toList();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new RespuestaDTO<>(400, "Errores de validación", null, errs));
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<RespuestaDTO<Void>> onConstraint(ConstraintViolationException ex) {
        List<ErrorDTO> errs = ex.getConstraintViolations().stream()
                .map(cv -> new ErrorDTO(cv.getPropertyPath().toString(), cv.getMessage()))
                .toList();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new RespuestaDTO<>(400, "Errores de validación", null, errs));
    }

    @ExceptionHandler(BusinessValidationException.class)
    public ResponseEntity<RespuestaDTO<Void>> onBusiness(BusinessValidationException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new RespuestaDTO<>(400, "Errores de validación", null, ex.getErrores()));
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<RespuestaDTO<Void>> onNotFound(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new RespuestaDTO<>(404, ex.getMessage(), null, null));
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<RespuestaDTO<Void>> onUnauthorized(UnauthorizedException ex) {
        var errs = List.of(new ErrorDTO("auth", ex.getMessage()));
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new RespuestaDTO<>(401, "No autorizado", null, errs));
    }

    @ExceptionHandler(ForbiddenException.class)
    public ResponseEntity<RespuestaDTO<Void>> onForbidden(ForbiddenException ex) {
        var errs = List.of(new ErrorDTO("auth", ex.getMessage()));
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new RespuestaDTO<>(403, "Acceso denegado", null, errs));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<RespuestaDTO<Void>> onUnexpected(Exception ex, HttpServletRequest req) {
        var errs = List.of(new ErrorDTO("general", ex.getMessage()));
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new RespuestaDTO<>(500, "Error interno del servidor", null, errs));
    }
}

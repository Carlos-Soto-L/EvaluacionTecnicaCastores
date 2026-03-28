package com.castores.gestion.inventario.controller;

import com.castores.gestion.inventario.config.RolConstantes;
import com.castores.gestion.inventario.dto.input.EntradaInputDTO;
import com.castores.gestion.inventario.dto.input.ProductoInputDTO;
import com.castores.gestion.inventario.dto.input.SalidaInputDTO;
import com.castores.gestion.inventario.dto.output.ProductoOutputDTO;
import com.castores.gestion.inventario.dto.output.RespuestaDTO;
import com.castores.gestion.inventario.exception.ForbiddenException;
import com.castores.gestion.inventario.service.ProductoService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventario")
public class InventarioController {

    @Autowired
    private ProductoService productoService;

    // Admin + Almacenista
    @GetMapping
    public ResponseEntity<RespuestaDTO<Page<ProductoOutputDTO>>> listar(
            @RequestParam(required = false, defaultValue = "") String producto,
            @PageableDefault(size = 10) Pageable pageable,
            HttpServletRequest request) {

        int idRol = (int) request.getAttribute("idRol");
        if (idRol != RolConstantes.ADMIN && idRol != RolConstantes.ALMACENISTA) {
            throw new ForbiddenException();
        }
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Ok", productoService.listarProductos(idRol, producto, pageable), null));
    }

    // Solo Admin
    @PostMapping
    public ResponseEntity<RespuestaDTO<ProductoOutputDTO>> agregar(
            @RequestBody @Valid ProductoInputDTO dto,
            HttpServletRequest request) {

        if ((int) request.getAttribute("idRol") != RolConstantes.ADMIN) {
            throw new ForbiddenException();
        }
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Producto agregado", productoService.agregar(dto), null));
    }

    // Solo Admin
    @PostMapping("/entrada")
    public ResponseEntity<RespuestaDTO<ProductoOutputDTO>> entrada(
            @RequestBody @Valid EntradaInputDTO dto,
            HttpServletRequest request) {

        if ((int) request.getAttribute("idRol") != RolConstantes.ADMIN) {
            throw new ForbiddenException();
        }
        int idUsuario = (int) request.getAttribute("idUsuario");
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Entrada registrada", productoService.entrada(dto, idUsuario), null));
    }

    // Solo Almacenista
    @PostMapping("/salida")
    public ResponseEntity<RespuestaDTO<ProductoOutputDTO>> sacar(
            @RequestBody @Valid SalidaInputDTO dto,
            HttpServletRequest request) {

        if ((int) request.getAttribute("idRol") != RolConstantes.ALMACENISTA) {
            throw new ForbiddenException();
        }
        int idUsuario = (int) request.getAttribute("idUsuario");
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Salida registrada", productoService.salida(dto, idUsuario), null));
    }

    // Solo Admin
    @PatchMapping("/{id}/baja")
    public ResponseEntity<RespuestaDTO<Void>> baja(
            @PathVariable int id,
            HttpServletRequest request) {

        if ((int) request.getAttribute("idRol") != RolConstantes.ADMIN) {
            throw new ForbiddenException();
        }
        productoService.baja(id);
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Producto dado de baja", null, null));
    }

    // Solo Admin
    @PatchMapping("/{id}/reactivar")
    public ResponseEntity<RespuestaDTO<Void>> reactivar(
            @PathVariable int id,
            HttpServletRequest request) {

        if ((int) request.getAttribute("idRol") != RolConstantes.ADMIN) {
            throw new ForbiddenException();
        }
        productoService.reactivar(id);
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Producto reactivado", null, null));
    }
}

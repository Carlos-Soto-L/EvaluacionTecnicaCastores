package com.castores.gestion.inventario.controller;

import com.castores.gestion.inventario.config.RolConstantes;
import com.castores.gestion.inventario.dto.output.MovimientoHistoricoDTO;
import com.castores.gestion.inventario.dto.output.RespuestaDTO;
import com.castores.gestion.inventario.dto.output.TipoMovimientoDTO;
import com.castores.gestion.inventario.exception.ForbiddenException;
import com.castores.gestion.inventario.service.MovimientoService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/historico")
public class HistoricoController {

    @Autowired
    private MovimientoService movimientoService;

    // Solo Admin
    @GetMapping
    public ResponseEntity<RespuestaDTO<Page<MovimientoHistoricoDTO>>> listar(
            @RequestParam(required = false, defaultValue = "0") int idMovimiento,
            @RequestParam(required = false, defaultValue = "") String producto,
            @PageableDefault(size = 10) Pageable pageable,
            HttpServletRequest request) {

        if ((int) request.getAttribute("idRol") != RolConstantes.ADMIN) {
            throw new ForbiddenException();
        }
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Ok", movimientoService.listar(idMovimiento, producto, pageable), null));
    }

    // Solo Admin
    @GetMapping("/tipos")
    public ResponseEntity<RespuestaDTO<List<TipoMovimientoDTO>>> tiposMovimiento(HttpServletRequest request) {
        if ((int) request.getAttribute("idRol") != RolConstantes.ADMIN) {
            throw new ForbiddenException();
        }
        return ResponseEntity.ok(new RespuestaDTO<>(200, "Ok", movimientoService.listarTipos(), null));
    }
}

package com.castores.gestion.inventario.service;

import com.castores.gestion.inventario.dto.output.MovimientoHistoricoDTO;
import com.castores.gestion.inventario.dto.output.TipoMovimientoDTO;
import com.castores.gestion.inventario.repository.MovimientoInventarioRepository;
import com.castores.gestion.inventario.repository.MovimientoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovimientoService {

    @Autowired
    private MovimientoInventarioRepository movimientoInventarioRepository;

    @Autowired
    private MovimientoRepository movimientoRepository;

    public Page<MovimientoHistoricoDTO> listar(int tipoMovimiento, String producto, Pageable pageable) {
        boolean filtrarProducto = producto != null && !producto.isBlank();
        boolean filtrarTipo = tipoMovimiento > 0;
        String like = filtrarProducto ? "%" + producto + "%" : null;

        if (filtrarTipo && filtrarProducto) {
            return movimientoInventarioRepository.listarHistoricoFiltroMvYProducto(tipoMovimiento, like, pageable);
        }
        if (filtrarTipo) {
            return movimientoInventarioRepository.listarHistoricoFiltroMv(tipoMovimiento, pageable);
        }
        if (filtrarProducto) {
            return movimientoInventarioRepository.listarHistoricoFiltroProducto(like, pageable);
        }
        return movimientoInventarioRepository.listarHistorico(pageable);
    }

    public List<TipoMovimientoDTO> listarTipos() {
        return movimientoRepository.findAll().stream()
                .map(m -> new TipoMovimientoDTO(m.getIdMovimiento(), m.getMovimiento()))
                .toList();
    }
}

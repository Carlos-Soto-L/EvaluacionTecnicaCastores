package com.castores.gestion.inventario.dto.output;

import java.time.LocalDateTime;

public interface MovimientoHistoricoDTO {
    int getIdMovimientoInventario();
    String getProducto();
    String getUsuario();
    String getTipoMovimiento();
    int getCantidad();
    LocalDateTime getFecha();
}

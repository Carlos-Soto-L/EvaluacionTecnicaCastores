package com.castores.gestion.inventario.repository;

import com.castores.gestion.inventario.dto.output.MovimientoHistoricoDTO;
import com.castores.gestion.inventario.entity.MovimientoInventario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Integer> {

    @Query(value =
            "SELECT mi.idMovimientoInventario, " +
            "       p.nombre as 'producto', " +
            "       u.nombre as 'usuario', " +
            "       m.movimiento as 'tipoMovimiento', " +
            "       mi.cantidad, " +
            "       mi.fecha " +
            "FROM movimientoinventario mi " +
            "INNER JOIN producto p ON mi.idProducto = p.idProducto " +
            "INNER JOIN usuario u ON mi.idUsuario = u.idUsuario " +
            "INNER JOIN movimiento m ON mi.idMovimiento = m.idMovimiento",
            countQuery =
            "SELECT COUNT(*) FROM movimientoinventario",
            nativeQuery = true)
    Page<MovimientoHistoricoDTO> listarHistorico(Pageable pageable);

    @Query(value =
            "SELECT mi.idMovimientoInventario, " +
            "       p.nombre as 'producto', " +
            "       u.nombre as 'usuario', " +
            "       m.movimiento as 'tipoMovimiento', " +
            "       mi.cantidad, " +
            "       mi.fecha " +
            "FROM movimientoinventario mi " +
            "INNER JOIN producto p ON mi.idProducto = p.idProducto " +
            "INNER JOIN usuario u ON mi.idUsuario = u.idUsuario " +
            "INNER JOIN movimiento m ON mi.idMovimiento = m.idMovimiento " +
            "WHERE mi.idMovimiento = :idMovimiento",
            countQuery =
            "SELECT COUNT(*) FROM movimientoinventario WHERE idMovimiento = :idMovimiento",
            nativeQuery = true)
    Page<MovimientoHistoricoDTO> listarHistoricoFiltroMv(
            @Param("idMovimiento") int idMovimiento,
            Pageable pageable);

    @Query(value =
            "SELECT mi.idMovimientoInventario, " +
            "       p.nombre as 'producto', " +
            "       u.nombre as 'usuario', " +
            "       m.movimiento as 'tipoMovimiento', " +
            "       mi.cantidad, " +
            "       mi.fecha " +
            "FROM movimientoinventario mi " +
            "INNER JOIN producto p ON mi.idProducto = p.idProducto " +
            "INNER JOIN usuario u ON mi.idUsuario = u.idUsuario " +
            "INNER JOIN movimiento m ON mi.idMovimiento = m.idMovimiento " +
            "WHERE p.nombre LIKE :producto",
            countQuery =
            "SELECT COUNT(*) FROM movimientoinventario mi " +
            "INNER JOIN producto p ON mi.idProducto = p.idProducto " +
            "WHERE p.nombre LIKE :producto",
            nativeQuery = true)
    Page<MovimientoHistoricoDTO> listarHistoricoFiltroProducto(
            @Param("producto") String producto,
            Pageable pageable);

    @Query(value =
            "SELECT mi.idMovimientoInventario, " +
            "       p.nombre as 'producto', " +
            "       u.nombre as 'usuario', " +
            "       m.movimiento as 'tipoMovimiento', " +
            "       mi.cantidad, " +
            "       mi.fecha " +
            "FROM movimientoinventario mi " +
            "INNER JOIN producto p ON mi.idProducto = p.idProducto " +
            "INNER JOIN usuario u ON mi.idUsuario = u.idUsuario " +
            "INNER JOIN movimiento m ON mi.idMovimiento = m.idMovimiento " +
            "WHERE mi.idMovimiento = :idMovimiento AND p.nombre LIKE :producto",
            countQuery =
            "SELECT COUNT(*) FROM movimientoinventario mi " +
            "INNER JOIN producto p ON mi.idProducto = p.idProducto " +
            "WHERE mi.idMovimiento = :idMovimiento AND p.nombre LIKE :producto",
            nativeQuery = true)
    Page<MovimientoHistoricoDTO> listarHistoricoFiltroMvYProducto(
            @Param("idMovimiento") int idMovimiento,
            @Param("producto") String producto,
            Pageable pageable);
}

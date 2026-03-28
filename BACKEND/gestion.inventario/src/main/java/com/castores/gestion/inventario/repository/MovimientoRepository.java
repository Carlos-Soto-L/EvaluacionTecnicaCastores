package com.castores.gestion.inventario.repository;

import com.castores.gestion.inventario.entity.Movimiento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface MovimientoRepository extends JpaRepository<Movimiento, Integer> {
    Optional<Movimiento> findByMovimiento(String movimiento);
}

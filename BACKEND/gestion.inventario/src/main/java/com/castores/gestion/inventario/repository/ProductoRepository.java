package com.castores.gestion.inventario.repository;

import com.castores.gestion.inventario.entity.Producto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
    Page<Producto> findAllByEstatus(boolean estatus, Pageable pageable);
    Page<Producto> findAllByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    Page<Producto> findAllByEstatusAndNombreContainingIgnoreCase(boolean estatus, String nombre, Pageable pageable);
}

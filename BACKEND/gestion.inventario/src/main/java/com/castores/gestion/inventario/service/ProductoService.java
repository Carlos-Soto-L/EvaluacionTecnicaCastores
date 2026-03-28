package com.castores.gestion.inventario.service;

import com.castores.gestion.inventario.config.RolConstantes;
import com.castores.gestion.inventario.dto.input.EntradaInputDTO;
import com.castores.gestion.inventario.dto.input.ProductoInputDTO;
import com.castores.gestion.inventario.dto.input.SalidaInputDTO;
import com.castores.gestion.inventario.dto.output.ErrorDTO;
import com.castores.gestion.inventario.dto.output.ProductoOutputDTO;
import com.castores.gestion.inventario.entity.Movimiento;
import com.castores.gestion.inventario.entity.MovimientoInventario;
import com.castores.gestion.inventario.entity.Producto;
import com.castores.gestion.inventario.exception.BusinessValidationException;
import com.castores.gestion.inventario.exception.NotFoundException;
import com.castores.gestion.inventario.repository.MovimientoInventarioRepository;
import com.castores.gestion.inventario.repository.MovimientoRepository;
import com.castores.gestion.inventario.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private MovimientoRepository movimientoRepository;

    @Autowired
    private MovimientoInventarioRepository movimientoInventarioRepository;

    public Page<ProductoOutputDTO> listarProductos(int idRol, String producto, Pageable pageable) {
        Pageable ordenado = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by(Sort.Direction.DESC, "idProducto"));
        boolean filtrarNombre = producto != null && !producto.isBlank();
        if (idRol == RolConstantes.ALMACENISTA) {
            if (filtrarNombre) {
                return productoRepository.findAllByEstatusAndNombreContainingIgnoreCase(true, producto, ordenado).map(this::toDTO);
            }
            return productoRepository.findAllByEstatus(true, ordenado).map(this::toDTO);
        }
        if (filtrarNombre) {
            return productoRepository.findAllByNombreContainingIgnoreCase(producto, ordenado).map(this::toDTO);
        }
        return productoRepository.findAll(ordenado).map(this::toDTO);
    }

    public ProductoOutputDTO agregar(ProductoInputDTO dto) {
        Producto producto = new Producto();
        producto.setNombre(dto.nombre());
        producto.setPrecio(dto.precio());
        producto.setCantidad(0);
        producto.setEstatus(true);
        return toDTO(productoRepository.save(producto));
    }

    @Transactional
    public ProductoOutputDTO entrada(EntradaInputDTO dto, int idUsuario) {
        Producto producto = productoRepository.findById(dto.idProducto())
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        if (dto.cantidad() <= 0) {
            throw new BusinessValidationException(List.of(
                    new ErrorDTO("cantidad", "La cantidad debe ser mayor a 0")));
        }

        if(producto.getEstatus() == false){
            throw new BusinessValidationException(List.of(
                    new ErrorDTO("estatus", "El producto está inactivo")));
        }

        producto.setCantidad(producto.getCantidad() + dto.cantidad());
        productoRepository.save(producto);

        registrarMovimiento("ENTRADA", producto.getIdProducto(), idUsuario, dto.cantidad());

        return toDTO(producto);
    }

    @Transactional
    public ProductoOutputDTO salida(SalidaInputDTO dto, int idUsuario) {
        Producto producto = productoRepository.findById(dto.idProducto())
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));

        if (!producto.getEstatus()) {
            throw new BusinessValidationException(List.of(
                    new ErrorDTO("producto", "El producto está dado de baja")));
        }

        if (dto.cantidad() > producto.getCantidad()) {
            throw new BusinessValidationException(List.of(
                    new ErrorDTO("cantidad", "No hay suficiente inventario. Disponible: " + producto.getCantidad())));
        }

        producto.setCantidad(producto.getCantidad() - dto.cantidad());
        productoRepository.save(producto);

        registrarMovimiento("SALIDA", producto.getIdProducto(), idUsuario, dto.cantidad());

        return toDTO(producto);
    }

    public void baja(int idProducto) {
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        producto.setEstatus(false);
        productoRepository.save(producto);
    }

    public void reactivar(int idProducto) {
        Producto producto = productoRepository.findById(idProducto)
                .orElseThrow(() -> new NotFoundException("Producto no encontrado"));
        producto.setEstatus(true);
        productoRepository.save(producto);
    }

    private void registrarMovimiento(String tipo, int idProducto, int idUsuario, int cantidad) {
        Movimiento movimiento = movimientoRepository.findByMovimiento(tipo)
                .orElseThrow(() -> new NotFoundException("Tipo de movimiento no encontrado: " + tipo));

        MovimientoInventario mov = new MovimientoInventario();
        mov.setIdMovimiento(movimiento.getIdMovimiento());
        mov.setIdProducto(idProducto);
        mov.setIdUsuario(idUsuario);
        mov.setCantidad(cantidad);
        mov.setFecha(LocalDateTime.now());
        movimientoInventarioRepository.save(mov);
    }

    private ProductoOutputDTO toDTO(Producto p) {
        return new ProductoOutputDTO(p.getIdProducto(), p.getNombre(), p.getPrecio(), p.getCantidad(), p.getEstatus());
    }
}

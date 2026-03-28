package com.castores.gestion.inventario.repository;

import com.castores.gestion.inventario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    List<Usuario> findByCorreo(String correo);
}

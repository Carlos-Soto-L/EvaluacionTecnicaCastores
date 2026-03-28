package com.castores.gestion.inventario.service;

import com.castores.gestion.inventario.Security.JwtService;
import com.castores.gestion.inventario.dto.input.LoginDTO;
import com.castores.gestion.inventario.dto.output.ErrorDTO;
import com.castores.gestion.inventario.entity.Usuario;
import com.castores.gestion.inventario.exception.BusinessValidationException;
import com.castores.gestion.inventario.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AutenticacionService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private JwtService jwtService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public String Login(LoginDTO loginData) {
        List<Usuario> lstUsuario = usuarioRepository.findByCorreo(loginData.correo);

        if (lstUsuario.isEmpty()) {
            throw new BusinessValidationException(List.of(new ErrorDTO("login", "Usuario y/o contraseña incorrecta")));
        }

        Usuario usuario = lstUsuario.getFirst();

        if (!passwordEncoder.matches(loginData.contrasena, usuario.getContrasena())) {
            throw new BusinessValidationException(List.of(new ErrorDTO("login", "Usuario y/o contraseña incorrecta")));
        }

        return jwtService.generateToken(usuario.getCorreo(), usuario.getNombre(), usuario.getIdRol(), usuario.getIdUsuario());
    }
}

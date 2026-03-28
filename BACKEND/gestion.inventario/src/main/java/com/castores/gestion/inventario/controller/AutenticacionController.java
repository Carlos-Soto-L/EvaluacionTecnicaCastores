package com.castores.gestion.inventario.controller;

import com.castores.gestion.inventario.dto.input.LoginDTO;
import com.castores.gestion.inventario.dto.output.LoginResponseDTO;
import com.castores.gestion.inventario.dto.output.RespuestaDTO;
import com.castores.gestion.inventario.service.AutenticacionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AutenticacionController {

    @Autowired
    private AutenticacionService autenticacionService;

    @PostMapping("/login")
    public ResponseEntity<RespuestaDTO<LoginResponseDTO>> Login(@RequestBody @Valid LoginDTO req) {
        String token = autenticacionService.Login(req);
        return ResponseEntity.status(HttpStatus.OK)
                .body(new RespuestaDTO<>(200, "Ok", new LoginResponseDTO(token), null));
    }
}

package com.castores.gestion.inventario.dto.input;

import jakarta.validation.constraints.*;

public class LoginDTO {

    @NotBlank(message = "El correo es obligatorio.")
    @Email(message = "El correo no es válido.")
    public String correo;

    @NotBlank(message = "La contraseña es obligatoria.")
    public String contrasena;
}

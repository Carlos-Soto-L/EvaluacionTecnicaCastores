package com.castores.gestion.inventario.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
@Entity
@Table(name = "usuario")
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUsuario;

    @Column(nullable = false, length = 60)
    @NotNull(message = "El nombre del usuario es obligatorio")
    private String nombre;

    @Column(nullable = false, length = 50)
    @NotNull(message = "El correo es obligatorio")
    private String correo;

    @Column(nullable = false, length = 100)
    @NotNull(message = "La contraseña es obligatoria")
    private String contrasena;

    private int idRol;
}

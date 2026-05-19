package com.biblioteca.dto;

import lombok.Data;

@Data
public class UsuarioRequest {
    private String nombre;
    private String correo;
    private String tipoUsuario;
}
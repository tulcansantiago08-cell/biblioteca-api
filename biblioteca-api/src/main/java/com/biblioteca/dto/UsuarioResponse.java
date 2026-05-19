package com.biblioteca.dto;

import lombok.Data;

@Data
public class UsuarioResponse {
    private String id;
    private String nombre;
    private String correo;
    private String tipoUsuario;
}
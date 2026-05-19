package com.biblioteca.service;

import com.biblioteca.dto.UsuarioRequest;
import com.biblioteca.dto.UsuarioResponse;
import java.util.List;

public interface UsuarioService {
    UsuarioResponse crear(UsuarioRequest request);
    List<UsuarioResponse> listarTodos();
    UsuarioResponse obtenerPorId(String id);
    UsuarioResponse actualizar(String id, UsuarioRequest request);
    void eliminar(String id);
}

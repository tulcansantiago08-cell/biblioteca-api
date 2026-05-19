package com.biblioteca.service;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.PrestamoResponse;
import java.util.List;

public interface PrestamoService {
    PrestamoResponse crear(PrestamoRequest request);
    List<PrestamoResponse> listarTodos();
    PrestamoResponse obtenerPorId(String id);
    PrestamoResponse devolver(String id);
    void eliminar(String id);
}
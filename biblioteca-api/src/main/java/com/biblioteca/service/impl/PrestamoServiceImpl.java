package com.biblioteca.service.impl;

import com.biblioteca.dto.PrestamoRequest;
import com.biblioteca.dto.PrestamoResponse;
import com.biblioteca.model.Prestamo;
import com.biblioteca.repository.PrestamoRepository;
import com.biblioteca.service.PrestamoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;

    @Override
    public PrestamoResponse crear(PrestamoRequest request) {
        Prestamo prestamo = new Prestamo();
        prestamo.setUsuarioId(request.getUsuarioId());
        prestamo.setEjemplarId(request.getEjemplarId());
        prestamo.setFechaPrestamo(LocalDate.now());
        prestamo.setFechaDevolucionEsperada(request.getFechaDevolucionEsperada());
        prestamo.setEstado("ACTIVO");
        return mapearRespuesta(prestamoRepository.save(prestamo));
    }

    @Override
    public List<PrestamoResponse> listarTodos() {
        return prestamoRepository.findAll()
                .stream()
                .map(this::mapearRespuesta)
                .collect(Collectors.toList());
    }

    @Override
    public PrestamoResponse obtenerPorId(String id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));
        return mapearRespuesta(prestamo);
    }

    @Override
    public PrestamoResponse devolver(String id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));
        prestamo.setEstado("DEVUELTO");
        return mapearRespuesta(prestamoRepository.save(prestamo));
    }

    @Override
    public void eliminar(String id) {
        prestamoRepository.deleteById(id);
    }

    private PrestamoResponse mapearRespuesta(Prestamo prestamo) {
        PrestamoResponse response = new PrestamoResponse();
        response.setId(prestamo.getId());
        response.setUsuarioId(prestamo.getUsuarioId());
        response.setEjemplarId(prestamo.getEjemplarId());
        response.setFechaPrestamo(prestamo.getFechaPrestamo());
        response.setFechaDevolucionEsperada(prestamo.getFechaDevolucionEsperada());
        response.setEstado(prestamo.getEstado());
        return response;
    }
}
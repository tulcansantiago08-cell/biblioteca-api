package com.biblioteca.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PrestamoResponse {
    private String id;
    private String usuarioId;
    private String ejemplarId;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucionEsperada;
    private String estado;
}
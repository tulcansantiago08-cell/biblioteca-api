package com.biblioteca.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class PrestamoRequest {
    private String usuarioId;
    private String ejemplarId;
    private LocalDate fechaDevolucionEsperada;
}
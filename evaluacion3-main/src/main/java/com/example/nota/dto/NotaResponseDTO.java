package com.example.nota.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor

public class NotaResponseDTO {
    private Long id;
    private String titulo;
    private String contenido;
    private Long usuarioId;

}

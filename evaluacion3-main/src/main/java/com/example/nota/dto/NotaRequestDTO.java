package com.example.nota.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class NotaRequestDTO {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 100, message = "El título no puede superar los 100 caracteres")
    @Schema(
            description = "Título de la nota",
            example = "Recordatorio"
    )
    private String titulo;

    @NotBlank(message = "El contenido es obligatorio")
    @Size(max = 255, message = "El contenido no puede superar los 255 caracteres")
    @Schema(
            description = "Contenido de la nota",
            example = "Comprar pan"
    )
    private String contenido;

    private Long usuarioId;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public void setContenido(String contenido) {
        this.contenido = contenido;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}
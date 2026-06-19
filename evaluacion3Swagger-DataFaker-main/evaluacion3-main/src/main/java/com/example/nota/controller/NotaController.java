package com.example.nota.controller;

import com.example.nota.dto.NotaRequestDTO;
import com.example.nota.model.Nota;
import com.example.nota.model.Usuario;
import com.example.nota.service.NotaService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;

import java.util.List;

@RestController
@RequestMapping("/api/notas")
@Tag(name = "Notas", description = "Operaciones relacionadas con notas")

public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    @GetMapping
    @Operation(summary = "Listar notas")
    @ApiResponse(responseCode = "200", description = "Listado obtenido correctamente")
    public List<Nota> listarNotas() { return notaService.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar nota por ID")
    @ApiResponse(responseCode = "200", description = "Nota encontrada")
    @ApiResponse(responseCode = "404", description = "Nota no encontrada")
    public Nota obtenerNota(@PathVariable Long id) {
        return notaService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear nota")
    @ApiResponse(responseCode = "201", description = "Nota creada")
    @ApiResponse(responseCode = "400", description = "Datos inválidos")
    public Nota crearNota(@Valid @RequestBody NotaRequestDTO dto) {


        Nota nota = new Nota();
        nota.setTitulo(dto.getTitulo());
        nota.setContenido(dto.getContenido());

        Usuario usuario = new Usuario();
        usuario.setId(dto.getUsuarioId());

        nota.setUsuario(usuario);

        return notaService.guardar(nota);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar nota")
    @ApiResponse(responseCode = "200", description = "Nota actualizada")
    @ApiResponse(responseCode = "404", description = "Nota no encontrada")
    public Nota actualizarNota(
            @PathVariable Long id,
            @Valid @RequestBody NotaRequestDTO dto) {

        Nota notaActualizada = new Nota();
        notaActualizada.setTitulo(dto.getTitulo());
        notaActualizada.setContenido(dto.getContenido());

        return notaService.actualizar(id, notaActualizada);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Eliminar nota")
    @ApiResponse(responseCode = "204", description = "Nota eliminada")
    @ApiResponse(responseCode = "404", description = "Nota no encontrada")
    public void eliminarNota(@PathVariable Long id) {
        notaService.eliminar(id);
    }
}
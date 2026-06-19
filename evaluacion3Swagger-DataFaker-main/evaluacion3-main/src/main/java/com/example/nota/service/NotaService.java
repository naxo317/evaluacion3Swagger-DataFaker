package com.example.nota.service;

import com.example.nota.model.Nota;
import com.example.nota.model.Usuario;
import com.example.nota.repository.NotaRepository;

import com.example.nota.repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {
    private final UsuarioRepository usuarioRepository;
    private final NotaRepository notaRepository;

    public NotaService(NotaRepository notaRepository, UsuarioRepository usuarioRepository) {
        this.notaRepository = notaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // LISTAR
    public List<Nota> listarTodas() {
        return notaRepository.findAll();
    }

    // BUSCAR POR ID
    public Nota buscarPorId(Long id) {
        return notaRepository.findById(id).orElse(null);
    }

    // GUARDAR
    public Nota guardar(Nota nota) {

        if (nota.getUsuario() == null || nota.getUsuario().getId() == null) {
            throw new RuntimeException("Debe indicar un usuario");
        }

        Usuario usuario = usuarioRepository.findById(nota.getUsuario().getId())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        nota.setUsuario(usuario);

        return notaRepository.save(nota);
    }

    // ACTUALIZAR
    public Nota actualizar(Long id, Nota notaNueva) {

        Nota nota = notaRepository.findById(id).orElse(null);

        if (nota != null) {
            nota.setTitulo(notaNueva.getTitulo());
            nota.setContenido(notaNueva.getContenido());

            return notaRepository.save(nota);
        }

        return null;
    }

    // ELIMINAR
    public void eliminar(Long id) {
        notaRepository.deleteById(id);
    }

}
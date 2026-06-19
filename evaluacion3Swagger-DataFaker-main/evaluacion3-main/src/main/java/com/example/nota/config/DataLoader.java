package com.example.nota.config;

import com.example.nota.model.Nota;
import com.example.nota.model.Usuario;
import com.example.nota.repository.NotaRepository;
import com.example.nota.repository.UsuarioRepository;

import net.datafaker.Faker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Random;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private NotaRepository notaRepository;

    @Override
    public void run(String... args) throws Exception {

        // Evitar crear datos duplicados cada vez que reinicia
        if (usuarioRepository.count() > 0) {
            return;
        }

        Faker faker = new Faker();
        Random random = new Random();

        // Crear usuarios
        for (int i = 0; i < 10; i++) {

            Usuario usuario = new Usuario();

            usuario.setNombre(
                    faker.name().fullName());

            usuario.setEmail(
                    faker.internet().emailAddress());

            usuario.setPassword(
                    faker.internet().password());

            usuarioRepository.save(usuario);
        }

        // Obtener usuarios creados
        List<Usuario> usuarios = usuarioRepository.findAll();

        // Crear notas
        for (int i = 0; i < 30; i++) {

            Nota nota = new Nota();

            nota.setTitulo(
                    faker.book().title());

            nota.setContenido(
                    faker.lorem().paragraph());

            nota.setUsuario(
                    usuarios.get(
                            random.nextInt(
                                    usuarios.size())));

            notaRepository.save(nota);
        }

        System.out.println("=================================");
        System.out.println("DATOS FALSOS GENERADOS");
        System.out.println("Usuarios creados: 10");
        System.out.println("Notas creadas: 30");
        System.out.println("=================================");
    }
}
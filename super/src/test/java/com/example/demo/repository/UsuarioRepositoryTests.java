package com.example.demo.repository;

import com.example.demo.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class UsuarioRepositoryTests {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Test
    void shouldSaveAndFindByLogin() {
        Usuario usuario = Usuario.builder()
                .login("testuser")
                .senha("password")
                .build();

        usuarioRepository.save(usuario);

        Optional<Usuario> found = usuarioRepository.findByLogin("testuser");

        assertTrue(found.isPresent());
        assertEquals("testuser", found.get().getLogin());
    }
}

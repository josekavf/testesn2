package com.example.demo.service;

import com.example.demo.entity.Usuario;
import com.example.demo.repository.UsuarioRepository;
import com.example.demo.config.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class UsuarioServiceTests {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @InjectMocks
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void shouldRegisterUser() {
        Usuario usuario = new Usuario();
        usuario.setLogin("testuser");
        usuario.setSenha("rawpassword");

        when(passwordEncoder.encode("rawpassword")).thenReturn("encodedpassword");
        when(usuarioRepository.save(any(Usuario.class))).thenReturn(usuario);

        Usuario saved = usuarioService.registrar(usuario);

        assertNotNull(saved);
        assertEquals("encodedpassword", saved.getSenha());
        verify(usuarioRepository, times(1)).save(usuario);
    }

    @Test
    void shouldLoginSuccessfully() {
        Usuario usuario = new Usuario();
        usuario.setLogin("testuser");
        usuario.setSenha("encodedpassword");

        when(usuarioRepository.findByLogin("testuser")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("rawpassword", "encodedpassword")).thenReturn(true);
        when(jwtUtil.generateToken("testuser")).thenReturn("jwt-token");

        String token = usuarioService.login("testuser", "rawpassword");

        assertEquals("jwt-token", token);
    }

    @Test
    void shouldFailLoginWithWrongPassword() {
        Usuario usuario = new Usuario();
        usuario.setLogin("testuser");
        usuario.setSenha("encodedpassword");

        when(usuarioRepository.findByLogin("testuser")).thenReturn(Optional.of(usuario));
        when(passwordEncoder.matches("wrongpassword", "encodedpassword")).thenReturn(false);

        assertThrows(RuntimeException.class, () -> {
            usuarioService.login("testuser", "wrongpassword");
        });
    }
}

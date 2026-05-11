package com.example.demo.service;

import com.example.demo.entity.Cliente;
import com.example.demo.repository.ClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTests {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;

    @Test
    void shouldSaveCliente() {
        Cliente cliente = Cliente.builder()
                .nome("João Silva")
                .cpf("123.456.789-00")
                .email("joao@example.com")
                .build();

        when(clienteRepository.save(any(Cliente.class))).thenReturn(cliente);

        Cliente saved = clienteService.save(cliente);

        assertNotNull(saved);
        assertEquals("João Silva", saved.getNome());
        verify(clienteRepository, times(1)).save(cliente);
    }

    @Test
    void shouldFindAllClientes() {
        Cliente c1 = Cliente.builder().nome("João").build();
        Cliente c2 = Cliente.builder().nome("Maria").build();

        when(clienteRepository.findAll()).thenReturn(List.of(c1, c2));

        List<Cliente> clientes = clienteService.findAll();

        assertEquals(2, clientes.size());
        verify(clienteRepository, times(1)).findAll();
    }

    @Test
    void shouldFindClienteById() {
        Cliente cliente = Cliente.builder().id(1L).nome("João").build();

        when(clienteRepository.findById(1L)).thenReturn(Optional.of(cliente));

        Optional<Cliente> found = clienteService.findById(1L);

        assertTrue(found.isPresent());
        assertEquals("João", found.get().getNome());
        verify(clienteRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnEmptyWhenClienteNotFound() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Cliente> found = clienteService.findById(99L);

        assertTrue(found.isEmpty());
        verify(clienteRepository, times(1)).findById(99L);
    }

    @Test
    void shouldDeleteCliente() {
        doNothing().when(clienteRepository).deleteById(1L);

        clienteService.deleteById(1L);

        verify(clienteRepository, times(1)).deleteById(1L);
    }
}

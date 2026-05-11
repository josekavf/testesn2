package com.example.demo.service;

import com.example.demo.entity.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTests {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @Test
    void shouldSaveProduto() {
        Produto produto = Produto.builder()
                .nome("Feijão")
                .preco(new BigDecimal("8.50"))
                .build();

        when(produtoRepository.save(any(Produto.class))).thenReturn(produto);

        Produto saved = produtoService.save(produto);

        assertNotNull(saved);
        assertEquals("Feijão", saved.getNome());
        verify(produtoRepository, times(1)).save(produto);
    }

    @Test
    void shouldFindAllProdutos() {
        Produto p1 = Produto.builder().nome("Arroz").preco(new BigDecimal("20.00")).build();
        Produto p2 = Produto.builder().nome("Macarrão").preco(new BigDecimal("5.00")).build();
        
        when(produtoRepository.findAll()).thenReturn(java.util.List.of(p1, p2));

        java.util.List<Produto> produtos = produtoService.findAll();

        assertEquals(2, produtos.size());
        verify(produtoRepository, times(1)).findAll();
    }

    @Test
    void shouldFindProdutoById() {
        Produto produto = Produto.builder().id(1L).nome("Leite").preco(new BigDecimal("6.00")).build();
        
        when(produtoRepository.findById(1L)).thenReturn(java.util.Optional.of(produto));

        java.util.Optional<Produto> found = produtoService.findById(1L);

        assertTrue(found.isPresent());
        assertEquals("Leite", found.get().getNome());
        verify(produtoRepository, times(1)).findById(1L);
    }

    @Test
    void shouldReturnEmptyWhenProdutoNotFound() {
        when(produtoRepository.findById(99L)).thenReturn(java.util.Optional.empty());

        java.util.Optional<Produto> found = produtoService.findById(99L);

        assertTrue(found.isEmpty());
        verify(produtoRepository, times(1)).findById(99L);
    }

    @Test
    void shouldDeleteProduto() {
        doNothing().when(produtoRepository).deleteById(1L);

        produtoService.deleteById(1L);

        verify(produtoRepository, times(1)).deleteById(1L);
    }
}

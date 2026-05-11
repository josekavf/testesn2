package com.example.demo.controller;

import com.example.demo.config.CustomUserDetailsService;
import com.example.demo.config.JwtUtil;
import com.example.demo.entity.Produto;
import com.example.demo.service.ProdutoService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProdutoController.class)
@AutoConfigureMockMvc
class ProdutoControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ProdutoService produtoService;

    @MockitoBean
    private JwtUtil jwtUtil;

    @MockitoBean
    private CustomUserDetailsService customUserDetailsService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    @WithMockUser
    void shouldCreateProduto() throws Exception {
        Produto produto = Produto.builder()
                .nome("Macarrão")
                .preco(new BigDecimal("5.90"))
                .build();

        when(produtoService.save(any(Produto.class))).thenReturn(produto);

        mockMvc.perform(post("/api/produtos")
                        .with(csrf())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(produto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Macarrão"));
    }

    @Test
    @WithMockUser
    void shouldGetAllProdutos() throws Exception {
        Produto produto = Produto.builder().nome("Macarrão").build();
        when(produtoService.findAll()).thenReturn(List.of(produto));

        mockMvc.perform(get("/api/produtos"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("Macarrão"));
    }

    @Test
    @WithMockUser
    void shouldGetProdutoById() throws Exception {
        Produto produto = Produto.builder().id(1L).nome("Macarrão").build();
        when(produtoService.findById(1L)).thenReturn(Optional.of(produto));

        mockMvc.perform(get("/api/produtos/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Macarrão"));
    }

    @Test
    @WithMockUser
    void shouldDeleteProduto() throws Exception {
        mockMvc.perform(delete("/api/produtos/1")
                        .with(csrf()))
                .andExpect(status().isNoContent());
    }
}

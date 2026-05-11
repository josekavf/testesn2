package com.example.demo.repository;

import com.example.demo.entity.Produto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class ProdutoRepositoryTests {

    @Autowired
    private ProdutoRepository produtoRepository;

    @Test
    void shouldSaveAndFindByName() {
        Produto produto = Produto.builder()
                .nome("Arroz")
                .preco(new BigDecimal("25.50"))
                .categoria("Alimentos")
                .dataValidade(LocalDate.now().plusMonths(6))
                .quantidadeEstoque(100)
                .build();

        Produto saved = produtoRepository.save(produto);
        assertNotNull(saved.getId());

        Optional<Produto> found = produtoRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Arroz", found.get().getNome());
    }
}

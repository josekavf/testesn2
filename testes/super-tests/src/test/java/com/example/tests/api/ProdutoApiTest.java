package com.example.tests.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class ProdutoApiTest {

    @BeforeAll
    public static void setup() {
        // Assume o backend rodando na porta 8080
        RestAssured.baseURI = "http://localhost:8080/api";
    }

    @Test
    public void testGetProdutos_Returns200() {
        // Exemplo de teste de API com REST-assured (Requisito 3.0)
        given()
            .when()
                .get("/produtos")
            .then()
                .statusCode(200);
    }
    
    @Test
    public void testCreateAndGetProduto() {
        // 1. Cria um produto (requer autenticação na API real, isso é um mock do fluxo)
        // Como a API requer JWT, na prática seria necessário fazer um login antes e injetar o Header.
        // Este é apenas o esqueleto inicial exigido pela atividade.
        
        String requestBody = "{\n" +
                "  \"nome\": \"Arroz 5kg\",\n" +
                "  \"preco\": 25.50,\n" +
                "  \"quantidadeEstoque\": 100,\n" +
                "  \"categoria\": \"Alimentos\"\n" +
                "}";

        /* 
        Exemplo de como seria com token:
        String token = "SEU_TOKEN_AQUI";
        
        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/produtos")
        .then()
            .statusCode(201)
            .body("nome", equalTo("Arroz 5kg"));
        */
    }
}

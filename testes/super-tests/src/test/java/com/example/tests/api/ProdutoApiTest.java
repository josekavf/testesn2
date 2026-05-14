package com.example.tests.api;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProdutoApiTest {

    private static String token;

    @BeforeAll
    public static void setup() {
        // Assume o backend rodando na porta 8080
        RestAssured.baseURI = "http://localhost:8080/api";

        // 1. Opcional: Tenta criar um usuário de teste para garantir que o login funcionará
        // Ignora se o usuário já existir no banco
        String usuarioBody = "{\"login\": \"admin_teste\", \"senha\": \"123456\"}";
        try {
            given().contentType(ContentType.JSON).body(usuarioBody).post("/auth/register");
        } catch (Exception e) {
            // Segue em frente
        }

        // 2. Faz o login para capturar o Token JWT gerado pelo AuthController
        token = given()
                    .contentType(ContentType.JSON)
                    .body(usuarioBody)
                .when()
                    .post("/auth/login")
                .then()
                    .statusCode(200)
                    .extract()
                    .path("token"); // Extrai o valor do campo "token" do AuthResponse
    }

    @Test
    @Order(1)
    public void testGetProdutos_Returns200() {
        // Agora injetamos o token no header para passar pelo JwtFilter
        given()
            .header("Authorization", "Bearer " + token)
        .when()
            .get("/produtos")
        .then()
            .statusCode(200);
    }
    
    @Test
    @Order(2)
    public void testCreateProduto() {
        // Testa a criação de um produto usando o Token válido
        String requestBody = "{\n" +
                "  \"nome\": \"Café Especial 500g\",\n" +
                "  \"preco\": 22.90,\n" +
                "  \"quantidadeEstoque\": 50,\n" +
                "  \"categoria\": \"Bebidas\"\n" +
                "}";

        given()
            .header("Authorization", "Bearer " + token)
            .contentType(ContentType.JSON)
            .body(requestBody)
        .when()
            .post("/produtos")
        .then()
            .statusCode(anyOf(is(200), is(201))) // Aceita 200 OK ou 201 Created
            .body("nome", equalTo("Café Especial 500g"))
            .body("preco", equalTo(22.9f));
    }
}
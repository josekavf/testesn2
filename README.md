# Projeto N2: Desenvolvimento de Sistema com Testes Automatizados

Este repositório contém a entrega final para a avaliação N2 da disciplina de Testes de Software.

**Integrantes:**
- Daniel Douglas
- Jose Carlos Vaz Felipe
- Lucas Alves dos Reis
- Pedro Henrique Spindola

## Descrição da Proposta
O sistema "Super" é uma aplicação de gestão de varejo focado em pequenos supermercados. Ele permite o cadastro e controle de **Clientes** e **Produtos**, além de gerenciar **Usuários** do sistema com autenticação segura.git 

A arquitetura segue o modelo Cliente-Servidor (Full Stack).

## Tecnologias Utilizadas

### Back-end (`/super`)
- **Java 21** e **Spring Boot 3.4.1**
- **Spring Data JPA** e **PostgreSQL** para persistência
- **Spring Security** + **JWT** para autenticação e autorização
- **Swagger/OpenAPI** para documentação da API

### Front-end (`/super-web`)
- **React 18** com **Vite** e **TypeScript**
- **Tailwind CSS** e **Shadcn/ui** para interface de usuário
- **Zustand** para gerenciamento de estado (Autenticação)
- **React Hook Form** + **Zod** para validação de formulários
- **Axios** para consumo da API

### Testes Automatizados (`/testes/super-tests`)
- **JUnit 5** para testes unitários.
- **REST-assured** para testes de API (Integração).
- **Selenium WebDriver** para testes E2E (Interface).

---

## Instruções para Execução do Ambiente

### 1. Back-end
1. Certifique-se de ter o Java 21 e o PostgreSQL instalados.
2. Atualize as credenciais do banco de dados no arquivo `super/src/main/resources/application.properties`.
3. Navegue até a pasta `super` e execute:
   ```bash
   ./mvnw spring-boot:run
   ```
4. A API estará disponível em: `http://localhost:8080/api`
5. A documentação (Swagger) estará em: `http://localhost:8080/swagger-ui/index.html`

### 2. Front-end
1. Certifique-se de ter o Node.js (v18+) instalado.
2. Navegue até a pasta `super-web`.
3. Instale as dependências:
   ```bash
   npm install
   ```
4. Inicie o servidor de desenvolvimento:
   ```bash
   npm run dev
   ```
5. Acesse o sistema no navegador: `http://localhost:5173`

### 3. Testes Automatizados
1. Para rodar os testes unitários (backend), navegue até `super` e execute:
   ```bash
   ./mvnw test
   ```
2. Para rodar os testes E2E e de API, o Backend e o Frontend **devem estar rodando**.
3. Navegue até a pasta `testes/super-tests` e execute:
   ```bash
   mvn test
   ```

## Vídeo Demonstrativo
Confira a execução do sistema e dos testes no vídeo abaixo:

https://github.com/josekavf/testesn2/blob/master/demostracao_n2_ts.mp4
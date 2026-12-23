# 🔐 Event City – Desafio TDD, Validação e Segurança (OAuth2 / JWT)

## Sobre o desafio

O projeto **Event City** faz parte de um desafio prático de desenvolvimento backend utilizando Java e Spring Boot, com foco na implementação de funcionalidades guiadas por testes de integração previamente definidos (**TDD**), aplicando **regras de validação (Bean Validation)** e **controle de acesso com Spring Security, OAuth2 e JWT**.

O objetivo foi analisar a suíte de testes disponibilizada (`CityControllerIT` e `EventControllerIT`), compreender os comportamentos esperados para cada perfil de usuário (`Público`, `CLIENT` e `ADMIN`) e implementar todas as camadas necessárias para atender aos 12 cenários exigidos.

### 🎯 Competências avaliadas
* Desenvolvimento TDD de API REST com Java e Spring Boot
* Implementação de segurança com Spring Security e OAuth2
* Controle de acesso por rotas e perfis de usuário
* Validação de dados com Bean Validation

---

## 🧩 Modelo de Domínio

<img width="975" height="394" alt="image" src="https://github.com/user-attachments/assets/efaa8542-376f-4a09-b8d2-3a7411144450" />

---

## 📌 Requisitos e Cenários Implementados

O desafio contemplou **12 cenários** obrigatórios validados por testes automatizados:

### Eventos (`/events`)
* `POST /events` deve retornar **401 Unauthorized** para usuário não logado.
* `POST /events` deve retornar **201 Created** para `CLIENT` logado e dados corretos.
* `POST /events` deve retornar **201 Created** para `ADMIN` logado e dados corretos.
* `POST /events` deve retornar **422 Unprocessable Entity** para `ADMIN` logado e nome em branco.
* `POST /events` deve retornar **422 Unprocessable Entity** para `ADMIN` logado e data no passado.
* `POST /events` deve retornar **422 Unprocessable Entity** para `ADMIN` logado e cidade nula.
* `GET /events` deve retornar **200 OK** com página de recursos.

### Cidades (`/cities`)
* `POST /cities` deve retornar **401 Unauthorized** para usuário não logado.
* `POST /cities` deve retornar **403 Forbidden** para `CLIENT` logado.
* `POST /cities` deve retornar **201 Created** para `ADMIN` logado e dados corretos.
* `POST /cities` deve retornar **422 Unprocessable Entity** para `ADMIN` logado e nome em branco.
* `GET /cities` deve retornar **200 OK** com todos os recursos ordenados por nome.

---

## 🏗️ Solução desenvolvida

Para atender a todos os cenários dos testes, foram implementadas as seguintes camadas e configurações:

* **Entities & Projections**: Mapeamento JPA de `City`, `Event`, `User` (`UserDetails`) e `Role` (`GrantedAuthority`), além de `UserDetailsProjection` para otimização da consulta nativa de autenticação.
* **DTOs & Bean Validation**: Regras declarativas nos objetos de transferência (`@NotBlank`, `@FutureOrPresent`, `@NotNull`).
* **Repositories**: Acesso a dados com Spring Data JPA, incluindo ordenação alfabética e consulta de usuários com seus respectivos perfis.
* **Services**: Regras de negócio, paginação de eventos, ordenação de cidades e implementação de `UserDetailsService`.
* **Controllers**: Exposição dos endpoints REST com `@Valid` e controle de acesso por perfil via `@PreAuthorize`.
* **Security (OAuth2 / JWT)**: Configuração do Authorization Server e Resource Server com tokens JWT e criptografia de senhas com `BCryptPasswordEncoder`.
* **Exception Handling**: Tratamento centralizado com `@ControllerAdvice` retornando respostas padronizadas para erros de validação (`422 Unprocessable Entity`) e negócio.

---

## 🛠 Tecnologias utilizadas

* **Java 25**
* **Spring Boot 4.0.6**
* **Spring Security & OAuth2 Authorization / Resource Server (JWT)**
* **Spring Data JPA / Hibernate**
* **Bean Validation (Jakarta Validation)**
* **Maven**
* **JUnit 5 & MockMvc**
* **H2 Database**

---

## 🧪 Testes da API

Os testes automatizados podem ser executados via Maven (`./mvnw test`) ou manualmente utilizando **Bruno** ou **Postman**.

### 1. Autenticação (Obter Token JWT)
**Método:** `POST`  
**URL:** `http://localhost:8080/oauth2/token`  
**Auth:** Basic Auth (`client_id` / `client_secret`)  
**Body (`x-www-form-urlencoded`):**
* `grant_type`: `password`
* `username`: `ana@gmail.com` *(CLIENT)* ou `bob@gmail.com` *(ADMIN)*
* `password`: `123456`

### 2. Endpoints disponíveis

| Método | Endpoint | Permissão | Descrição |
| :--- | :--- | :--- | :--- |
| `POST` | `/oauth2/token` | Público (Basic Auth) | Gera o token JWT de acesso |
| `GET` | `/cities` | Público | Lista todas as cidades ordenadas por nome (`200 OK`) |
| `POST` | `/cities` | `ROLE_ADMIN` | Cadastra uma nova cidade (`201 Created`) |
| `GET` | `/events` | Público | Lista os eventos de forma paginada (`200 OK`) |
| `POST` | `/events` | `ROLE_CLIENT` ou `ROLE_ADMIN` | Cadastra um novo evento (`201 Created`) |

### Exemplos de requisições

#### Cadastrar evento (`POST /events`)
**Header:** `Authorization: Bearer <access_token>`  
**Body (JSON):**
```json
{
    "name": "Expo XP",
    "date": "2027-05-18",
    "url": "https://expoxp.com.br",
    "cityId": 1
}
```
* **Sucesso (`CLIENT` ou `ADMIN` com dados válidos):** `HTTP 201 Created`
* **Sem autenticação:** `HTTP 401 Unauthorized`
* **Dados inválidos (nome em branco, data no passado ou `cityId` nulo):** `HTTP 422 Unprocessable Entity`

#### Cadastrar cidade (`POST /cities`)
**Header:** `Authorization: Bearer <access_token>`  
**Body (JSON):**
```json
{
    "name": "Recife"
}
```
* **Sucesso (`ADMIN` com dados válidos):** `HTTP 201 Created`
* **Acesso negado (`CLIENT` logado):** `HTTP 403 Forbidden`
* **Sem autenticação:** `HTTP 401 Unauthorized`
* **Dados inválidos (nome em branco):** `HTTP 422 Unprocessable Entity`

---

## 📚 Aprendizados

Durante o desenvolvimento deste desafio, foram consolidados conceitos essenciais do ecossistema Spring:

* Desenvolvimento orientado a testes (TDD) utilizando testes de integração com `MockMvc`.
* Implementação de autenticação e autorização com Spring Security, OAuth2 e JWT.
* Controle de acesso granular por rotas e perfis de usuário (`@PreAuthorize`).
* Validação declarativa de entrada com Bean Validation e tratamento global para retorno `422 Unprocessable Entity`.
* Paginação e ordenação de consultas com Spring Data JPA.
* Execução e validação de fluxos autenticados utilizando Bruno.

---

## 👤 Autor e Créditos

**Rafael Artur F Quaresma**

📌 *Implementação de TDD, Validação e Segurança realizada a partir de um projeto-base fornecido pela plataforma, como parte de uma atividade prática do curso **Java Spring Expert**, da **DevSuperior**.*

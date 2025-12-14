# Desafio 3: CRUD de Clientes

Este projeto é a solução para o desafio de implementar um CRUD completo (Create, Read, Update, Delete) de web services REST para um recurso de clientes. Ele foi desenvolvido como parte do curso **Java Spring Profissional, com professor Nelio Alves**.

## Tecnologias Utilizadas

O projeto foi desenvolvido em Java, utilizando o framework Spring Boot e o gerenciador de dependências Maven.

* **Linguagem:** Java 21
* **Framework:** Spring Boot
* **Persistência:** Spring Data JPA / Hibernate
* **Banco de Dados:** H2 Database (em memória)
* **APIs Web:** Spring WebMVC
* **Validação:** Jakarta Validation / Hibernate Validator

## Funcionalidades (API REST)

O projeto implementa as cinco operações básicas de CRUD para a entidade `Client`:

| Método HTTP | Endpoint | Descrição |
| :--- | :--- | :--- |
| `GET` | `/clients/{id}` | Busca um cliente por ID. |
| `GET` | `/clients` | Retorna uma lista de clientes paginada. |
| `POST` | `/clients` | Insere um novo recurso de cliente. |
| `PUT` | `/clients/{id}` | Atualiza um cliente existente por ID. |
| `DELETE` | `/clients/{id}` | Deleta um cliente por ID. |

## Modelo de Dados (Entidade Client)

A entidade `Client` possui a seguinte estrutura, mapeada para a tabela `tb_client` no banco de dados:

| Atributo | Tipo Java | Coluna DB | Descrição |
| :--- | :--- | :--- | :--- |
| `id` | `Long` | `id` | Chave primária. |
| `name` | `String` | `name` | Nome do cliente. |
| `cpf` | `String` | `cpf` | CPF do cliente (Único). |
| `income` | `Double` | `income` | Renda do cliente. |
| `birthDate` | `LocalDate` | `birth_date` | Data de nascimento. |
| `children` | `Integer` | `children` | Quantidade de filhos. |

O banco de dados H2 é inicializado com um *seed* de 10 clientes ao iniciar a aplicação.

## Tratamento de Exceções e Validação

O projeto implementa tratamento de exceções global (`@ControllerAdvice`) e validação de dados conforme as especificações do desafio.

1.  **Recurso Não Encontrado (404 Not Found)**
    * Retornado nos endpoints `GET /clients/{id}`, `PUT /clients/{id}` e `DELETE /clients/{id}` quando o ID não existe.
    * Exceção lançada: `ResourceNotFoundException`.

2.  **Erros de Validação (422 Unprocessable Entity)**
    * Retornado nos endpoints `POST /clients` e `PUT /clients/{id}` quando os dados são inválidos.
    * As mensagens são customizadas e retornadas em uma estrutura de erro de validação.
    * **Regras de Validação Aplicadas:**
        * `name`: Não pode ser vazio (`@NotBlank`).
        * `birthDate`: Não pode ser uma data futura (`@PastOrPresent`).
        * `income`: Deve ser um número positivo (`@Positive`).
        * `children`: Deve ser zero ou positivo (`@PositiveOrZero`).

## Como Executar o Projeto

1.  **Clone o repositório:**
    ```bash
    git clone <URL_DO_SEU_REPOSITORIO>
    cd desafio3-crud-de-clientes
    ```

2.  **Execute a aplicação (usando o Maven Wrapper):**
    ```bash
    # No Linux/macOS
    ./mvnw spring-boot:run
    
    # No Windows
    .\mvnw.cmd spring-boot:run
    ```

3.  **Acesse a API:**
    * A aplicação será iniciada na porta 8080 (padrão).
    * Os endpoints REST estarão disponíveis em `http://localhost:8080/clients`.

4.  **Acesse o Console H2 (Opcional):**
    * O console do banco de dados H2 está habilitado em: `http://localhost:8080/h2-console`.
    * Credenciais de conexão:
        * **JDBC URL:** `jdbc:h2:mem:testdb`
        * **User Name:** `sa`
        * **Password:** (Vazio)
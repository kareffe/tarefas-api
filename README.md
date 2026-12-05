# API de Tarefas

API REST para gerenciamento de tarefas (CRUD), construída com **Spring Boot** como projeto de estudo e portfólio. Inclui validação, tratamento global de erros, documentação interativa com Swagger, testes automatizados e banco PostgreSQL rodando em Docker.

## Tecnologias

- Java 21
- Spring Boot 4.2.0 (Spring Web MVC, Spring Data JPA, Bean Validation)
- PostgreSQL 16 (via Docker Compose)
- H2 (apenas nos testes)
- springdoc-openapi (Swagger UI)
- JUnit 5, Mockito e MockMvc
- Lombok
- Maven

## Funcionalidades

- Criar, listar, buscar, atualizar e excluir tarefas
- Filtrar tarefas por status
- Prioridades (`BAIXA`, `MEDIA`, `ALTA`) e status (`PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDA`)
- Validação dos dados de entrada
- Respostas de erro padronizadas em JSON
- Documentação interativa da API

## Endpoints

| Método | Rota                 | Descrição                                   | Retorno |
|--------|----------------------|---------------------------------------------|---------|
| POST   | `/api/tarefas`       | Cria uma tarefa                             | 201     |
| GET    | `/api/tarefas`       | Lista tarefas (filtro opcional `?status=`)  | 200     |
| GET    | `/api/tarefas/{id}`  | Busca uma tarefa pelo id                    | 200     |
| PUT    | `/api/tarefas/{id}`  | Atualiza uma tarefa                         | 200     |
| DELETE | `/api/tarefas/{id}`  | Exclui uma tarefa                           | 204     |

### Exemplo de requisição

```json
POST /api/tarefas
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Revisar controllers e services",
  "prioridade": "ALTA"
}
```

### Exemplo de resposta

```json
{
  "id": 1,
  "titulo": "Estudar Spring Boot",
  "descricao": "Revisar controllers e services",
  "status": "PENDENTE",
  "prioridade": "ALTA",
  "criadaEm": "2026-12-02T10:39:22.030591"
}
```

### Formato dos erros

```json
{
  "status": 400,
  "mensagem": "Dados inválidos",
  "campos": { "titulo": "O título é obrigatório" },
  "timestamp": "2026-12-02T10:45:10.123"
}
```

## Como executar

### Pré-requisitos

- JDK 21
- Docker Desktop (com Docker Compose)

### Passo a passo

1. Clone o repositório:

   ```bash
   git clone https://github.com/kareffe/tarefas-api.git
   cd tarefas-api
   ```

2. Crie o arquivo `.env` na raiz a partir do exemplo e defina sua senha:

   ```bash
   cp .env.example .env
   ```

   No Windows (cmd): `copy .env.example .env`

3. Suba o banco de dados:

   ```bash
   docker compose up -d
   ```

4. Execute a aplicação (a partir da raiz do projeto):

   ```bash
   ./mvnw spring-boot:run
   ```

   No Windows (cmd): `mvnw spring-boot:run`

5. Acesse a documentação em: <http://localhost:8080/swagger-ui.html>

## Testes

```bash
./mvnw test
```

- **Service:** testes unitários com JUnit 5 e Mockito
- **Controller:** testes de camada web com `@WebMvcTest` e MockMvc, incluindo os casos de erro (400 e 404)
- Os testes usam H2 em memória, então não dependem do Docker

## Estrutura do projeto

```
src/main/java/com/example/tarefas
├── config        # configuração do OpenAPI/Swagger
├── controller    # endpoints REST
├── dto           # objetos de entrada e saída (records)
├── exception     # exceções e tratamento global de erros
├── model         # entidade e enums
├── repository    # acesso a dados (Spring Data JPA)
└── service       # regras de negócio
```

## Próximos passos

- [ ] Autenticação e autorização com Spring Security e JWT
- [ ] Migrations do banco com Flyway
- [ ] Paginação e ordenação na listagem
- [ ] Dockerfile para a aplicação
- [ ] Deploy

## Autor

**Kauan Reis Fernandes**
GitHub: [@kareffe](https://github.com/kareffe)

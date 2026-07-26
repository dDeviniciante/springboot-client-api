# 🚀 Spring Boot Client API

API REST desenvolvida utilizando **Java + Spring Boot** para gerenciamento de clientes.

Este projeto foi desenvolvido durante meus estudos de Spring Boot com o objetivo de praticar conceitos fundamentais do desenvolvimento de APIs REST, como arquitetura em camadas, persistência de dados, validação de informações e tratamento global de exceções.

---

# 📌 Objetivos do Projeto

- Desenvolver uma API REST utilizando Spring Boot
- Aplicar arquitetura em camadas (Controller, Service e Repository)
- Utilizar Spring Data JPA para persistência de dados
- Implementar operações CRUD
- Validar dados utilizando Bean Validation
- Implementar tratamento global de exceções
- Praticar boas práticas de desenvolvimento

---

# 🛠 Tecnologias Utilizadas

| Tecnologia | Descrição |
|------------|-----------|
| Java | Linguagem principal |
| Spring Boot | Framework para construção da API |
| Spring Data JPA | Persistência de dados |
| Hibernate | Implementação da JPA |
| Bean Validation | Validação dos dados recebidos |
| Maven | Gerenciamento de dependências |
| H2 Database | Banco de dados em memória |
| Postman | Testes dos endpoints |

---

# 📂 Arquitetura

O projeto foi organizado seguindo a arquitetura em camadas recomendada pelo Spring Boot.

```
Cliente

   │

   ▼

Controller

   │

   ▼

Service

   │

   ▼

Repository

   │

   ▼

Banco de Dados
```

Estrutura do projeto:

```
src/main/java

controllers
 └── handlers

dto

entities

repositories

services
 └── exceptions
```

---

# ✅ Funcionalidades

- [x] Cadastro de clientes
- [x] Listagem de clientes
- [x] Busca por ID
- [x] Atualização de clientes
- [x] Exclusão de clientes
- [x] Validação dos dados
- [x] Tratamento global de exceções
- [x] Respostas HTTP personalizadas

---

# 🌐 Endpoints

| Método | Endpoint | Descrição |
|---------|----------|-----------|
| GET | `/clients` | Lista todos os clientes |
| GET | `/clients/{id}` | Busca um cliente por ID |
| POST | `/clients` | Cadastra um novo cliente |
| PUT | `/clients/{id}` | Atualiza um cliente |
| DELETE | `/clients/{id}` | Remove um cliente |

---

# ✔ Validação dos Dados

Foram implementadas validações utilizando **Bean Validation**.

### Nome

Obrigatório.

```java
@NotBlank(message = "Campo Requerido")
```

### Data de nascimento

Não pode ser uma data futura.

```java
@PastOrPresent(message = "Data de nascimento não pode ser futura")
```

Quando uma validação falha, a API retorna:

```
422 Unprocessable Entity
```

Exemplo:

```json
{
    "timestamp": "...",
    "status": 422,
    "error": "Dados inválidos",
    "path": "/clients",
    "errors": [
        {
            "fieldName": "name",
            "message": "Campo Requerido"
        }
    ]
}
```

---

# ⚠ Tratamento Global de Exceções

Foi implementado tratamento global de exceções utilizando:

- `@ControllerAdvice`
- `@ExceptionHandler`

Quando um recurso não é encontrado, a API retorna:

```
404 Not Found
```

Exemplo:

```json
{
    "timestamp": "...",
    "status": 404,
    "error": "Recurso não encontrado",
    "path": "/clients/99"
}
```

Fluxo do tratamento:

```
ResourceNotFoundException
          │
          ▼
ControllerExceptionHandler
          │
          ▼
CustomError
          │
          ▼
ResponseEntity
          │
          ▼
Resposta JSON
```

---

# 💾 Banco de Dados

Durante o desenvolvimento foi utilizado o banco de dados **H2**.

Os registros iniciais são carregados automaticamente através do arquivo:

```
import.sql
```

---

# ▶ Como executar o projeto

Clone o repositório:

```bash
git clone https://github.com/SEU-USUARIO/springboot-client-api.git
```

Entre na pasta:

```bash
cd springboot-client-api
```

Execute a aplicação:

```bash
./mvnw spring-boot:run
```

Ou execute diretamente pela IDE (IntelliJ IDEA).

---

# 🧪 Testes

Todos os endpoints foram testados utilizando o **Postman**.

Foram validados os seguintes cenários:

- ✅ Cadastro de cliente
- ✅ Busca por ID
- ✅ Atualização
- ✅ Exclusão
- ✅ Recurso inexistente (404)
- ✅ Validação de campos obrigatórios (422)
- ✅ Validação de data futura (422)

---

# 📚 Conceitos praticados

Durante o desenvolvimento deste projeto foram aplicados conceitos importantes do ecossistema Spring Boot:

- Arquitetura em camadas
- API REST
- DTO
- Spring Data JPA
- Hibernate
- Bean Validation
- ResponseEntity
- HTTP Status
- Tratamento global de exceções
- Maven
- Banco de dados H2

---

# 👨‍💻 Autor

## Jonatas Lucas

Desenvolvedor Java em formação, focado em desenvolvimento Back-end com Java e Spring Boot.

**LinkedIn**

https://www.linkedin.com/in/jonataslucassouza/

---

⭐ Este projeto faz parte da minha jornada de aprendizado em Java e Spring Boot. Feedbacks e sugestões são sempre bem-vindos!
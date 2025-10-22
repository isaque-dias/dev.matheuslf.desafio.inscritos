## 🚀 Sistema de Gestão de Projetos e Demandas (API REST)

API RESTful em Java 17 + Spring Boot 3 para gerenciar Projetos e Tarefas (Demandas), com autenticação via JWT, validação, JPA, migrações Flyway e testes.

---

## 📦 Tecnologias
- Spring Boot 3.5.x (Web, Validation, Security)
- Spring Data JPA (Hibernate)
- PostgreSQL + Flyway (migrações)
- JJWT 0.13.0 (JWT)
- JUnit 5, Spring Security Test
- Lombok

---

## 🔧 Como rodar

### 1) Requisitos
- Java 17+
- Maven 3.9+
- PostgreSQL em execução

### 2) Configurar banco
O projeto já está configurado para PostgreSQL em `src/main/resources/application.properties`:

```
spring.datasource.url=jdbc:postgresql://localhost:5432/desafio_tecnico
spring.datasource.username=developer
spring.datasource.password=zeref007
spring.jpa.hibernate.ddl-auto=update
spring.flyway.enabled=true
```

Crie o banco antes de subir a aplicação:

```sql
CREATE DATABASE desafio_tecnico;
```

### 3) Subir a aplicação

```bash
mvn spring-boot:run
```

Aplicação: http://localhost:8080

---

## 🔐 Autenticação (JWT)

Alguns endpoints são públicos (POST `/api/projects`, POST `/api/tasks`, POST `/api/auth/token`). Demais endpoints exigem token Bearer.

1) Gerar token:

```bash
curl -X POST http://localhost:8080/api/auth/token
```

Resposta:

```json
{ "token": "<JWT_AQUI>" }
```

2) Usar o token nas requisições protegidas:

```bash
curl -H "Authorization: Bearer <JWT_AQUI>" http://localhost:8080/api/tasks
```

Se receber 403/401, verifique:
- O header Authorization está correto? `Bearer <token>`
- O token não expirou? (expiração: ~1h)
- Logs do app: o filtro JWT informa se o token é válido e autentica o usuário

---

## 🌐 Endpoints

Base Path: `/api`

### Projects
- POST `/projects` (público)

Exemplo:

```bash
curl -X POST http://localhost:8080/api/projects \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Projeto A",
    "description": "Desc",
    "startDate": "2025-01-01",
    "endDate": "2025-12-31"
  }'
```

- GET `/projects` (requer JWT)

```bash
curl -H "Authorization: Bearer <JWT>" http://localhost:8080/api/projects
```

### Tasks
- POST `/tasks` (público)

```bash
curl -X POST http://localhost:8080/api/tasks \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Implementar endpoint",
    "description": "Detalhes...",
    "status": "TODO",
    "priority": "MEDIUM",
    "dueDate": "2025-10-30",
    "projectId": 1
  }'
```

- GET `/tasks` (requer JWT; filtros opcionais: `status`, `priority`, `projectId`)

```bash
curl -H "Authorization: Bearer <JWT>" \
  "http://localhost:8080/api/tasks?status=DOING&priority=HIGH&projectId=1"
```

- PUT `/tasks/{id}/status` (requer JWT)

```bash
curl -X PUT http://localhost:8080/api/tasks/1/status \
  -H "Authorization: Bearer <JWT>" \
  -H "Content-Type: application/json" \
  -d '{ "status": "DONE" }'
```

- DELETE `/tasks/{id}` (requer JWT)

```bash
curl -X DELETE http://localhost:8080/api/tasks/1 \
  -H "Authorization: Bearer <JWT>"
```

---

## 🗃️ Modelagem (Entidades)

### Project
- id (Long)
- name (String, 3–100, obrigatório)
- description (String, opcional)
- startDate (Date)
- endDate (Date, opcional)

### Task
- id (Long)
- title (String, 5–150, obrigatório)
- description (String)
- status (Enum: TODO, DOING, DONE)
- priority (Enum: LOW, MEDIUM, HIGH)
- dueDate (Date)
- project (FK Project)

---

## 🗄️ Migrações (Flyway)

As migrações SQL estão em `src/main/resources/db.migration`:
- `V1__create_table_projects.sql`
- `V2__create_table_enums.sql`
- `V3__create_table_tasks.sql`

Ao subir a aplicação, o Flyway executa as migrações automaticamente.

---

## 🧪 Testes

Executar testes:

```bash
mvn test
```

Tipos:
- Unitários: Services
- Integração: Controllers (MockMvc/Security)

---

## ⚠️ Tratamento de Erros

`@ControllerAdvice` centraliza respostas de erro (ex.: `ProjectNotFoundException`, `TaskNotFoundException`, `InvalidStatusException`).

Respostas comuns:
- 400: Validação ou status inválido
- 401: Token ausente/inválido
- 403: Sem autenticação reconhecida (verifique se o JWT foi enviado e o filtro populará o SecurityContext)
- 404: Registro não encontrado

---

## 🔍 Dicas de Troubleshooting
- 401/403 em endpoints protegidos: verifique o header `Authorization: Bearer <token>`
- Token expira em ~1h: gere novamente via `/api/auth/token`
- Logs do filtro JWT ajudam a identificar problema de autenticação
- Banco: confirme que o DB `desafio_tecnico` existe e credenciais batem

---

## 📄 Licença
Projeto desenvolvido exclusivamente para o processo seletivo SIS Innov & Tech, não destinado a uso comercial.
<<<<<<< HEAD
=======

>>>>>>> 5b42b12 (chore: initial commit)

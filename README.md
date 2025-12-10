# TL-Contrato API Backend

## 📋 Sobre o Projeto

API REST desenvolvida com Spring Boot 4.0.0 para gerenciamento de contratos com autenticação JWT, controle de usuários e permissões baseadas em roles.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 4.0.0**
- **Spring Security 7.0**
- **Spring Data JPA**
- **PostgreSQL 18.1**
- **Flyway** (Migrations)
- **JWT** (JSON Web Tokens)
- **Lombok**
- **Maven**

## 📁 Estrutura do Projeto

```
tl-contrato-api/
├── src/
│   ├── main/
│   │   ├── java/br/com/techlead/tl_contrato/
│   │   │   ├── config/
│   │   │   │   ├── SecurityConfig.java
│   │   │   │   └── UserDetailsConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── AuthController.java
│   │   │   │   ├── UserController.java
│   │   │   │   └── TestController.java
│   │   │   ├── dto/
│   │   │   │   ├── request/
│   │   │   │   │   ├── LoginRequest.java
│   │   │   │   │   ├── SignupRequest.java
│   │   │   │   │   └── UserUpdateRequest.java
│   │   │   │   └── response/
│   │   │   │       ├── JwtResponse.java
│   │   │   │       ├── MessageResponse.java
│   │   │   │       └── UserResponse.java
│   │   │   ├── entity/
│   │   │   │   ├── User.java
│   │   │   │   ├── Role.java
│   │   │   │   └── enums/
│   │   │   │       └── RoleName.java
│   │   │   ├── exception/
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   └── ResourceNotFoundException.java
│   │   │   ├── repository/
│   │   │   │   ├── UserRepository.java
│   │   │   │   └── RoleRepository.java
│   │   │   ├── security/
│   │   │   │   ├── jwt/
│   │   │   │   │   ├── AuthTokenFilter.java
│   │   │   │   │   ├── JwtAuthenticationEntryPoint.java
│   │   │   │   │   └── JwtUtils.java
│   │   │   │   └── services/
│   │   │   │       ├── UserDetailsImpl.java
│   │   │   │       └── UserDetailsServiceImpl.java
│   │   │   ├── service/
│   │   │   │   ├── AuthService.java
│   │   │   │   ├── UserService.java
│   │   │   │   └── impl/
│   │   │   │       ├── AuthServiceImpl.java
│   │   │   │       └── UserServiceImpl.java
│   │   │   └── TlContratoApplication.java
│   │   └── resources/
│   │       ├── db/migration/
│   │       │   └── V1__init_schema.sql
│   │       └── application.yml
│   └── test/
└── pom.xml
```

## 🔧 Pré-requisitos

- JDK 17 ou superior
- Maven 3.8+
- PostgreSQL 14+
- Git

## ⚙️ Configuração do Ambiente

### 1. Clone o repositório

```bash
git clone https://repo.techlead.com.br/techlead-contrato/tl-contrato-api
cd tl-contrato-api
```

### 2. Configure o PostgreSQL

Crie o banco de dados:

```sql
CREATE DATABASE poc_db;
```

### 3. Configure o arquivo application.yml

Edite o arquivo `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/poc_db
    username: postgres
    password: postgres  # Altere para sua senha
    
app:
  jwt:
    secret: # Gere uma chave secreta segura
    expiration: 86400000  # 24 horas
```

### 4. Execute as migrations

As migrations do Flyway serão executadas automaticamente ao iniciar a aplicação.

## 🚀 Como Executar

### Usando Maven

```bash
# Instalar dependências
mvn clean install

# Executar a aplicação
mvn spring-boot:run
```

### Usando o JAR

```bash
# Gerar o JAR
mvn clean package

# Executar
java -jar target/tl-contrato-0.0.1-SNAPSHOT.jar
```

A API estará disponível em: `http://localhost:8080`

## 📌 Endpoints da API

### Autenticação

#### Registrar Usuário
```http
POST /api/auth/signup
Content-Type: application/json

{
  "username": "usuario",
  "email": "usuario@email.com",
  "password": "senha123",
  "firstName": "Nome",
  "lastName": "Sobrenome",
  "roles": ["user"]  // Opcional: "user", "admin", "moderator"
}
```

#### Login
```http
POST /api/auth/signin
Content-Type: application/json

{
  "username": "usuario",
  "password": "senha123"
}
```

**Resposta:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "usuario",
  "email": "usuario@email.com",
  "roles": ["ROLE_USER"]
}
```

### Gerenciamento de Usuários (Requer Autenticação)

#### Listar Usuários (Admin)
```http
GET /api/users
Authorization: Bearer {token}
```

#### Buscar Usuário por ID
```http
GET /api/users/{id}
Authorization: Bearer {token}
```

#### Atualizar Usuário
```http
PUT /api/users/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "firstName": "Novo Nome",
  "lastName": "Novo Sobrenome"
}
```

#### Deletar Usuário (Admin)
```http
DELETE /api/users/{id}
Authorization: Bearer {token}
```

#### Ativar/Desativar Usuário (Admin)
```http
PUT /api/users/{id}/activate
PUT /api/users/{id}/deactivate
Authorization: Bearer {token}
```

### Endpoints de Teste

#### Health Check (Público)
```http
GET /api/test/health
```

## 🔐 Segurança

### Autenticação JWT

A API utiliza JWT (JSON Web Tokens) para autenticação stateless. Após o login, o token deve ser incluído em todas as requisições protegidas:

```
Authorization: Bearer {token}
```

### Roles e Permissões

- **ROLE_USER**: Acesso básico ao sistema
- **ROLE_ADMIN**: Acesso total, incluindo gerenciamento de usuários
- **ROLE_MODERATOR**: Acesso intermediário (customizável)

## 🗄️ Banco de Dados

### Estrutura das Tabelas

#### users
- `id` (BIGSERIAL) - PK
- `username` (VARCHAR 50) - Único
- `email` (VARCHAR 100) - Único
- `password` (VARCHAR 255) - Criptografado com BCrypt
- `first_name` (VARCHAR 100)
- `last_name` (VARCHAR 100)
- `active` (BOOLEAN)
- `created_at` (TIMESTAMP)
- `updated_at` (TIMESTAMP)

#### roles
- `id` (BIGSERIAL) - PK
- `name` (VARCHAR 20) - Único

#### user_roles
- `user_id` (BIGINT) - FK
- `role_id` (BIGINT) - FK

### Usuário Admin Padrão

```
Username: admin
Password: admin123
Email: admin@poc.com
Role: ADMIN
```

## 🔄 CORS

O CORS está configurado para permitir requisições de:
- `http://localhost:4200` (Angular development server)

Para adicionar novos domínios, edite `SecurityConfig.java`.

## 📊 Monitoramento e Logs

### Níveis de Log

```yaml
logging:
  level:
    br.com.techlead.tl_contrato: DEBUG
    org.springframework.security: DEBUG
```

## 🧪 Testes com cURL

### Criar usuário
```bash
curl -X POST http://localhost:8080/api/auth/signup \
  -H "Content-Type: application/json" \
  -d '{
    "username": "teste",
    "email": "teste@teste.com",
    "password": "teste123",
    "firstName": "Teste",
    "lastName": "User"
  }'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/signin \
  -H "Content-Type: application/json" \
  -d '{
    "username": "teste",
    "password": "teste123"
  }'
```

### Listar usuários (com token)
```bash
curl -X GET http://localhost:8080/api/users \
  -H "Authorization: Bearer SEU_TOKEN_AQUI"
```

## 🐳 Docker (Opcional)

### Dockerfile

```dockerfile
FROM openjdk:17-jdk-slim
VOLUME /tmp
COPY target/tl-contrato-*.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

### docker-compose.yml

```yaml
version: '3.8'
services:
  postgres:
    image: postgres:18
    environment:
      POSTGRES_DB: postgres
      POSTGRES_USER: postgres
      POSTGRES_PASSWORD: postgres
    ports:
      - "5432:5432"
    volumes:
      - postgres_data:/var/lib/postgresql/data

  api:
    build: .
    ports:
      - "8080:8080"
    depends_on:
      - postgres
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5432/postgres
      SPRING_DATASOURCE_USERNAME: postgres
      SPRING_DATASOURCE_PASSWORD: postgres

volumes:
  postgres_data:
```

## 🚧 Próximas Implementações

- [ ] Refresh Token
- [ ] Reset de senha via email
- [ ] Auditoria de operações
- [ ] Rate limiting
- [ ] Documentação com Swagger/OpenAPI
- [ ] Testes unitários e de integração
- [ ] CI/CD pipeline
- [ ] Métricas com Actuator
- [ ] Cache com Redis

## 👥 Equipe

- **Alexandre Santana** - Desenvolvedor Backend - Techlead IT Solutions

## 📝 Licença

Este projeto é propriedade da Techlead IT Solutions.

## 📞 Contato

Para dúvidas ou suporte:
- Email: alexandre.santana@techlead.com
- Empresa: Techlead IT Solutions

---

**Versão:** 0.0.1-SNAPSHOT  
**Última atualização:** Dezembro 2025
# Anotando 📝

Aplicação web para criar e organizar anotações pessoais. Cada usuário tem sua conta e acessa somente as próprias notas.

## Funcionalidades

- Cadastro e login
- Criar, listar, editar e excluir anotações
- Botão para mostrar ou ocultar a senha
- Autenticação com token JWT (válido por 8 horas)
- Senhas criptografadas com BCrypt

## Tecnologias

**Front-end:** React 19, Vite, React Router, Axios, React Icons e CSS Modules

**Back-end:** Java 17, Spring Boot 4, Spring Security, Spring Data JPA e Bean Validation

**Banco de dados:** PostgreSQL

## Estrutura

```
Anotando/
├── frontend/                 # React
├── src/main/java/.../
│   ├── config/               # Arquivos estáticos e migração de senhas
│   ├── controller/           # Rotas da API e tratamento de erros
│   ├── dto/                  # Dados de entrada e saída
│   ├── entity/               # Usuario e Nota
│   ├── repository/           # Acesso ao banco
│   └── security/             # Spring Security e geração do token
├── Dockerfile
└── pom.xml
```

## Como rodar

Você precisa de Java 17, Node.js 22 e PostgreSQL.

**1. Crie o banco**

```sql
CREATE DATABASE anotando;
```

**2. Configure o back-end**

Em `src/main/resources`, copie `application-local.properties.example` para `application-local.properties` e preencha os dados do banco e o segredo do JWT (32 caracteres ou mais).

**3. Inicie o back-end** (porta 8081)

```bash
./mvnw spring-boot:run        # Linux e Mac
mvnw.cmd spring-boot:run      # Windows
```

**4. Inicie o front-end** (em outro terminal)

```bash
cd frontend
npm install
npm run dev
```

Acesse http://localhost:5173.

## API

| Método | Rota | Descrição | Precisa de token |
|---|---|---|---|
| POST | `/api/usuarios` | Cadastrar | Não |
| POST | `/api/usuarios/login` | Entrar | Não |
| GET | `/api/notas` | Listar notas | Sim |
| POST | `/api/notas` | Criar nota | Sim |
| PUT | `/api/notas/{id}` | Editar nota | Sim |
| DELETE | `/api/notas/{id}` | Excluir nota | Sim |

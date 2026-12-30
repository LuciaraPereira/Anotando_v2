# Anotando 📝

Notas pessoais: React (pasta `frontend/`) + Spring Boot + PostgreSQL, em um único projeto.

## Desenvolvimento
1. Copie `src/main/resources/application-local.properties.example` para `application-local.properties` e preencha.
2. Back: `./mvnw spring-boot:run` (porta 8081)
3. Front: `cd frontend && npm install && npm run dev` (porta 5173, `/api` é redirecionado ao back)

## Produção
Um único .jar: `cd frontend && npm ci && npm run build && cd .. && ./mvnw clean package -DskipTests`
Ou `docker build -t anotando .`

Variáveis: `SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`, `JWT_SECRET` (32+ caracteres).

## Banco que já existia
O `ddl-auto=update` não altera colunas existentes. Rode uma vez:

    ALTER TABLE nota ALTER COLUMN description TYPE varchar(5000);
    CREATE INDEX IF NOT EXISTS idx_nota_usuario ON nota (usuario_id);

As senhas antigas são criptografadas automaticamente na primeira inicialização (faça backup antes).

## API
| Método | Rota | Token |
|---|---|---|
| POST | /api/usuarios | não |
| POST | /api/usuarios/login | não |
| GET, POST | /api/notas | sim |
| PUT, DELETE | /api/notas/{id} | sim |

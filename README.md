# Daystack — API de Gerenciamento de Tarefas

API REST responsável pelo gerenciamento de tarefas da plataforma **Daystack**, desenvolvida em Java com Spring Boot. O projeto utiliza Spring Security e JSON Web Token (JWT) para proteger os recursos e garantir que cada usuário tenha acesso às próprias tarefas.

A aplicação possui persistência de dados com PostgreSQL, validação de informações e documentação de endpoints com Swagger/OpenAPI.

## 🚀 Tecnologias utilizadas

- **Java 25**
- **Spring Boot 4.1.2**
- **Spring Web MVC** — construção de APIs REST
- **Spring Data JPA** — persistência e consultas ao banco de dados
- **Spring Security** — segurança da aplicação
- **JWT (JJWT 0.12.6)** — autenticação baseada em tokens
- **Bean Validation** — validação de dados
- **PostgreSQL 17** — banco de dados relacional
- **SpringDoc OpenAPI 3.2.0** — documentação da API
- **Lombok** — redução de código repetitivo
- **Maven** — gerenciamento de dependências e build
- **Docker e Docker Compose** — conteinerização e ambiente de desenvolvimento
- **Render** — hospedagem da aplicação

## 📌 Funcionalidades

- Cadastro de tarefas.
- Consulta de tarefas do usuário autenticado.
- Atualização de tarefas.
- Exclusão de tarefas.
- Filtragem por prioridade e categoria.
- Associação das tarefas ao usuário autenticado.
- Proteção dos endpoints utilizando JWT.
- Validação dos dados recebidos pela API.
- Persistência das informações no PostgreSQL.

### Organização das tarefas

Cada tarefa possui informações como:

| Campo | Descrição |
|---|---|
| Nome | Identificação da tarefa |
| Prioridade | BAIXA, MEDIA ou ALTA |
| Categoria | Trabalho, Estudos, Pessoal, Saúde, Lazer ou Outros |
| Comentários | Informações adicionais sobre a tarefa |

## 🏗️ Arquitetura do projeto

O Daystack utiliza serviços separados para autenticação e gerenciamento de tarefas.

```text
                 DAYSTACK
                    |
          +---------+---------+
          |                   |
      Frontend             Backend
      Angular                 |
                              |
                  +-----------+-----------+
                  |                       |
             API Login               API Tarefas
                  |                       |
             PostgreSQL              PostgreSQL
```

A API de tarefas é responsável pelas operações relacionadas às tarefas. A autenticação é realizada por meio do token JWT, permitindo identificar o usuário responsável pelas operações.

## ⚙️ Executando o projeto localmente

### Pré-requisitos

- Java JDK 25 ou superior compatível.
- Docker e Docker Compose.
- Git.

### 1. Clone o repositório

```bash
git clone https://github.com/kaiqueRicci/Backend-tarefas-Daystack.git
```

Entre na pasta do projeto:

```bash
cd Backend-tarefas-Daystack
```

### 2. Inicie o banco de dados

O projeto possui um arquivo `docker-compose.yml` para inicializar o PostgreSQL e o pgAdmin.

```bash
docker compose up -d postgres pgadmin
```

Configurações locais do banco:

| Configuração | Valor |
|---|---|
| Banco de dados | daystack_tarefas |
| Usuário | daystack |
| Porta PostgreSQL | 5435 |
| Porta pgAdmin | 8083 |

A senha padrão de desenvolvimento é `daystack_dev`, podendo ser alterada pela variável `POSTGRES_PASSWORD`.

O pgAdmin utiliza, por padrão, o e-mail `admin@daystack.dev` e a senha `daystack_admin`. Esses valores também podem ser personalizados por variáveis de ambiente.

### 3. Configure as variáveis de ambiente

A aplicação utiliza variáveis de ambiente para configurar a conexão com o banco e a chave de assinatura JWT.

Exemplo para execução local:

```bash
export DATABASE_HOST=localhost
export DATABASE_PORT=5435
export DATABASE_NAME=daystack_tarefas
export DATABASE_USERNAME=daystack
export DATABASE_PASSWORD=daystack_dev

export SECRET="SUA_CHAVE_COMPARTILHADA_COM_A_API_DE_LOGIN"
export PORT=8084
```

**Importante:** a variável `SECRET` deve utilizar a mesma chave de assinatura configurada na API de login do Daystack, para que os tokens emitidos pelo serviço de autenticação possam ser validados por esta API.

Nunca compartilhe ou versione chaves secretas reais.

### 4. Execute a aplicação

No Linux ou macOS:

```bash
chmod +x mvnw
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8084
```

## 🐳 Docker

O projeto possui um `Dockerfile` com build em múltiplas etapas (*multi-stage build*), utilizando imagens Eclipse Temurin 25.

A imagem final executa a aplicação com um usuário não privilegiado, reduzindo a exposição desnecessária de permissões no container.

Para construir a imagem:

```bash
docker build -t daystack-tarefas .
```

Para executar:

```bash
docker run -d \
  --name daystack-tarefas \
  -p 8084:8084 \
  -e PORT=8084 \
  -e DATABASE_HOST=host.docker.internal \
  -e DATABASE_PORT=5435 \
  -e DATABASE_NAME=daystack_tarefas \
  -e DATABASE_USERNAME=daystack \
  -e DATABASE_PASSWORD=daystack_dev \
  -e SECRET="SUA_CHAVE_JWT" \
  daystack-tarefas
```

## 🧪 Testes

O projeto possui configuração para execução dos testes utilizando um banco PostgreSQL isolado por meio dos perfis do Docker Compose.

Para executar:

```bash
docker compose --profile test run --rm tests
```

O ambiente de testes utiliza um banco temporário, separado do banco de desenvolvimento.

## 📚 Documentação da API

A documentação interativa é disponibilizada pelo SpringDoc OpenAPI.

Com a aplicação em execução, acesse:

- **Swagger UI:** `http://localhost:8084/swagger-ui/index.html`
- **OpenAPI:** `http://localhost:8084/v3/api-docs`

## ☁️ Deploy

A aplicação possui configuração de deploy no Render por meio do arquivo `render.yaml`, utilizando uma imagem Docker publicada no Docker Hub.

A configuração utiliza variáveis de ambiente para conexão com o PostgreSQL e assinatura JWT.

## 🔗 Projetos relacionados

- [Backend Login — Daystack](https://github.com/kaiqueRicci/Backend-login-Daystack)
- [Backend Tarefas — Daystack](https://github.com/kaiqueRicci/Backend-tarefas-Daystack)
- [Frontend — Daystack](https://github.com/kaiqueRicci/Frontend-Daystack)

---

Desenvolvido por **Kaique Ricci**.

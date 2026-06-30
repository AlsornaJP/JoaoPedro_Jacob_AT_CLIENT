# JoaoPedro_Jacob_client

Cliente HTTP em Java para consumo de uma API REST de gerenciamento de **Equipes** esportivas. O projeto demonstra, de forma didática, como realizar todas as operações de um CRUD (criar, listar, buscar, atualizar e deletar) consumindo um serviço REST a partir de uma aplicação Java pura, sem frameworks.

## 📋 Sobre o projeto

A aplicação se conecta a uma API REST hospedada em `http://localhost:8080/equipes` e executa, em sequência, o ciclo completo de operações sobre o recurso `Equipe`:

1. **POST** `/equipes` — cria uma nova equipe;
2. **GET** `/equipes` — lista todas as equipes;
3. **GET** `/equipes/{id}` — busca uma equipe específica por ID;
4. **PUT** `/equipes/{id}` — atualiza os dados de uma equipe;
5. **DELETE** `/equipes/{id}` — remove uma equipe.

Cada operação imprime no console o status HTTP retornado e, em caso de falha, lança uma exceção com o código e o corpo da resposta.

## 🧩 Modelo de dados

A entidade `Equipe` (representada pelo `EquipeDTO`) possui os seguintes campos:

| Campo                  | Tipo        | Descrição                          |
|------------------------|-------------|------------------------------------|
| `id`                   | `Integer`   | Identificador da equipe            |
| `nome`                 | `String`    | Nome da equipe                     |
| `sigla`                | `String`    | Sigla / abreviação                 |
| `modalidade`           | `String`    | Modalidade esportiva               |
| `categoria`            | `String`    | Categoria (ex.: Sub-20)            |
| `capitao`              | `String`    | Nome do capitão                    |
| `tecnico`              | `String`    | Nome do técnico                    |
| `quantidadeDeAtletas`  | `int`       | Número de atletas                  |
| `fundacao`             | `LocalDate` | Data de fundação                   |
| `status`              | `String`    | Status (ex.: PARTICIPANDO, ELIMINADO) |

## 🛠️ Tecnologias utilizadas

- **Java 25** — linguagem e plataforma;
- **Maven** — gerenciamento de build e dependências;
- **`java.net.http.HttpClient`** — cliente HTTP nativo do JDK (Java 11+), usado para todas as requisições;
- **Jackson Databind 3.1.4** (`tools.jackson.core`) — serialização e desserialização de JSON;
- **`java.time.LocalDate`** — manipulação de datas.

## 🧱 Estrutura e práticas de desenvolvimento

```
src/main/java/org/example/
├── Main.java          # Ponto de entrada — orquestra o fluxo de uso do cliente
├── EquipeClient.java  # Camada de comunicação HTTP com a API REST
└── EquipeDTO.java     # Objeto de transferência de dados (DTO)
```

Boas práticas adotadas:

- **Separação de responsabilidades**: o `EquipeClient` isola toda a lógica de comunicação HTTP, enquanto o `Main` apenas consome essa API e o `EquipeDTO` representa os dados;
- **Padrão DTO (Data Transfer Object)**: `EquipeDTO` encapsula os dados trafegados entre cliente e servidor;
- **Tratamento de erros**: cada método valida o status HTTP esperado e lança exceção com mensagem descritiva em caso de falha;
- **Reuso de recursos**: instâncias únicas de `HttpClient` e `ObjectMapper` reutilizadas em toda a classe cliente;
- **Centralização de configuração**: a URL base da API fica em uma constante (`BASE_URL`).

## 🚀 Como executar

### Pré-requisitos

- **JDK 25** instalado;
- **Maven** instalado;
- A **API de Equipes** em execução em `http://localhost:8080/equipes`.

### Passos

```bash
# Compilar o projeto
mvn clean compile

# Executar a aplicação
mvn exec:java
```

> Certifique-se de que o servidor da API esteja no ar antes de executar o cliente, caso contrário as requisições falharão.

## 📦 Build

O projeto utiliza o `maven-compiler-plugin` configurado para Java 25. As dependências são resolvidas automaticamente pelo Maven a partir do `pom.xml`.

---

Projeto desenvolvido por **João Pedro Jacob** como trabalho prático de Java Web.
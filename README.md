# Treino Inteligente API

API REST desenvolvida com Spring Boot para gerar treinos personalizados com base no objetivo informado pelo usuário.

## 🚀 Tecnologias Utilizadas

* Java 23
* Spring Boot
* Maven
* Postman para testes da API

## 📂 Estrutura do Projeto

```text
src/main/java/com/example/treinointeligente
├── controller
│   └── TreinoController.java
├── service
│   └── TreinoService.java
├── model
│   ├── TreinoRequest.java
│   └── TreinoResponse.java
└── TreinointeligenteApplication.java
```

## 🔗 Endpoint Disponível

### Gerar treino

**POST** `/v1/treino/gerar`

### Exemplo de Requisição

```json
{
  "objetivo": "Gluteos"
}
```

### Exemplo de Resposta

```json
{
  "tipo": "Treino de Glúteos",
  "intensidade": "Alta",
  "exercicios": [
    "Agachamento",
    "Elevação de Quadril",
    "Avanço"
  ]
}
```

## ▶️ Como Executar o Projeto

1. Clone o repositório:

```bash
git clone <URL_DO_REPOSITORIO>
```

2. Acesse a pasta do projeto:

```bash
cd treinointeligente
```

3. Execute a aplicação:

```bash
mvn spring-boot:run
```

4. A API estará disponível em:

```text
http://localhost:8080
```

## 🧪 Como Testar

Utilize o Postman ou outra ferramenta de testes HTTP.

* Método: `POST`
* URL: `http://localhost:8080/v1/treino/gerar`
* Body (JSON):

```json
{
  "objetivo": "Gluteos"
}
```

## 📌 Objetivo do Projeto

Este projeto foi desenvolvido com foco em aprendizado de:

* APIs REST com Spring Boot
* Arquitetura em camadas (Controller, Service e Model)
* Serialização e desserialização de JSON
* Versionamento com Git e GitHub

## 📈 Próximas Evoluções

* Receber tempo disponível e nível de energia
* Criar treinos mais inteligentes
* Adicionar banco de dados
* Salvar histórico de treinos
* Criar endpoints para consulta de progresso

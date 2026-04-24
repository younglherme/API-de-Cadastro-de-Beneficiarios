# Desafio API - Cadastro de Beneficiarios

API REST para gerenciamento de beneficiarios e seus documentos, um desafio do blog do Professor Matheus Leandro.

<a href="https://www.matheusleandro.com.br/desafios/desenvolvedor-backend-java">link</a>

## Objetivo

Praticar operacoes de cadastro, consulta, atualizacao e exclusao de beneficiarios, alem da consulta de documentos vinculados a cada beneficiario.

## Funcionalidades

- Cadastrar beneficiario
- Listar todos os beneficiarios
- Atualizar dados de beneficiario
- Remover beneficiario
- Listar documentos de um beneficiario

## Arquitetura do projeto

O projeto segue arquitetura em camadas:

- Controller: recebe requisicoes HTTP e retorna respostas da API
- Service: concentra regras de negocio e orquestra persistencia
- Repository: acesso ao banco com Spring Data JPA
- DTOs: entrada e saida de dados da API
- Entities: mapeamento das tabelas do banco

## Tecnologias utilizadas

- Java 17
- Spring Boot 4.0.5
- Spring Web MVC
- Spring Data JPA
- Validation
- Lombok
- PostgreSQL
- Springdoc OpenAPI
- Maven

## Pre-requisitos

- Java 17 instalado
- Maven 3.9+ (ou uso do Maven Wrapper do projeto)
- PostgreSQL em execucao

## Configuracao do banco

- URL do banco: `jdbc:postgresql://localhost:5432/desafiobd`
- Usuario: `postgres`
- Senha: `12345`
- Hibernate DDL: `update`

Se necessario, ajuste esses valores para o seu ambiente antes de executar.

## Como executar

1. Entre na pasta do projeto.
2. Execute a aplicacao com Maven Wrapper:

```bash
./mvnw spring-boot:run
```

No Windows (PowerShell ou CMD):

```powershell
.\mvnw.cmd spring-boot:run
```

## Documentacao da API

Com a aplicacao em execucao, acesse:

- Swagger UI: `http://localhost:8080/swagger-ui.html`

## Endpoints

Base path: `/beneficiarios`

- `POST /beneficiarios` - Cadastra um beneficiario
- `GET /beneficiarios` - Lista todos os beneficiarios
- `GET /beneficiarios/{id}/documentos` - Lista documentos do beneficiario
- `PUT /beneficiarios/{id}` - Atualiza dados do beneficiario
- `DELETE /beneficiarios/{id}` - Remove beneficiario



## Estrutura de pastas

```text
src/
	main/
		java/br/com/guisilva/beneficios/
			configs/
			controllers/
			dtos/
			entitys/
			exceptions/
			repositorys/
			services/
		resources/
			application.properties
	test/
```

## Autor

Projeto desenvolvido por Guilherme Silva.

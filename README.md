# \# Gerenciamento de Produtos - Spring Boot



\## 📖 Sobre o Projeto



Este projeto foi desenvolvido com o objetivo de consolidar os conhecimentos em desenvolvimento de APIs REST utilizando Spring Boot. A aplicação implementa um CRUD completo para gerenciamento de produtos, seguindo a arquitetura em camadas e utilizando o Spring Data JPA para persistência dos dados em um banco de dados MySQL.



Durante o desenvolvimento foram aplicados conceitos fundamentais do ecossistema Spring, como Injeção de Dependência, Controllers, Services, Repositories e integração com banco de dados utilizando Hibernate.



\---



\## 🚀 Tecnologias Utilizadas



\* Java 17

\* Spring Boot

\* Spring Web

\* Spring Data JPA

\* Hibernate

\* MySQL

\* Maven

\* Postman

\* IntelliJ IDEA



\---



\## 📂 Arquitetura do Projeto



O projeto foi desenvolvido utilizando o padrão de Arquitetura em Camadas.



```text

Controller

&#x20;   ↓

Service

&#x20;   ↓

Repository

&#x20;   ↓

Banco de Dados

```



\### Controller



Recebe as requisições HTTP e retorna as respostas da API.



\### Service



Implementa as regras de negócio da aplicação.



\### Repository



Realiza a comunicação com o banco de dados utilizando Spring Data JPA.



\### Entity



Representa a tabela `produto` do banco de dados através da classe `Produto`.



\---



\## 🗂️ Estrutura do Projeto



```text

src

└── main

&#x20;   ├── java

&#x20;   │   └── com.lucas.gerenciamento\_produtos

&#x20;   │       ├── controller

&#x20;   │       │   └── ProdutoController

&#x20;   │       ├── service

&#x20;   │       │   └── ProdutoService

&#x20;   │       ├── repository

&#x20;   │       │   └── ProdutoRepository

&#x20;   │       ├── model

&#x20;   │       │   └── Produto

&#x20;   │       └── GerenciamentoProdutosApplication

&#x20;   │

&#x20;   └── resources

&#x20;       └── application.properties

```



\---



\## 🗃️ Banco de Dados



Tabela utilizada:



```sql

CREATE TABLE produto (

&#x20;   id BIGINT AUTO\_INCREMENT PRIMARY KEY,

&#x20;   nome VARCHAR(100) NOT NULL,

&#x20;   preco DECIMAL(10,2) NOT NULL

);

```



\---



\## 🔗 Endpoints da API



\### Buscar todos os produtos



```http

GET /produtos

```



\#### Exemplo de resposta



```json

\[

&#x20; {

&#x20;   "id": 1,

&#x20;   "nome": "Notebook",

&#x20;   "preco": 4500.00

&#x20; }

]

```



\---



\### Buscar produto por ID



```http

GET /produtos/{id}

```



\#### Exemplo



```http

GET /produtos/1

```



\---



\### Cadastrar produto



```http

POST /produtos

```



\#### Body



```json

{

&#x20;   "nome": "Mouse Gamer",

&#x20;   "preco": 199.90

}

```



\---



\### Atualizar produto



```http

PUT /produtos/{id}

```



\#### Body



```json

{

&#x20;   "nome": "Mouse Gamer RGB",

&#x20;   "preco": 249.90

}

```



\---



\### Remover produto



```http

DELETE /produtos/{id}

```



\#### Exemplo



```http

DELETE /produtos/1

```



\---



\## ⚙️ Configuração do Banco de Dados



Arquivo `application.properties`:



```properties

spring.datasource.url=jdbc:mysql://localhost:3306/gerenciamento\_produtos

spring.datasource.username=SEU\_USUARIO

spring.datasource.password=SUA\_SENHA



spring.jpa.hibernate.ddl-auto=update

spring.jpa.show-sql=true

```



\---



\## ▶️ Como Executar o Projeto



\### Clonar o repositório



```bash

git clone URL\_DO\_REPOSITORIO

```



\### Entrar na pasta do projeto



```bash

cd gerenciamento-produtos

```



\### Executar com Maven



```bash

mvn spring-boot:run

```



Ou executar diretamente a classe:



```java

GerenciamentoProdutosApplication

```



\---



\## 🎯 Objetivos de Aprendizagem



Neste projeto foram praticados os seguintes conceitos:



\* Desenvolvimento de APIs REST com Spring Boot

\* Arquitetura em Camadas

\* Injeção de Dependência

\* Spring Web

\* Spring Data JPA

\* Hibernate

\* Persistência de Dados

\* Integração com MySQL

\* Operações CRUD

\* Testes de endpoints utilizando Postman

\* Organização de projetos Maven



\---



\## 📚 Conceitos Aplicados



\* API REST

\* CRUD

\* HTTP (GET, POST, PUT e DELETE)

\* Controllers

\* Services

\* Repositories

\* Entidades JPA

\* Persistência de dados

\* Banco de dados relacional

\* Maven

\* Spring Boot



\---



\## 👨‍💻 Autor



\*\*Lucas Ferreira\*\*



Projeto desenvolvido para fins de estudo e prática com Java, Spring Boot, Spring Data JPA e APIs REST.




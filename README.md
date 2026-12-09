# Marketplace de Instrumentos Musicais

Aplicação web desenvolvida para a disciplina de **Tecnologias de Desenvolvimento para Internet III** (IFSULDEMINAS - Campus Machado), com foco no gerenciamento de catálogo de instrumentos musicais, vendas e usuários.

## Tecnologias Utilizadas

* **Java 25** & **Spring Boot**
* **Spring MVC** & **Thymeleaf** (camada web e templates)
* **Spring Data JPA** & **Hibernate** (persistência de dados)
* **Spring Validation** (validação de formulários)
* **Spring Security** (autenticação de usuários)
* **MySQL** (banco de dados relacional)
* **Bootstrap** (estilização das interfaces)

## Funcionalidades

* **Autenticação:** Controle de acesso via Spring Security com login e logout.
* **Instrumentos (`Instrument`):** Cadastro, listagem, edição e exclusão de instrumentos musicais (nome, marca, categoria e estado de conservação).
* **Compras (`Purchase`):** Registro e gerenciamento de compras vinculando um instrumento e um usuário comprador, com data, quantidade, valor total e forma de pagamento.
* **Usuários (`User` e `Address`):** Gerenciamento de usuários e seus respectivos endereços.

## Como Executar

1. **Banco de Dados:** Certifique-se de ter o MySQL rodando localmente na porta `3306`. O banco `loja_instrumentos` será criado automaticamente ao iniciar o projeto.
2. **Configuração (`application.properties`):** Ajuste o usuário e senha do seu MySQL local e defina as credenciais de acesso da aplicação:
   ```properties
   spring.datasource.username=root
   spring.datasource.password=sua_senha

   spring.security.user.name=admin
   spring.security.user.password=1234
   ```
3. **Execução:** Rode a classe `SpringCrudApplication` pela sua IDE (ou via `./mvnw spring-boot:run`) e acesse `http://localhost:8080`.
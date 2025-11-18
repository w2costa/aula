# Copilot Instructions for AI Agents

## Visão Geral do Projeto

Este projeto é uma aplicação Spring Boot Java que expõe um serviço SOAP usando Apache CXF. O domínio principal é um sistema de "estoque de livros", com operações para listar e gerenciar livros, autores e usuários.

## Estrutura e Componentes Principais

- **src/main/java/com/knight/estoque/aula/**
  - `AulaApplication.java`: Classe principal (entrypoint) da aplicação Spring Boot.
  - `WebServiceConfig.java`: Configura e publica o endpoint SOAP `/ws/livros` usando Apache CXF.
- **src/main/java/com/knight/estoque/servicos/**
  - `LivrosService.java`: Serviço anotado com `@WebService` e `@Service`, expõe operações SOAP (ex: `listarLivros`).
- **src/main/java/com/knight/estoque/daos/**
  - `LivroDAO.java`: DAO em memória para manipulação de livros, com métodos de paginação e criação.
- **src/main/java/com/knight/estoque/modelos/**
  - Modelos de domínio: `Livro`, `EBook`, `Autor`, `Usuario`, `FormatoArquivo`.
  - Uso de JAXB para serialização XML (anotações `@XmlAccessorType`, `@XmlEnum`, etc).

## Fluxo de Dados e Integração

- O endpoint SOAP é publicado em `/ws/livros` (ver `WebServiceConfig.java` e `application.properties`).
- O serviço `LivrosService` utiliza o DAO para acessar dados dos livros.
- O modelo de dados é serializado/deserializado em XML para comunicação SOAP.

## Convenções e Padrões Específicos

- **Injeção de Dependências**: Spring gerencia beans de serviço e configuração.
- **Publicação de Endpoints**: Sempre use `EndpointImpl` do CXF e publique sob `/ws/`.
- **Paginação**: DAO implementa métodos de paginação manual (veja `listarLivros(Integer, Integer)`).
- **Serialização XML**: Use JAXB para todos os modelos expostos via SOAP.
- **Testes**: Testes básicos com JUnit (`AulaApplicationTests.java`).

## Workflows de Desenvolvimento

- **Build**: Use o Maven Wrapper: `./mvnw clean package`
- **Rodar localmente**: `./mvnw spring-boot:run` ou execute a classe `AulaApplication`.
- **Testes**: `./mvnw test`
- **Debug**: Use breakpoints na IDE, especialmente em serviços e DAOs.

## Dependências Externas

- **Spring Boot**: Framework principal.
- **Apache CXF**: Integração SOAP.
- **JAXB**: Serialização XML.

## Exemplos de Padrões

- Para adicionar um novo serviço SOAP, crie uma classe em `servicos/`, anote com `@WebService` e registre em `WebServiceConfig`.
- Para novos modelos, adicione em `modelos/` e anote com JAXB.

## Arquivos de Referência

- `pom.xml`: Gerenciamento de dependências e plugins.
- `application.properties`: Configurações do CXF e Spring Boot.
- `WebServiceConfig.java`: Exemplo de publicação de endpoint.
- `LivroDAO.java`: Exemplo de acesso a dados e paginação.

---

> Atualize este arquivo sempre que padrões, endpoints ou workflows mudarem. Consulte os arquivos acima para exemplos reais.

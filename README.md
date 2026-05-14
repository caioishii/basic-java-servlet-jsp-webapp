# Java Servlet/JSP Web App

Aplicacao web Java desenvolvida com Servlets, JSP, JSTL, MVC e JDBC.

## Sobre o projeto
Este projeto demonstra conceitos fundamentais de desenvolvimento web server-side com Jakarta EE:
- roteamento e redirecionamento com Servlet;
- gerenciamento de sessao HTTP;
- processamento de formularios e logica no servidor;
- persistencia com JDBC;
- CRUD completo com arquitetura MVC.

## Funcionalidades
- Q1: redirecionamento dinamico por parametro (`/questao1?alvo=...`).
- Q2: criacao, leitura e encerramento de sessao com objeto `Item`.
- Q3: calculo e exibicao de tabuadas por intervalo informado.
- Q4: CRUD de colaboradores com relacionamento de funcao e departamentos.

## Tecnologias
- Java 17
- Jakarta Servlet 6.0
- JSP 3.1 + JSTL
- JDBC
- H2 Database
- Maven (empacotamento WAR)

## Estrutura do projeto
- `src/main/java` - classes Java (controllers, DAO, domain, util)
- `src/main/webapp` - paginas JSP e configuracoes web
- `src/main/resources/schema-q4.sql` - schema e dados iniciais do modulo Q4
- `pom.xml` - dependencias e build

## Como executar
1. Compile o projeto:
```bash
mvn clean package
```
2. Gere e publique o WAR (`target/java-servlet-jsp-webapp.war`) em um servidor compatível com Jakarta EE (ex.: Tomcat 10+).
3. Acesse a aplicacao pela rota inicial `/` para abrir o menu principal.

## Banco de dados
- O projeto usa H2 e possui inicializacao do schema via `DatabaseInitializer`.
- Script utilizado: `src/main/resources/schema-q4.sql`.

## Objetivo academico
Projeto pratico da disciplina de Desenvolvimento de Software para Web, focado em fundamentos de Servlets/JSP e padrao MVC com persistencia relacional.

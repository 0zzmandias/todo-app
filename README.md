# Todo App (Clojure/ClojureScript)

Atividade da Unidade 2 desenvolvida pelo aluno Helton Alves Sá, matrícula 2019014022.

## Descricao
Este projeto consiste em uma aplicação Full-Stack de lista de tarefas (Todo List) construída incrementalmente para demonstrar a arquitetura funcional moderna. O sistema permite criar, listar, completar e excluir tarefas, com os dados persistidos em um banco de dados SQLite.

## Tutorial de Referencia
Baseado no tutorial original:
https://profsergiocosta.notion.site/Tutorial-Clojure-ClojureScript-Construindo-uma-Aplica-o-Persistente-e-Reativa-2a5cce975093807aa9f0f0cb0cf69645

## Tecnologias
- Backend: Clojure, Ring, Reitit, next.jdbc, SQLite
- Frontend: ClojureScript, Reagent (React), Shadow-CLJS
- Banco de Dados: SQLite (arquivo prod.db)

## Como Rodar o Projeto

Para executar a aplicação, voce precisara de dois terminais abertos.

### Pre-requisitos
- Java (JDK 11 ou superior)
- Clojure CLI (clj)
- Node.js & NPM

### 1. Instalacao
Na raiz do projeto, instale as dependencias do frontend:
npm install

### 2. Executando o Backend (API)
No Terminal 1, inicie o servidor da API (porta 3000):
clj -M:run

(Aguarde a mensagem: "Servidor iniciado na porta 3000")

### 3. Executando o Frontend (UI)
No Terminal 2, inicie o servidor de desenvolvimento do frontend (porta 8000):
npx shadow-cljs watch app

(Aguarde a mensagem: "Build completed")

### 4. Acessando
Abra o navegador em: http://localhost:8000

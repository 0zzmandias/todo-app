(ns todo.backend.handler
  "Este namespace define nossas 'funções de resposta' (Handlers)."
  (:require [todo.backend.db :as db]     ;; Acesso ao nosso banco
            [clojure.string :as str]))   ;; Útil para validação

;; Mantemos o Hello World para teste
(defn hello-handler
  [_request]
  {:status 200
   :body "Hello, World!"})

;; --- Novo Handler: Listar Tarefas (GET) ---
(defn list-todos-handler
  "Handler para a rota GET /api/todos."
  [_request]
  ;; Chama nossa função de banco e coloca o resultado no 'body'
  {:status 200
   :body {:todos (db/get-all-todos)}})

;; --- Novo Handler: Criar Tarefa (POST) ---
(defn create-todo-handler
  "Handler para a rota POST /api/todos."
  [request]
  ;; :body será um mapa Clojure criado automaticamente pelo middleware (que faremos a seguir)
  ;; a partir do JSON enviado pelo usuário.
  (let [todo-data (:body request)
        title (:title todo-data)]

    ;; Validação simples: O título é obrigatório
    (if (and title (not (str/blank? title)))
      ;; Sucesso!
      (let [new-todo (db/create-todo todo-data)]
        {:status 201 ;; Created
         :body new-todo})
      ;; Erro
      {:status 400 ;; Bad Request
       :body {:error "O 'título' (title) é obrigatório"}})))

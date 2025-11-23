(ns todo.backend.db
  "Este namespace gerencia os dados usando SQLite."
  (:require [next.jdbc :as jdbc]))

;; 1. Configuração do Banco
(def db-spec {:dbtype "sqlite" :dbname "prod.db"})

;; 2. Inicialização
(defn initialize-database! []
  (jdbc/execute! db-spec
                 ["CREATE TABLE IF NOT EXISTS todos (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        title TEXT,
        completed BOOLEAN DEFAULT 0,
        created_at TEXT
      )"]))

;; 3. Funções de Acesso

(defn get-all-todos []
  ;; REMOVEMOS o builder-fn.
  ;; Agora ele retorna o padrão do next.jdbc: chaves qualificadas (:todos/title)
  ;; Isso casa com o que colocamos no Frontend.
  (jdbc/execute! db-spec ["SELECT * FROM todos ORDER BY id ASC"]))

(defn create-todo [todo-data]
  (let [title (:title todo-data)
        created-at (str (java.time.Instant/now))]
    (jdbc/execute-one! db-spec
                       ["INSERT INTO todos (title, completed, created_at)
        VALUES (?, ?, ?)"
                        title false created-at]
                       {:returning true})))

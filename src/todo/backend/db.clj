(ns todo.backend.db
  "Este namespace gerencia os dados usando SQLite."
  (:require [next.jdbc :as jdbc]))

(def db-spec {:dbtype "sqlite" :dbname "prod.db"})

(defn initialize-database! []
  (jdbc/execute! db-spec
                 ["CREATE TABLE IF NOT EXISTS todos (
        id INTEGER PRIMARY KEY AUTOINCREMENT,
        title TEXT,
        completed BOOLEAN DEFAULT 0,
        created_at TEXT
      )"]))

(defn get-all-todos []
  (jdbc/execute! db-spec ["SELECT * FROM todos ORDER BY id ASC"]))

(defn create-todo [todo-data]
  (let [title (:title todo-data)
        created-at (str (java.time.Instant/now))]
    (jdbc/execute-one! db-spec
                       ["INSERT INTO todos (title, completed, created_at)
        VALUES (?, ?, ?)"
                        title false created-at]
                       {:returning true})))

(defn toggle-todo! [id]
  (jdbc/execute-one! db-spec
                     ["UPDATE todos
      SET completed = (1 - completed)
      WHERE id = ?
      RETURNING *" id]))

;; --- NOVA FUNÇÃO: DELETAR ---
(defn delete-todo! [id]
  (jdbc/execute-one! db-spec
                     ["DELETE FROM todos WHERE id = ?" id]))

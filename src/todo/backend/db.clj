(ns todo.backend.db
  "Este namespace gerencia os dados dos 'todos' em memória.")

;; 1. O Banco de Dados (Atom)
;; Criamos uma "caixa" (atom) e colocamos um mapa vazio {} dentro dela.
;; É aqui que as tarefas ficarão guardadas enquanto o servidor estiver rodando.
(def todos-db (atom {}))

;; 2. O Contador de IDs
;; Criamos outra caixa para controlar qual será o próximo ID (1, 2, 3...)
(def next-id (atom 1))

;; --- Funções de Acesso ---

(defn get-all-todos
  "Retorna uma lista com todos os 'todos' no banco."
  []
  ;; @todos-db lê o conteúdo atual da caixa
  ;; vals pega apenas os valores do mapa, ignorando as chaves
  (vec (vals @todos-db)))

(defn create-todo
  "Cria um novo 'todo', salva no banco e o retorna."
  [todo-data] ;; Recebe os dados, ex: {:title "Comprar pão"}
  (let [;; Pega o próximo ID disponível
        id @next-id
        ;; Cria o objeto completo da tarefa
        new-todo (assoc todo-data
                        :id id
                        :completed false
                        :created-at (str (java.time.Instant/now)))]

    ;; 1. Salva no banco: troca o valor antigo pelo novo (+ a nova tarefa)
    (swap! todos-db assoc id new-todo)

    ;; 2. Atualiza o contador para o próximo número
    (swap! next-id inc)

    ;; 3. Retorna a tarefa criada para quem chamou
    new-todo))

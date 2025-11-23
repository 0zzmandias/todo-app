(ns todo.frontend.core
  (:require [reagent.core :as r]
            [reagent.dom.client :as rdom]
            [clojure.string :as str])) ;; Adicionamos string para validação

;; --- 1. O "Cérebro" (Estado Local) ---
;; r/atom é como o atom do backend, mas quando muda, o React redesenha a tela!
(defonce app-state (r/atom {:next-id 1
                            :input-text ""
                            :todos []}))

;; --- 2. Lógica (Adicionar Tarefa) ---
(defn adicionar-todo-local []
  (swap! app-state
         (fn [estado-atual]
           (let [novo-titulo (:input-text estado-atual)
                 novo-id     (:next-id estado-atual)]
             (if (str/blank? novo-titulo)
               estado-atual ;; Se vazio, não faz nada
               ;; Se tem texto, retorna o novo estado com a tarefa adicionada
               {:next-id (inc novo-id)
                :input-text "" ;; Limpa o campo
                :todos (conj (:todos estado-atual)
                             {:id novo-id
                              :title novo-titulo})})))))

;; --- 3. Componentes Conectados ---

(defn todo-form []
  [:div.todo-input
   [:input
    {:type "text"
     :placeholder "O que precisa ser feito?"
     ;; O valor do input vem do estado
     :value (:input-text @app-state)
     ;; Quando digitar, atualiza o estado
     :on-change #(swap! app-state assoc :input-text (-> % .-target .-value))}]
   [:button
    {:on-click adicionar-todo-local}
    "Adicionar (Local)"]])

(defn todo-list []
  [:ul.todo-list
   ;; Agora lemos a lista direto do estado global
   (for [todo (:todos @app-state)]
     ^{:key (:id todo)}
     [:li.todo-item (:title todo)])])

(defn app []
  [:div.todo-app
   [:h1 "Todo App (Somente Frontend)"]
   [:p "Isto é 100% local. Recarregue (F5) para ver os dados sumirem."]
   [todo-form]
   [todo-list]])

;; --- 4. Inicialização ---
(defn ^:export init []
  (let [root (rdom/create-root (js/document.getElementById "app"))]
    (.render root (r/as-element [app]))))

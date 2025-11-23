(ns todo.frontend.core
  (:require [reagent.core :as r]
            [reagent.dom.client :as rdom]
            [clojure.string :as str]
            [cljs.core.async :refer [go]]
            [cljs.core.async.interop :refer-macros [<p!]]))

(defonce app-state (r/atom {:input-text ""
                            :todos []
                            :loading false
                            :error nil}))

(def api-url "http://localhost:3000/api")

;; --- Função Auxiliar para Fetch ---
(defn fetch-json [url options]
  (-> (js/fetch url (clj->js options))
      (.then (fn [response]
               (if (.-ok response)
                 (.json response)
                 (throw (js/Error. (str "HTTP error: " (.-status response)))))))
      (.then #(js->clj % :keywordize-keys true))))

;; --- Funções de API (GET e POST) ---

(defn get-todos []
  (swap! app-state assoc :loading true :error nil)
  (go
    (try
      (let [response (<p! (fetch-json (str api-url "/todos") {:method "GET"}))]
        (swap! app-state assoc :todos (:todos response) :loading false))
      (catch js/Error e
        (swap! app-state assoc :error (.-message e) :loading false)))))

(defn create-todo [todo-data]
  (swap! app-state assoc :loading true :error nil)
  (go
    (try
      (<p! (fetch-json (str api-url "/todos")
                       {:method "POST"
                        :headers {"Content-Type" "application/json"}
                        :body (js/JSON.stringify (clj->js todo-data))}))
      (get-todos) ;; Recarrega a lista
      (catch js/Error e
        (swap! app-state assoc :error (.-message e) :loading false)))))

;; --- Componentes ---

(defn todo-form []
  [:div.todo-input
   [:input
    {:type "text"
     :placeholder "O que precisa ser feito?"
     :value (:input-text @app-state)
     :on-change #(swap! app-state assoc :input-text (-> % .-target .-value))}]
   [:button
    {:on-click (fn []
                 (create-todo {:title (:input-text @app-state)})
                 (swap! app-state assoc :input-text ""))}
    "Adicionar"]])

;; --- AQUI ESTÁ A MUDANÇA CRUCIAL ---
;; Agora lemos :todos/id e :todos/title porque o banco SQL retorna assim.
(defn todo-list []
  [:ul.todo-list
   (for [todo (:todos @app-state)]
     ^{:key (:todos/id todo)}      ;; Antes era (:id todo)
     [:li.todo-item
      (:todos/title todo)])])      ;; Antes era (:title todo)

(defn app []
  [:div.todo-app
   [:h1 "Todo App (SQLite)"]
   (when (:loading @app-state) [:p "Carregando..."])
   (when-let [err (:error @app-state)]
     [:p {:style {:color "red"}} "Erro: " err])
   [todo-form]
   [todo-list]])

(defn ^:export init []
  (let [root (rdom/create-root (js/document.getElementById "app"))]
    (.render root (r/as-element [app])))
  (get-todos))

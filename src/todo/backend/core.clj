(ns todo.backend.core
  (:require [ring.adapter.jetty :as jetty]
            [reitit.ring :as ring]
            ;; Importamos os middlewares de JSON e Parâmetros
            [ring.middleware.json :refer [wrap-json-response wrap-json-body]]
            [ring.middleware.keyword-params :refer [wrap-keyword-params]]
            [ring.middleware.params :refer [wrap-params]]
            [todo.backend.handler :as handler])
  (:gen-class))

;; --- 1. Definição das Rotas ---
(def app-routes
  (ring/router
   ;; Agrupamos tudo sob "/api"
   [["/api"
     ["/hello" {:get {:handler handler/hello-handler}}]
     ;; Nova rota "/todos"
     ["/todos"
      {:get {:handler handler/list-todos-handler}    ;; GET lista
       :post {:handler handler/create-todo-handler}} ;; POST cria
      ]]]))

;; --- 2. Definição da Aplicação (App + Middlewares) ---
(def app
  (ring/ring-handler
   app-routes
   (ring/create-default-handler)
   ;; Aqui adicionamos a "linha de montagem" (middlewares)
   {:middleware [;; 1. Converte respostas (mapas) em JSON string
                 wrap-json-response
                 ;; 2. Lê JSON string da requisição e converte em mapa
                 [wrap-json-body {:keywords? true}]
                 ;; 3. Lida com parâmetros de URL
                 wrap-keyword-params
                 wrap-params]}))

(defn start-server [port]
  (println (str "Servidor iniciado na porta " port))
  (jetty/run-jetty #'app {:port port :join? false}))

(defn -main [& args]
  (let [port (Integer/parseInt (or (first args) "3000"))]
    (start-server port)))

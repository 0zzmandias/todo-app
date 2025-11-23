(ns todo.backend.core
  (:require [ring.adapter.jetty :as jetty]    ;; Servidor Jetty
            [reitit.ring :as ring]            ;; Roteador Reitit
            [todo.backend.handler :as handler]) ;; Nossas funções
  (:gen-class))

;; --- 1. Definição das Rotas ---
(def app-routes
  (ring/router
   ;; Quando alguém acessar "/api/hello" (GET), chame hello-handler
   [["/api/hello" {:get {:handler handler/hello-handler}}]]))

;; --- 2. Definição da Aplicação (App) ---
(def app
  (ring/ring-handler
   app-routes ;; Nossas rotas
   (ring/create-default-handler) ;; Handler padrão para 404 (Not Found)
   ))

;; --- 3. Função para Iniciar o Servidor ---
(defn start-server [port]
  (println (str "Servidor iniciado na porta " port))
  ;; :join? false é importante para não bloquear o terminal se rodar via REPL
  (jetty/run-jetty #'app {:port port :join? false}))

;; --- 4. Ponto de Entrada Principal (-main) ---
(defn -main [& args]
  ;; Pega a porta dos argumentos ou usa 3000 como padrão
  (let [port (Integer/parseInt (or (first args) "3000"))]
    (start-server port)))

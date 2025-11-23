(ns todo.backend.core
  (:require [ring.adapter.jetty :as jetty]
            [reitit.ring :as ring]
            [ring.middleware.json :refer [wrap-json-response wrap-json-body]]
            [ring.middleware.keyword-params :refer [wrap-keyword-params]]
            [ring.middleware.params :refer [wrap-params]]
            ;; 1. Importamos o wrap-cors
            [ring.middleware.cors :refer [wrap-cors]]
            [todo.backend.handler :as handler])
  (:gen-class))

(def app-routes
  (ring/router
   [["/api"
     ["/hello" {:get {:handler handler/hello-handler}}]
     ["/todos"
      {:get {:handler handler/list-todos-handler}
       :post {:handler handler/create-todo-handler}}]]]))

(def app
  (ring/ring-handler
   app-routes
   (ring/create-default-handler)
   {:middleware [;; 2. Configuramos o CORS (deve ser o primeiro ou um dos primeiros)
                 [wrap-cors
                  :access-control-allow-origin [#"http://localhost:8000"]
                  :access-control-allow-methods [:get :put :post :delete]]

                 wrap-json-response
                 [wrap-json-body {:keywords? true}]
                 wrap-keyword-params
                 wrap-params]}))

(defn start-server [port]
  (println (str "Servidor iniciado na porta " port))
  (jetty/run-jetty #'app {:port port :join? false}))

(defn -main [& args]
  (let [port (Integer/parseInt (or (first args) "3000"))]
    (start-server port)))

(ns todo.backend.handler
  "Este namespace define nossas 'funções de resposta' (Handlers).")

(defn hello-handler
  "Nosso primeiro handler. Ele apenas diz 'Olá, Mundo!'"
  [_request] ;; O handler recebe a 'request', mas usamos '_' pois vamos ignorá-la aqui.
  {:status 200        ;; Código HTTP "OK"
   :body "Hello, World!"}) ;; O conteúdo da resposta

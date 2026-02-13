(ns clojure-demo.hello-world
  (:gen-class))

(defn hello [name ] (str "Hello, " name))

(def visitors (atom #{}))

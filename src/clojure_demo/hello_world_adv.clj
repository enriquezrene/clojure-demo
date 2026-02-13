(ns clojure-demo.hello_world_adv
  (:gen-class))

(def visitors (atom #{}))

(defn hello
  "Writes hello message to *out*. Calls you by username.
 Knows if you have been here before"
  [username]
  (swap! visitors conj username)
  (str "Hello, " username)) ()m



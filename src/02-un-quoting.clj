`(+ 10 (* 3 2))
;=> (clojure.core/+ 10 (clojure.core/* 3 2))

`(+ 10 ~(* 3 2))
;=> (clojure.core/+ 10 6)
; it evaluates the "unquoted" part ~(* 3 2)

(let [x '(2 3)] `(1 ~x))
;=> (1 (2 3))
; let [x '(2 3)] defines x as the list (2 3)
; ` unquote so evaluates causing to have a list where
; first item is 1 and then ~ goes and find the value for x which is (2 3)
; therefore it evaluates as (1 (2 3))

; Unquote-splicing
(let [x '(2 3)] `(1 ~@x))
;=> (1 2 3)
; same as before but ~@ unpacks the list instead
; on inserting it as a nested list

; Auto-gensym
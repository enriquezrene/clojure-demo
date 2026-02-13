; quote does not evaluate, it just returns the same symbol
(cons 1 [2 3])
;=> (1 2 3)
; calls the function which add 1 as first element of the vector

(quote (cons 1 [2 3]))
;=> (cons 1 [2 3])
; returns the symbol after quote only

(cons 1 (2 3))
;Execution error (ClassCastException) at user/eval2325 (form-init1075898667791110458.clj:1).
;class java.lang.Long cannot be cast to class clojure.lang.IFn (java.lang.Long is in module java.base of loader 'bootstrap'; clojure.lang.IFn is in unnamed module of loader 'app')
; error because (2 3) can be interpreted as a function instead a list definition

(cons 1 (quote (2 3)))
;=> (1 2 3)
; (quote (2 3)) returns the symbol itself-list with (2 3)
; therefore cons 1 adds the element to the list

;(cons 1 (quote (2 3))) = (cons 1 '(2 3))

[1 (+ 2 3)]
;=> [1 5]
'(1 (+ 2 3))
;=> (1 (+ 2 3))
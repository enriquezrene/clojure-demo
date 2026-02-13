; LOCALS
(let [
        r    5
        pi   3.14
        r-squared (* r r)
     ]
     (println "radius is " r)
     (println "r-squared is " r-squared)
     (* pi r))

;;radius is  5
;r-squared is  25
;=> 15.700000000000001 only the last value is returned

; LOOPS
(defn print-down-from [x]
     (when
          (pos? x)
               (println x)
               (recur (dec x))
               ; make a recursive call decrementing x
          )
     )
;; (print-down-from 4)
;4
;3
;2
;1
;=> nil


(defn sum-down-from [sum x]
     (if (pos? x)
          (recur
               (+ sum x)
               (dec x))
          sum
          )
     )
;;(sum-down-from 0 2)
;=> 3

(defn absolute-value[x]
     (if (pos? x)
          x
          (- x)))
;; (absolute-value -5)
;=> 5
;(absolute-value 8)
;=> 8

(fn [x] (recur x) ([println x]))
;Syntax error (UnsupportedOperationException) compiling recur at (/private/var/folders/h9/cszjm7cn7gx1kfn9cw61qg3w0000gn/T/form-init1075898667791110458.clj:1:9).
;Can only recur from tail position
(fn [x] ([println x]) (recur x) )
; WORKS!!! recur should be always at the tail position
; last line to evaluate which is returned
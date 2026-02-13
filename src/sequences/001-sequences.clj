
;; (1 2 3) -> this is a list in clojure
(first '(1 2 3))
; first element	-> 1
(rest '(1 2 3))
;	other elements but first -> (2 3)
(cons 0 '(1 2 3))
; creates a new collection adding an item	-> (0 1 2 3)
; cons = construct a new sequence


;; (1 2 3) -> this is a vector in clojure
(first '[1 2 3])
; first element	-> 1
(rest '[1 2 3])
;	other elements but first -> (2 3)
(cons 0 '[1 2 3])
; creates a new collection adding an item	-> (0 1 2 3)

;; MAPS
(first {:fname "Aaron" :lname "Bedra"})
;-> ([:fname "Aaron"])

(rest {:fname "Aaron" :lname "Bedra"})
;-> [:lname "Bedra"]

(cons [:mname "James"] {:fname "Aaron" :lname "Bedra"})
;-> ([:mname "James"] [:lname "Bedra"] [:fname "Aaron"])

;; SETS
(first #{:the :quick :fox :brown})
; returns fox, because sets do not preserve order

(rest #{:the :quick :fox :brown})
; => (:the :quick :brown)

(cons :jumped #{:the :quick :brown :fox})
; (:jumped :fox :the :quick :brown)

; SORTED-SET
(first (sorted-set :the :quick :brown :fox :a))
; => :a -> sorted alpha

; SORTED MAPS, they come sorted by key
(sorted-map :c 3 :b 2 :a 1)
;{:a 1, :b 2, :c 3}

; CONJ / INTO add one element / a collection into another collection
; conj adds one or more elements to a collection
; as () is a list, it adds to the beginning because is more efficient
(conj '(1 2 3) :a)
;=> (:a 1 2 3)
(into '(1 2 3) '(:a :b :c))
;=> (:c :b :a 1 2 3)

; as [] is a vector, it adds to the end because is more efficient
(conj [1 2 3] :a)
;=> [1 2 3 :a]
(into [1 2 3] [:a :b :c])
;=> [1 2 3 :a :b :c]
; therefore, conj and into are both efficient and decoupled


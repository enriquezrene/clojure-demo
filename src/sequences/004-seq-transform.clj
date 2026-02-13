; 	(map function collection)
(map #(format "<p>%s</p>" %) ["the" "quick" "brown" "fox"])
; => ("<p>the</p>" "<p>quick</p>" "<p>brown</p>" "<p>fox</p>")

; map can also take more than one collection. f must then be a function of multiple arguments. map will call f with one argument from each collection, stopping whenever the smallest collection is exhausted:
(map #(format "<%s>%s</%s>" %1 %2 %1)
      	["h1" "h2" "h3" "h1"] ["the" "quick" "brown" "fox"])
; => ("<h1>the</h1>" "<h2>quick</h2>" "<h3>brown</h3>" "<h1>fox</h1>")

; (reduce f coll)
(reduce + (range 1 11))
; 55

(reduce + [1 2 3 4 5 6 7] )
;=> 28

(reduce * [1 2 3 4])
;=> 24

(sort [42 1 7 11])
;=> (1 7 11 42), natural order

(sort-by #(.toString %) [42 1 7 11])
;=> (1 11 42 7) by calling the toString on each function

(sort > [42 1 7 11])
;=> (42 11 7 1) descending order

(sort-by :grade > [{:grade 83} {:grade 90} {:grade 77}])
;=> ({:grade 90} {:grade 83} {:grade 77}) by grade descending order

(for [word ["the" "quick" "brown" "fox"]]
        	  (format "<p>%s</p>" word))
; => ("<p>the</p>" "<p>quick</p>" "<p>brown</p>" "<p>fox</p>")

(def whole-numbers (iterate inc 1))
(take 10 (for [n whole-numbers :when (even? n)] n))
; => (2 4 6 8 10 12 14 16 18 20)


 	(for [file "ABCDEFGH"
            	      rank (range 1 9)]
           	  (format "%c%d" file rank))

;("A1" "A2" ... "H7 ""H8")



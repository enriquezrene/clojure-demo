; Functions that create sequences
; Functions that filter sequences
; Sequence predicates
; Functions that transform sequences

 	(range 10)          ;; end only
 	; -> (0 1 2 3 4 5 6 7 8 9)

 	(range 10 20)       ;; start + end
 	; -> (10 11 12 13 14 15 16 17 18 19)

 	(range 1 25 2)      ;; step by 2
 	; -> (1 3 5 7 9 11 13 15 17 19 21 23)

 	(range 0 -1 -0.25)  ;; negative step
 	; -> (0 -0.25 -0.5 -0.75)

 	(range 1/2 4 1)     ;; ratios
 	; -> (1/2 3/2 5/2 7/2)


 	(repeat 5 1)
;-> (1 1 1 1 1)

 	(repeat 10 "x")
;-> ("x" "x" "x" "x" "x" "x" "x" "x" "x" "x")

(take 10 (iterate inc 1))
; => (1 2 3 4 5 6 7 8 9 10)
; iterate inc (incrementally) starting at 1
; takes the first 10 items from the infinite list produced by iterate

(take 10 (iterate inc 5))
;=> (5 6 7 8 9 10 11 12 13 14)

(take 10 (iterate dec 5))
;=> (5 4 3 2 1 0 -1 -2 -3 -4)

(take 20 (repeat 1))
;=> (1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1 1)
; repeat 1 forever, so take the first 20

(take 10 (cycle (range 4 )))
; => (0 1 2 3 0 1 2 3 0 1)
; cycle forever with 4 items 0 1 2 3 / 0 1 2 3 / etc...

(def whole-numbers (iterate inc 1))
(interleave whole-numbers ["A" "B" "C" "D" "E"])
; whole numbers is an infinite list 1 2 3 4 etc...
; [ A B C...] finite vector
; interleave will stop once the finite vector is finished interleaving
; => (1 "A" 2 "B" 3 "C" 4 "D" 5 "E")

(interpose "," ["apples" "bananas" "grapes"])
;=> ("apples" "," "bananas" "," "grapes")
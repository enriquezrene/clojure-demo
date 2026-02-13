; Filtering Sequences
; 	(filter predicate collection)
(def whole-numbers (iterate inc 1))
(take 10 (filter even? whole-numbers))
; => (2 4 6 8 10 12 14 16 18 20)

(def vowel? #{\a\e\i\o\u})
(def consonant? (complement vowel?))
;; complement reverses the behavior of another function

(take-while consonant? "the-quick-brown-fox")
; 	-> (\t \h)

(drop-while consonant? "the-quick-brown-fox")
; take the rest once the predicate is not true
; => (\e \- \q \u \i \c \k \- \b \r \o \w \n \- \f \o \x)

(split-at 5 (range 11))
;	->[(0 1 2 3 4) (5 6 7 8 9 10)]
; first five elements, and the rest is another seq

(split-with #(<= % 10) (range 0 23 2))
;	->[(0 2 4 6 8 10) (12 14 16 18 20 22)]
; first seq with elements <= 10, % indicates the parameter

; Sequence Predicates
;(every? predicate collection)
(every? odd? [1 3 5])
;=> true, all items are odd

(some even? [1 2 3])
;=> true, at least one item is even

(some identity [nil false 1 nil 2])
;=> 1, first identity element found

(not-every? even? whole-numbers)
;	-> true

(not-any? even? whole-numbers)
; => false
(def x (for [i (range 1 3)] (do (println i) i)))
; prints nothing as we never use x, if you want to see
; the println, go and force it
doall x
;1
;2
;=> (1 2)


;re-seq-  exposes an immutable seq over the matches
 	(re-seq #"\w+" "the quick brown fox")
;-> ("the" "quick" "brown" "fox")

 	(sort (re-seq #"\w+" "the quick brown fox"))
;-> ("brown" "fox" "quick" "the")

 	(drop 2 (re-seq #"\w+" "the quick brown fox"))
;-> ("brown" "fox")

 	(map clojure.string/upper-case (re-seq #"\w+" "the quick brown fox"))
;-> ("THE" "QUICK" "BROWN" "FOX")

(import 'java.io.File)
(map #(.getName %) (seq (.listFiles (File. "."))))
; print the file name for each file in the current dir
; ("project.clj"
; "LICENSE"
; "test"
; "CHANGELOG.md"
; "target"
; ".hgignore"
; "resources"
; ".nrepl-port"
; "README.md"
; ".gitignore"
; "doc"
; ".idea"
; "src")


; Call static methods
(Math/sqrt 9)
;=> 3.0

; Create new instances
(new java.awt.Point 0 1)
(.-x (java.awt.Point. 0 1))
; either new or a . at the end creates a new instance
;=> #object [java.awt.Point 0x4ea980cf "java.awt.Point[x=0,y=1]"]

(new java.util.HashMap {"a" 1 "b" 2 "c" 3})
;=> {"a" 1, "b" 2, "c" 3}

(new java.util.HashMap {"a" 1 "b" 2 "c" "d"})

(new java.util.HashMap {"a" 1 "b" 2 "c" "d"})
;=> {"a" 1, "b" 2, "c" "d"}

; Accessing instance fields
(.-x (new java.awt.Point 0 1))
(.-x (java.awt.Point. 0 1))
;=> 0

; Accessing an instance method
; method (function)
; instance
; arguments
(.divide (java.math.BigDecimal. "42") 2M)
;=> 21M

; setting instance fields
(let [origin (java.awt.Point. 0 0)]
      (set! (.-x origin) 15)
      origin
      )
;=> #object [java.awt.Point 0x71e0f08d "java.awt.Point[x=15,y=0]"]


; ..macro
; new java.util.Date().toString().endsWith("2014")
(.endsWith (.toString (java.util.Date.)) "2026")
(.. (java.util.Date.) toString (endsWith "2026"))

; doto
; java.util.HashMap props = new java.util.HashMap ();
; props.put("a", 1)
; props.put("b", 2)
; props.put("c", 3)
(doto (java.util.HashMap.)
  (.put "a" 1)
  (.put "b" 2)
  (.put "c" 3)
  )

(defn throw-catch [f]
  [
   (try
     (f)
     (catch Exception e (str "Doh! " (.getMessage e)))
     (finally (println "returning back to life"))
     )
   ]
  )

(throw-catch #(/ 10 0))
;returning back to life
;=> ["Doh! Divide by zero"]

(throw-catch #(/ 10 5))
;returning back to life
;=> [2]
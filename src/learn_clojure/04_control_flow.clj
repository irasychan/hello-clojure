(ns learn-clojure.04-control-flow
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 4: Control Flow
;; ============================================================
;;
;; Clojure's control flow forms:
;;
;;   (if test then else)         ; if with two branches
;;   (when test & body)          ; if with no else (returns nil)
;;   (cond & clauses)            ; multi-branch conditional
;;   (case val & clauses)        ; match on exact values
;;   (and & exprs)               ; short-circuit AND
;;   (or & exprs)                ; short-circuit OR
;;
;; Remember: only `false` and `nil` are falsy!
;;
;; There is no "return" statement — the last expression in a
;; form is always the return value.
;; ============================================================

;; --- Exercise 4.1: if ---

(defn pos-neg-zero
  "Return :positive, :negative, or :zero based on n."
  [n]
  (if (neg? n) :negative (if (= 0 n) :zero :positive)))

(defn safe-divide
  "Divide a by b. If b is zero, return nil instead of crashing."
  [a b]
  (if (= 0 b) nil (/ a b)))

;; --- Exercise 4.2: when ---

(defn shout-if-positive
  "If n is positive, return (str n \"!\"). Otherwise return nil.
   Hint: `when` returns nil if the test is false."
  [n]
  (when (pos? n) (str n "!")))

;; --- Exercise 4.3: cond ---

(defn grade
  "Return a letter grade based on score:
     90-100 => :A
     80-89  => :B
     70-79  => :C
     60-69  => :D
     below  => :F"
  [score]
  (cond
    (>= score 90) :A
    (>= score 80) :B
    (>= score 70) :C
    (>= score 60) :D
    :else :F))

;; --- Exercise 4.4: case ---

(defn day-type
  "Given a keyword like :monday, :tuesday, etc., return:
     :weekend for :saturday or :sunday
     :weekday for everything else
   Hint: `case` can match multiple values: (case x (:a :b) result)"
  [day]
  (case day
    (:saturday :sunday) :weekend
    :weekday))

;; --- Exercise 4.5: and / or ---

(defn both-positive?
  "Return true if both a and b are positive."
  [a b]
  (and (> a 0) (> b 0)))

(defn default-name
  "Return name if it's not nil, otherwise return \"Anonymous\".
   Hint: use `or`."
  [name]
  (or name "Anonymous"))

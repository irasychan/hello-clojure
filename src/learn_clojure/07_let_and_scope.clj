(ns learn-clojure.07-let-and-scope
  (:require [clojure.string])
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 7: Let Bindings and Scope
;; ============================================================
;;
;; `let` creates local bindings (like local variables, but
;; immutable). Bindings are evaluated in order and can refer
;; to earlier bindings.
;;
;;   (let [x 1
;;         y (+ x 1)
;;         z (* x y)]
;;     (+ x y z))   ; => 5
;;
;; Other binding forms:
;;   (if-let [x (expr)] then else)  ; bind + conditional
;;   (when-let [x (expr)] body)     ; bind + when
;;   (letfn [(f [x] ...)] ...)      ; local functions
;;
;; Scope: bindings are only visible within the `let` body.
;; Inner bindings can shadow outer ones.
;; ============================================================

;; --- Exercise 7.1: Basic let ---

(defn circle-area
  "Calculate the area of a circle with the given radius.
   Use `let` to bind pi to 3.14159.
   Formula: pi * r * r"
  [radius]
  (let [pi 3.14159
        r radius]
    (* pi r r)))

(defn bmi
  "Calculate BMI given weight (kg) and height (m).
   Use `let` to compute height-squared first.
   Formula: weight / height²"
  [weight height]
  (let [hsq (* height height)]
    (/ weight hsq)))

;; --- Exercise 7.2: Sequential bindings ---

(defn hypotenuse
  "Calculate the hypotenuse of a right triangle.
   Use `let` to bind intermediate values:
     a-sq = a * a
     b-sq = b * b
     sum  = a-sq + b-sq
   Return (Math/sqrt sum)"
  [a b]
  (let [a-sq (* a a)
        b-sq (* b b)]
    (Math/sqrt (+ a-sq b-sq))))

;; --- Exercise 7.3: if-let and when-let ---

(defn find-and-double
  "Look up key k in map m. If found, return double the value.
   If not found, return :not-found.
   Use `if-let`.
   Example: (find-and-double {:a 5} :a) => 10
            (find-and-double {:a 5} :b) => :not-found"
  [m k]
  (if-let [a (m k)] (* 2 a) :not-found))

(defn maybe-uppercase
  "If s is not nil, return (clojure.string/upper-case s).
   Otherwise return nil.
   Use `when-let`.
   Note: you'll need to require clojure.string or use .toUpperCase"
  [s]
  (when-let [x s] (clojure.string/upper-case x)))

;; --- Exercise 7.4: Shadowing ---

(defn shadow-example
  "This tests your understanding of scope.
   What does this return?
     (let [x 1]
       (let [x 2]
         (+ x 10)))"
  []
  12)

(ns learn-clojure.03-functions
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 3: Functions
;; ============================================================
;;
;; Functions are the heart of Clojure. There are several ways
;; to define and use them:
;;
;;   (defn name [args] body)     ; named function
;;   (fn [args] body)            ; anonymous function
;;   #(body)                     ; shorthand anonymous fn
;;                               ;   %1, %2 for args (or just %)
;;
;; Functions are first-class: you can pass them as arguments,
;; return them from other functions, and store them in collections.
;;
;; Multi-arity: a function can have multiple argument lists:
;;   (defn greet
;;     ([] (greet "World"))
;;     ([name] (str "Hello, " name "!")))
;; ============================================================

;; --- Exercise 3.1: Defining functions ---
;; Write the body of each function to make the tests pass.

(defn double-it
  "Return x multiplied by 2."
  [x]
  (* x 2))

(defn square
  "Return x squared (x * x)."
  [x]
  (* x x))

(defn absolute-value
  "Return the absolute value of x.
   Hint: use `if` and `neg?`."
  [x]
  (if (neg? x) (- x) x))

;; --- Exercise 3.2: Multi-arity ---
;; Implement a function with two arities.

(defn greet-person
  "With no args, return \"Hello, stranger!\".
   With one arg (name), return \"Hello, <name>!\"."
  ([]
   "Hello, stranger!")
  ([name]
   (str "Hello, " name "!"))) ; "Hello, clojure.core$name@7ed96db6!"

;; --- Exercise 3.3: Anonymous functions ---
;; Return an anonymous function that does what's described.

(defn make-adder
  "Return a function that adds n to its argument.
   Example: ((make-adder 5) 3) => 8"
  [n]
  (fn [m] (+ n m)))

(defn make-multiplier
  "Return a function that multiplies its argument by n.
   Use the #() shorthand syntax.
   Example: ((make-multiplier 3) 4) => 12"
  [n]
  #(* %1 n))

;; --- Exercise 3.4: Higher-order functions ---
;; Functions that take or return other functions.

(defn apply-twice
  "Apply function f to x two times.
   Example: (apply-twice inc 5) => 7"
  [f x]
  (f (f x)))

(defn apply-to-five
  "Apply function f to the number 5.
   Example: (apply-to-five inc) => 6"
  [f]
  (f 5))

;; --- Exercise 3.5: Variadic functions ---
;; Functions with a variable number of arguments use & rest.

(defn sum-all
  "Sum all arguments. Use `apply` with `+`.
   Example: (sum-all 1 2 3 4) => 10"
  [& nums]
  (apply + nums))

(ns learn-clojure.08-recursion
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 8: Recursion
;; ============================================================
;;
;; Clojure doesn't have traditional loops. Instead, you use:
;;
;;   Recursion:   call the function itself
;;   loop/recur:  tail-call optimized loop
;;   recur:       jump back to the nearest loop or fn head
;;
;; IMPORTANT: Clojure does NOT optimize general recursion.
;; For large inputs, always use `recur` (which requires
;; tail position) or `loop/recur`.
;;
;;   (loop [acc 0, n 10]
;;     (if (zero? n)
;;       acc
;;       (recur (+ acc n) (dec n))))  ; => 55
;;
;; Prefer higher-order functions (map, reduce, etc.) when
;; they fit. Use recursion when you need custom traversal.
;; ============================================================

;; --- Exercise 8.1: Simple recursion ---

(defn factorial
  "Calculate n! using loop/recur.
   factorial(0) = 1
   factorial(5) = 120
   Hint: accumulate the product in a loop."
  [n]
  (loop [acc 1, i n]
    (if (zero? i) acc (recur (* acc i) (dec i)))))

(factorial 5)

(defn fibonacci
  "Return the nth Fibonacci number (0-indexed) using loop/recur.
   fib(0)=0, fib(1)=1, fib(2)=1, fib(3)=2, fib(4)=3, fib(5)=5
   Hint: track two values [a b] and loop."
  [n]
  (loop [i 0, n1 0, n2 1]
    (if (= i n)
      n1
      (recur (inc i) n2 (+ n1 n2)))))

(fibonacci 0)
(fibonacci 1)
(fibonacci 2)
(fibonacci 3)
(fibonacci 4)
(fibonacci 5)

;; --- Exercise 8.2: Recursive collection processing ---

(defn my-count
  "Count elements in a collection using loop/recur.
   Don't use the built-in `count`.
   Example: (my-count [1 2 3]) => 3"
  [coll]
  (loop [acc 0, c coll]
    (if (empty? c)
      acc
      (recur (inc acc) (drop 1 c)))))

(my-count [1 2])

(defn my-reverse
  "Reverse a collection using loop/recur.
   Don't use the built-in `reverse`.
   Example: (my-reverse [1 2 3]) => [3 2 1]
   Hint: use `conj` to build up a vector."
  [coll]
  (loop [acc [] c coll]
    (if (empty? c)
      acc
      (recur (conj acc (peek c)) (pop c)))))

(my-reverse [1 2 3])

;; --- Exercise 8.3: recur with multiple accumulators ---

(defn sum-until
  "Sum numbers from 1 up to n (inclusive) using loop/recur.
   Example: (sum-until 5) => 15 (1+2+3+4+5)"
  [n]
  (loop [i 0, acc 0]
    (if (<= i n)
      (recur (inc i) (+ acc i))
      acc)))

(sum-until 5)

(defn power
  "Calculate base^exp using loop/recur (exp >= 0).
   Example: (power 2 10) => 1024"
  [base exp]
  (if (= exp 0)
    1
    (loop [i 1, acc base]
      (if (< i exp)
        (recur (inc i) (* acc base))
        acc))))


(ns learn-clojure.05-sequences
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 5: Sequences (the seq abstraction)
;; ============================================================
;;
;; The sequence abstraction is Clojure's superpower. All
;; collections can be treated as sequences, and the same
;; functions work on all of them.
;;
;; Core sequence functions:
;;   (map f coll)         ; apply f to each element
;;   (filter pred coll)   ; keep elements where pred is true
;;   (remove pred coll)   ; remove elements where pred is true
;;   (reduce f init coll) ; fold/accumulate
;;   (take n coll)        ; first n elements
;;   (drop n coll)        ; everything after first n
;;   (partition n coll)   ; split into groups of n
;;   (mapcat f coll)      ; map then flatten one level
;;
;; Sequences are LAZY — elements are computed only as needed.
;; ============================================================

;; --- Exercise 5.1: map ---

(defn double-all
  "Double every number in the collection.
   Example: (double-all [1 2 3]) => (2 4 6)"
  [coll]
  (map #(* % 2) coll))

(defn extract-names
  "Given a collection of maps like [{:name \"Alice\"} {:name \"Bob\"}],
   extract all the names.
   Example: (extract-names [{:name \"A\"}]) => (\"A\")"
  [people]
  (map :name people))

;; --- Exercise 5.2: filter and remove ---

(defn only-evens
  "Keep only even numbers.
   Example: (only-evens [1 2 3 4 5 6]) => (2 4 6)"
  [coll]
  (filter even? coll))

(defn remove-nils
  "Remove all nil values from the collection.
   Example: (remove-nils [1 nil 2 nil 3]) => (1 2 3)"
  [coll]
  (remove nil? coll))

;; --- Exercise 5.3: reduce ---

(defn sum
  "Sum all numbers in the collection using reduce.
   Example: (sum [1 2 3 4]) => 10"
  [coll]
  (reduce + coll))

(defn find-max
  "Find the maximum value using reduce.
   Example: (find-max [3 1 4 1 5 9 2 6]) => 9
   Hint: use `max` as the reducing function."
  [coll]
  (reduce max coll))

(defn word-lengths
  "Given a list of words, return a map of {word length}.
   Example: (word-lengths [\"hi\" \"hello\"]) => {\"hi\" 2 \"hello\" 5}
   Hint: use `reduce` with `assoc`."
  [words]
  (reduce #(assoc %1 %2 (count %2)) {} words))

;; --- Exercise 5.4: take, drop, partition ---

(defn first-three
  "Return the first 3 elements.
   Example: (first-three (range 10)) => (0 1 2)"
  [coll]
  (take 3 coll))

(defn skip-two
  "Skip the first 2 elements, return the rest.
   Example: (skip-two [1 2 3 4 5]) => (3 4 5)"
  [coll]
  (drop 2 coll))

(defn pairs
  "Split the collection into pairs (groups of 2).
   Example: (pairs [1 2 3 4]) => ((1 2) (3 4))"
  [coll]
  (partition 2 coll))

;; --- Exercise 5.5: Combining operations ---

(defn sum-of-squares-of-evens
  "Given a collection of numbers:
   1. Filter to keep only even numbers
   2. Square each one
   3. Sum them all
   Example: (sum-of-squares-of-evens [1 2 3 4 5]) => 20
            (because 2² + 4² = 4 + 16 = 20)"
  [coll]
  (reduce + (map #(* % %) (filter even? coll))))

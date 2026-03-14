(ns learn-clojure.09-threading
  (:require [learn-clojure.00-placeholder :refer [__ ___]]
            [clojure.string :as str]))

;; ============================================================
;; LESSON 9: Threading Macros
;; ============================================================
;;
;; Threading macros make nested function calls readable by
;; turning them into a linear pipeline.
;;
;;   ->  (thread-first):  inserts result as FIRST arg
;;       (-> x (f a) (g b)) => (g (f x a) b)
;;
;;   ->> (thread-last):   inserts result as LAST arg
;;       (->> x (f a) (g b)) => (g b (f a x))
;;
;; When to use which:
;;   ->  great for maps:     (-> m (assoc :a 1) (dissoc :b))
;;   ->> great for seqs:     (->> coll (filter odd?) (map inc))
;;
;; Also useful:
;;   as->  bind to a name at each step (for mixed positions)
;;   some-> like -> but stops on nil
;;   some->> like ->> but stops on nil
;; ============================================================

;; --- Exercise 9.1: Thread-first (->) ---

(defn transform-map
  "Start with {:name \"alice\" :age 30}.
   Using ->, in order:
     1. assoc :active true
     2. update :name clojure.string/capitalize
     3. dissoc :age
   Return the resulting map."
  []
  (-> {:name "alice" :age 30}
      (assoc :active true)
      (update :name clojure.string/capitalize)
      (dissoc :age)))

(transform-map)

(defn process-string
  "Using ->, transform the string \"  hello world  \":
     1. clojure.string/trim
     2. clojure.string/upper-case
   Return the result."
  []
  (-> "   hello world  "
      (clojure.string/trim)
      (clojure.string/upper-case)))

(process-string)

;; --- Exercise 9.2: Thread-last (->>) ---

(defn pipeline
  "Using ->>, process the numbers [1 2 3 4 5 6 7 8 9 10]:
     1. filter even?
     2. map #(* % %)   (square them)
     3. reduce +
   Return the result."
  []
  (->> [1 2 3 4 5 6 7 8 9 10]
       (filter even?)
       (map #(* % %))
       (reduce +)))

(pipeline)

(defn word-pipeline
  "Using ->>, process the string \"the quick brown fox\":
     1. (clojure.string/split ... #\" \") to split into words
     2. map clojure.string/upper-case
     3. (clojure.string/join \"-\" ...) to rejoin
   Expected: \"THE-QUICK-BROWN-FOX\""
  []
  (->> (clojure.string/split "the quick brown fox" #" ")
       (map clojure.string/upper-case)
       (clojure.string/join "-")))

(word-pipeline)

;; --- Exercise 9.3: some-> (nil-safe threading) ---

(defn safe-lookup
  "Given a nested map and a key path, safely navigate to a value.
   If any step is nil, return nil instead of crashing.
   Use some->.
   Example: (safe-lookup {:a {:b 42}} :a :b) => 42
            (safe-lookup {:a {:b 42}} :x :b) => nil"
  [m k1 k2]
  (some-> m
          (k1)
          (k2)))

(safe-lookup {:a {:b 42}} :a :b)
(safe-lookup {:a {:b 42}} :x :b)

;; --- Exercise 9.4: Rewrite without threading ---
;; These test your understanding of what threading expands to.

(defn unthreaded-first
  "What does (-> 5 (+ 3) (* 2)) evaluate to?
   Expands to: (* (+ 5 3) 2)
   Return the answer."
  []
  16)

(defn unthreaded-last
  "What does (->> 5 (+ 3) (* 2)) evaluate to?
   Expands to: (* 2 (+ 3 5))
   Return the answer."
  []
  16)

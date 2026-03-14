(ns learn-clojure.02-collections
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 2: Collections
;; ============================================================
;;
;; Clojure has four core collection types:
;;
;;   Vectors  [1 2 3]      - indexed, like arrays
;;   Lists    '(1 2 3)     - linked lists, great for stacks
;;   Maps     {:a 1 :b 2}  - key/value pairs (hash maps)
;;   Sets     #{1 2 3}     - unique values, fast lookup
;;
;; All collections are:
;;   - Immutable (adding/removing returns a NEW collection)
;;   - Persistent (efficiently share structure)
;;   - Iterable (work with `map`, `filter`, `reduce`, etc.)
;;
;; REPL TIP: try (conj [1 2] 3) vs (conj '(1 2) 3) — where
;; does `conj` add the element?
;; ============================================================

;; --- Exercise 2.1: Vectors ---
;; Vectors are the workhorse collection. Use [] to create them.

(defn first-element
  "What does (first [10 20 30]) return?"
  []
  10)

(defn last-element
  "What does (last [10 20 30]) return?"
  []
  30)

(defn vector-count
  "What does (count [1 2 3 4 5]) return?"
  []
  5)

(defn conj-to-vector
  "What does (conj [1 2 3] 4) return?"
  []
  [1 2 3 4])

(defn nth-element
  "What does (nth [:a :b :c :d] 2) return?"
  []
  :c)

;; --- Exercise 2.2: Lists ---
;; Lists are linked lists. `conj` adds to the FRONT.

(defn conj-to-list
  "What does (conj '(2 3 4) 1) return?"
  []
  '(1 2 3 4))

(defn list-vs-vector
  "Are (= [1 2 3] '(1 2 3)) equal? Return true or false."
  []
  true)

;; --- Exercise 2.3: Maps ---
;; Maps associate keys with values. Keywords make great keys.

(defn get-from-map
  "What does (:name {:name \"Alice\" :age 30}) return?"
  []
  "Alice")

(defn assoc-map
  "What does (assoc {:a 1} :b 2) return?"
  []
  {:a 1 :b 2})

(defn dissoc-map
  "What does (dissoc {:a 1 :b 2 :c 3} :b) return?"
  []
  {:a 1 :c 3})

(defn map-keys
  "What does (set (keys {:x 1 :y 2})) return?"
  []
  #{:x :y})

;; --- Exercise 2.4: Sets ---
;; Sets hold unique values. Great for membership tests.

(defn contains-element?
  "What does (contains? #{:a :b :c} :b) return?"
  []
  true)

(defn set-union
  "What is the result of (into #{1 2} #{2 3 4})?"
  []
  #{1 2 3 4})

(defn disj-from-set
  "What does (disj #{1 2 3} 2) return?"
  []
  #{1 3})

;; --- Exercise 2.5: Nested collections ---
;; Collections nest freely. `get-in` navigates nested structures.

(defn nested-get
  "Given {:user {:name \"Bob\" :scores [90 85 92]}},
   what does (get-in data [:user :name]) return?"
  []
  "Bob")

(defn nested-vector-access
  "Given {:user {:name \"Bob\" :scores [90 85 92]}},
   what does (get-in data [:user :scores 1]) return?"
  []
  85)

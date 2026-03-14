(ns learn-clojure.10-maps-in-depth
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 10: Maps In Depth
;; ============================================================
;;
;; Maps are the backbone of Clojure programs. Data is modeled
;; as plain maps rather than custom classes/objects.
;;
;; Key operations:
;;   (assoc m :k v)          ; add/update key
;;   (dissoc m :k)           ; remove key
;;   (update m :k f)         ; apply f to value at :k
;;   (merge m1 m2)           ; combine maps (m2 wins conflicts)
;;   (select-keys m [:a])    ; subset of keys
;;   (assoc-in m [:a :b] v)  ; nested assoc
;;   (update-in m [:a :b] f) ; nested update
;;   (merge-with f m1 m2)    ; merge with conflict resolver
;;
;; Maps as functions: ({:a 1} :a) => 1
;; Keywords as functions: (:a {:a 1}) => 1
;; ============================================================

;; --- Exercise 10.1: Building maps ---

(defn person
  "Create a map with :name, :age, and :email keys."
  [name age email]
  {:name name :age age :email email})

(defn add-field
  "Add a new key-value pair to a map.
   Example: (add-field {:a 1} :b 2) => {:a 1 :b 2}"
  [m k v]
  (assoc m k v))

;; --- Exercise 10.2: Updating maps ---

(defn birthday
  "Increment the :age in a person map by 1.
   Use `update`.
   Example: (birthday {:name \"A\" :age 30}) => {:name \"A\" :age 31}"
  [person]
  (update person :age inc))

(defn rename
  "Change the :name in a person map to new-name.
   Use `assoc`.
   Example: (rename {:name \"A\" :age 30} \"B\") => {:name \"B\" :age 30}"
  [person new-name]
  (assoc person :name new-name))

;; --- Exercise 10.3: Nested maps ---

(defn set-city
  "Given {:address {:city \"X\" :state \"Y\"}}, change the city.
   Use `assoc-in`.
   Example: (set-city m \"Boston\") => {:address {:city \"Boston\" :state \"Y\"}}"
  [m new-city]
  (assoc-in m [:address :city] new-city))

(defn increment-score
  "Given {:player {:name \"A\" :score 10}}, increment score by n.
   Use `update-in`."
  [m n]
  (update-in m [:player :score] #(+ n %)))

;; --- Exercise 10.4: Merging ---

(defn merge-defaults
  "Merge default values with provided values.
   Provided values should override defaults.
   Example: (merge-defaults {:color :red :size :large}
                            {:color :blue})
            => {:color :blue :size :large}"
  [defaults provided]
  (merge defaults provided))

(defn sum-inventories
  "Given two inventory maps like {:apples 5 :bananas 3},
   merge them by summing quantities.
   Use `merge-with`.
   Example: (sum-inventories {:a 1 :b 2} {:a 3 :c 4})
            => {:a 4 :b 2 :c 4}"
  [inv1 inv2]
  (merge-with + inv1 inv2))

;; --- Exercise 10.5: Transforming maps ---

(defn select-contact-info
  "From a full person map, return only :name and :email.
   Use `select-keys`."
  [person]
  (select-keys person [:name :email]))

(defn map-values
  "Apply function f to every value in a map.
   Example: (map-values inc {:a 1 :b 2}) => {:a 2 :b 3}
   Hint: use `update-vals` (Clojure 1.11+) or `reduce-kv`."
  [f m]
  (reduce-kv (fn [m k v] (assoc m k (f v))) {} m))

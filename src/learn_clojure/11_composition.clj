(ns learn-clojure.11-composition
  (:require [learn-clojure.00-placeholder :refer [__ ___]])
  (:require [clojure.string :as str]))

;; ============================================================
;; LESSON 11: Function Composition
;; ============================================================
;;
;; Clojure provides several ways to compose functions:
;;
;;   (comp f g h)     ; creates fn that applies h, then g, then f
;;                    ; ((comp f g) x) => (f (g x))
;;
;;   (partial f arg)  ; creates fn with some args pre-filled
;;                    ; ((partial + 5) 3) => 8
;;
;;   (juxt f g)       ; creates fn that applies all fns, returns vector
;;                    ; ((juxt inc dec) 5) => [6 4]
;;
;;   (apply f args)   ; calls f with a collection as arguments
;;                    ; (apply + [1 2 3]) => 6
;;
;;   (complement f)   ; creates fn that returns opposite boolean
;;                    ; ((complement pos?) -1) => true
;;
;; These let you build complex behavior from simple pieces.
;; ============================================================

;; --- Exercise 11.1: comp ---

(defn inc-then-double
  "Create a function using `comp` that first increments,
   then doubles a number.
   Example: (inc-then-double 3) => 8  (because (3+1)*2 = 8)
   Remember: comp applies right-to-left!"
  [x]
  ((comp #(* 2 %) inc) x))

(inc-then-double 2)

(defn get-initials
  "Given a full name string like \"John Doe\", return initials \"JD\".
   Use comp to compose:
     1. split on space
     2. map first character
     3. apply str to join
   Or solve it however you like!"
  [full-name]
  ((comp #(apply str %) #(map first %) #(str/split % #" ")) full-name))

(get-initials "Ira Chan")

;; --- Exercise 11.2: partial ---

(defn add-ten
  "Use `partial` to create a function that adds 10 to its argument.
   Example: (add-ten 5) => 15"
  [x]
  ((partial + 10) x))

(add-ten 5)

(defn starts-with-A?
  "Use `partial` with `clojure.string/starts-with?` to check if a
   string starts with \"A\".
   Example: (starts-with-A? \"Alice\") => true
            (starts-with-A? \"Bob\") => false
   Hint: clojure.string/starts-with? takes (s substr)"
  [s]
  ((partial str/starts-with? s) "A"))

(starts-with-A? "Alice")

;; --- Exercise 11.3: juxt ---

(defn min-max
  "Use `juxt` to return both the min and max of a collection.
   Example: (min-max [3 1 4 1 5]) => [1 5]
   Hint: (apply (juxt ...) coll)"
  [coll]
  (apply (juxt min max) coll))

(min-max [1 2 3 4 5])

(defn stats
  "Given a collection of numbers, return a map with :count, :sum, :min, :max.
   Use `juxt` to compute count, sum (via apply +), min, max.
   Example: (stats [1 2 3 4 5]) => {:count 5 :sum 15 :min 1 :max 5}"
  [coll]
  (zipmap [:count :sum :min :max]
          ((juxt count #(apply + %) #(apply min %) #(apply max %)) coll)))

;; --- Exercise 11.4: complement ---

(defn remove-blanks
  "Remove empty strings from a collection.
   Use `complement` with `clojure.string/blank?` (or `empty?`).
   Example: (remove-blanks [\"a\" \"\" \"b\" \"\"]) => (\"a\" \"b\")"
  [coll]
  (filter (complement #(str/blank? %)) coll))

;; --- Exercise 11.5: Putting it all together ---

(defn transform-and-filter
  "Given a collection of numbers:
   1. Remove negatives (use `filter` with a composed predicate)
   2. Double each remaining number (use `map` with `partial`)
   3. Keep only those > 10 (use `filter`)
   Example: (transform-and-filter [-3 2 5 8 -1 6]) => (16 12)
            (2*8=16, 2*6=12 are > 10)"
  [coll]
  (->> coll
       (filter (complement neg?))
       (map (partial * 2))
       (filter #(> % 10))))

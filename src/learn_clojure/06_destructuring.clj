(ns learn-clojure.06-destructuring
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 6: Destructuring
;; ============================================================
;;
;; Destructuring lets you bind names to parts of a data structure
;; right in the function signature or `let` binding.
;;
;; Positional (vectors/lists):
;;   (let [[a b c] [1 2 3]] ...)    ; a=1, b=2, c=3
;;   (let [[x & rest] [1 2 3]] ...) ; x=1, rest=(2 3)
;;   (let [[_ _ third] v] ...)      ; skip with _
;;
;; Associative (maps):
;;   (let [{:keys [name age]} m] ...)     ; extract :name, :age
;;   (let [{n :name} m] ...)              ; bind :name to n
;;   (let [{:keys [x] :or {x 0}} m] ...) ; default values
;;
;; You can destructure in: let, fn args, defn args, for, doseq
;; ============================================================

;; --- Exercise 6.1: Vector destructuring ---

(defn first-and-second
  "Given a vector, return a vector of [first second].
   Use destructuring in the argument list.
   Example: (first-and-second [10 20 30]) => [10 20]"
  [[a b & _]]
  [a b])

(defn head-and-tail
  "Return a map with :head (first element) and :tail (rest).
   Use & in destructuring.
   Example: (head-and-tail [1 2 3]) => {:head 1 :tail '(2 3)}"
  [[head & tail]]
  {:head head :tail tail})

;; --- Exercise 6.2: Map destructuring ---

(defn full-name
  "Given a map with :first and :last, return \"first last\".
   Use {:keys [...]} destructuring.
   Example: (full-name {:first \"John\" :last \"Doe\"}) => \"John Doe\""
  [{:keys [first last]}]
  (str first " " last))

(defn greet-with-default
  "Given a map that may or may not have :name, greet the person.
   If :name is missing, use \"friend\" as default.
   Use :or for default values.
   Example: (greet-with-default {:name \"Ada\"}) => \"Hi, Ada!\"
            (greet-with-default {}) => \"Hi, friend!\""
  [{:keys [name] :or {name "friend"}}]
  (str "Hi, " name "!"))

;; --- Exercise 6.3: Nested destructuring ---

(defn city-of
  "Given {:address {:city \"NYC\" :state \"NY\"}}, return the city.
   Use nested map destructuring.
   Example: (city-of {:address {:city \"NYC\" :state \"NY\"}}) => \"NYC\""
  [{{:keys [city]} :address}]
  city)

;; --- Exercise 6.4: Destructuring in let ---

(defn swap-pair
  "Given a two-element vector, return it reversed.
   Use destructuring in a `let` binding.
   Example: (swap-pair [1 2]) => [2 1]"
  [pair]
  (let [[first second] pair] [second first]))

(defn sum-coordinates
  "Given a map with :x and :y, return their sum.
   Use destructuring in a `let` binding.
   Example: (sum-coordinates {:x 3 :y 4}) => 7"
  [point]
  (let [{:keys [x y]} point] (+ x y)))

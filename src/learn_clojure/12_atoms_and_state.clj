(ns learn-clojure.12-atoms-and-state
  (:require [learn-clojure.00-placeholder :refer [__ ___]]))

;; ============================================================
;; LESSON 12: Atoms and State Management
;; ============================================================
;;
;; Clojure is built around immutable values, but real programs
;; need state. Atoms provide safe, synchronous state management.
;;
;;   (atom initial-value)   ; create an atom
;;   (deref a) or @a        ; read current value
;;   (reset! a new-val)     ; set to new value
;;   (swap! a f args...)    ; apply f to current value atomically
;;
;; Atoms guarantee:
;;   - Reads are always consistent (never see partial updates)
;;   - Updates via swap! are atomic (f may be retried if concurrent)
;;   - You always work with immutable VALUES inside atoms
;;
;; Other state types (for reference):
;;   - Refs: coordinated changes across multiple values (STM)
;;   - Agents: asynchronous, independent changes
;;   - Vars: thread-local dynamic bindings
;;
;; The Clojure philosophy: keep state minimal and at the edges.
;; Most of your code should be pure functions.
;; ============================================================

;; --- Exercise 12.1: Creating and reading atoms ---

(defn make-counter
  "Create an atom initialized to 0."
  []
  (atom 0))

(defn read-atom
  "Return the current value of an atom.
   Example: (read-atom (atom 42)) => 42"
  [a]
  @a)

;; --- Exercise 12.2: reset! and swap! ---

(defn set-value!
  "Set the atom's value to v using reset!.
   Return the new value."
  [a v]
  (reset! a v))

(defn increment!
  "Increment the atom's numeric value by 1 using swap!.
   Return the new value."
  [a]
  (swap! a inc))

(increment! (atom 1))

(defn add-to-atom!
  "Add n to the atom's numeric value using swap!.
   Return the new value."
  [a n]
  (swap! a + n))

;; --- Exercise 12.3: Atoms with collections ---

(defn add-item!
  "The atom holds a vector. Append item to it using swap! and conj.
   Return the new value."
  [a item]
  (swap! a conj item))

(defn remove-first!
  "The atom holds a vector. Remove the first element using swap!
   and (comp vec rest).
   Return the new value."
  [a]
  (swap! a (comp vec rest)))

;; --- Exercise 12.4: Atoms with maps ---

(defn update-name!
  "The atom holds a person map. Update :name to new-name.
   Return the new value."
  [a new-name]
  (swap! a assoc :name new-name))

(defn add-field!
  "The atom holds a map. Add a key-value pair.
   Return the new value."
  [a k v]
  (swap! a assoc k v))

;; --- Exercise 12.5: Building a simple counter service ---

(defn make-counter-service
  "Create and return a map of functions that share a counter atom:
   {:increment (fn [] ...)   ; increments counter, returns new val
    :decrement (fn [] ...)   ; decrements counter, returns new val
    :read      (fn [] ...)   ; returns current value
    :reset     (fn [] ...)}  ; resets to 0, returns 0
   All functions should close over the same atom."
  []
  (let [counter (atom 0)]
    {:increment (fn [] (swap! counter inc))
     :decrement (fn [] (swap! counter dec))
     :read      (fn [] @counter)
     :reset     (fn [] (reset! counter 0))}))

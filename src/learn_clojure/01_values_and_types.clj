(ns learn-clojure.01-values-and-types
  ;; (:require [learn-clojure.00-placeholder :refer [__ ___]])
  )

;; ============================================================
;; LESSON 1: Values and Types
;; ============================================================
;;
;; Clojure has a rich set of built-in data types. Unlike many
;; languages, Clojure values are IMMUTABLE by default — once
;; created, they cannot be changed.
;;
;; Key types:
;;   - Numbers:   42, 3.14, 22/7 (ratios!)
;;   - Strings:   "hello"
;;   - Booleans:  true, false
;;   - nil:       the absence of a value
;;   - Keywords:  :name, :age (like lightweight enums/labels)
;;   - Symbols:   'foo (names that refer to things)
;;
;; TIP: Try each expression in the REPL first!
;;   Start a REPL with: clojure -M:test
;;   Or:                 clj
;; ============================================================

;; --- Exercise 1.1: Numbers ---
;; Clojure supports integers, floats, and even ratios.
;; Replace __ with the correct value.

(defn integer-answer
  "What is 6 * 7?"
  []
  42)

(defn ratio-answer
  "What type does Clojure give to 1/3? Return the value 1/3."
  []
  1/3)

(defn arithmetic-answer
  "What is (+ 10 (* 3 4))?"
  []
  22)

;; --- Exercise 1.2: Strings ---
;; Strings in Clojure are Java strings, enclosed in double quotes.
;; `str` concatenates values into a string.

(defn greeting-string
  "Use the `str` function to combine \"Hello, \" and \"World!\""
  []
  (str "Hello, " "World!"))

(defn string-length-answer
  "What does (count \"Clojure\") return?"
  []
  7)

;; --- Exercise 1.3: Booleans and nil ---
;; In Clojure, only `false` and `nil` are falsy.
;; EVERYTHING else is truthy — including 0, "", and [].

(defn truthy-zero?
  "Is 0 truthy in Clojure? Return true or false."
  []
  true)

(defn truthy-empty-string?
  "Is \"\" truthy in Clojure? Return true or false."
  []
  true)

(defn nil-is-falsy?
  "What does (boolean nil) return?"
  []
  false)

;; --- Exercise 1.4: Keywords ---
;; Keywords are lightweight identifiers, often used as map keys.
;; They evaluate to themselves and are very fast to compare.

(defn keyword-identity
  "What does the keyword :hello evaluate to?"
  []
  :hello)

(defn keyword-from-string
  "Use the `keyword` function to create :world from the string \"world\"."
  []
  :world)

;; --- Exercise 1.5: Type checking ---
;; Use `type`, `string?`, `number?`, `keyword?`, `nil?` to check types.

(defn type-of-42
  "What does (number? 42) return?"
  []
  true)

(defn type-of-keyword
  "What does (keyword? :test) return?"
  []
  true)

(defn nil-check
  "What does (nil? nil) return?"
  []
  true)

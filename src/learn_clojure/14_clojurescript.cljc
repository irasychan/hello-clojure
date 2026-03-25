(ns learn-clojure.14-clojurescript
  #?(:clj (:import
           [java.lang Integer]
           [java.util Date HashMap])))

;; ============================================================
;; LESSON 14: ClojureScript Basics
;; ============================================================
;;
;; ClojureScript is Clojure compiled to JavaScript instead of
;; JVM bytecode. Same language, same data structures — different
;; host. Logseq is written almost entirely in ClojureScript.
;;
;; This lesson covers what's DIFFERENT:
;;   1. Host interop syntax (Java ↔ JS parallels)
;;   2. Reader conditionals (.cljc files)
;;   3. Platform-aware code
;;   4. Data conversion patterns
;;
;; Since we haven't set up shadow-cljs yet, this is a .cljc file
;; that runs on the JVM. The :clj branches execute; you'll write
;; :cljs branches that would run in a browser.
;;
;; Reference: doc/clojurescript-guide.md
;; ============================================================

;; --- Exercise 14.1: Host Interop Syntax ---
;;
;; Java and JavaScript interop use the SAME Clojure syntax:
;;
;;   Method call:     (.method obj args)
;;   Property access: (.-field obj)
;;   Constructor:     (ClassName. args)
;;   Static method:   (Class/method args)    ; JVM only
;;                    (js/Global.method args) ; JS only

(defn shout
  "Convert a string to uppercase using host interop.
   JVM:  (.toUpperCase s)
   CLJS: (.toUpperCase s)  — same! JS strings have the same method.
   Example: (shout \"hello\") => \"HELLO\""
  [s]
  (.toUpperCase s))

(shout "hello")

(defn parse-int
  "Parse a string to an integer using host interop.
   JVM:  (Integer/parseInt s)
   CLJS: (js/parseInt s)
   For now, implement the JVM version.
   Example: (parse-int \"42\") => 42"
  [s]
  #?(:clj  (Integer/parseInt s)
     :cljs (js/parseInt s)))

(parse-int "42")

(defn string-length
  "Get the length of a string using property/method access.
   JVM:  (.length s)      — it's a method on java.lang.String
   CLJS: (.-length s)     — it's a property on JS String
   For now, implement the JVM version.
   Example: (string-length \"hello\") => 5"
  [s]
  #?(:clj  (.length s)
     :cljs (.-length s)))

(string-length "hello")

(defn make-date
  "Create a date object using a constructor.
   JVM:  (java.util.Date.)
   CLJS: (js/Date.)
   Return true if the result is a date instance.
   Example: (make-date) => true"
  []
  #?(:clj  (instance? Date (Date.))
     :cljs (instance? js/Date (js/Date.))))

(make-date)

;; --- Exercise 14.2: Reader Conditionals ---
;;
;; .cljc files can contain code for BOTH platforms using reader
;; conditionals:
;;
;;   #?(:clj  jvm-expr
;;      :cljs js-expr)
;;
;; Only the matching platform's branch is read by the compiler.
;; On the JVM, :clj runs. In the browser, :cljs runs.

(defn platform
  "Return the keyword :jvm when running on JVM, :js when in browser.
   Use a reader conditional.
   Example (on JVM):  (platform) => :jvm
   Example (in CLJS): (platform) => :js"
  []
  #?(:clj  :jvm
     :cljs :js))

(platform)

(defn current-time-ms
  "Return current time in milliseconds since epoch.
   JVM:  (System/currentTimeMillis)
   CLJS: (js/Date.now)
   Use a reader conditional.
   Example: (current-time-ms) => 1710460800000 (some large number)"
  []
  #?(:clj  (System/currentTimeMillis)
     :cljs (js/Date.now)))

(current-time-ms)

(defn sqrt
  "Return the square root of n.
   JVM:  (Math/sqrt n)
   CLJS: (js/Math.sqrt n)
   Use a reader conditional.
   Example: (sqrt 16) => 4.0"
  [n]
  #?(:clj  (Math/sqrt n)
     :cljs (js/Math.sqrt n)))

;; --- Exercise 14.3: Platform Differences ---
;;
;; Some Clojure features DON'T exist in ClojureScript:
;;   - Ratios: (/ 1 3) => 1/3 on JVM, 0.333... in CLJS
;;   - Refs/agents/STM (no threads in JS)
;;   - Java classes/imports
;;
;; Some things work differently:
;;   - (type 42) => java.lang.Long (JVM) vs #object[Number] (CLJS)
;;   - Keywords, vectors, maps — identical on both!

(defn safe-divide
  "Divide a by b and return a float (not a ratio).
   On JVM, (/ 1 3) gives a ratio 1/3 — but CLJS has no ratios.
   Use `double` to ensure a floating-point result on both platforms.
   Example: (safe-divide 1 3) => 0.3333333333333333
   Example: (safe-divide 10 4) => 2.5"
  [a b]
  (double (/ a b)))

(safe-divide 5 2)

(defn nan?
  "Return true if n is NaN (Not a Number).
   In CLJS, (/ 0 0) => NaN (JavaScript behavior).
   On JVM, (/ 0 0) throws an exception.
   But Double/NaN exists on JVM too: (Double/isNaN n)
   CLJS: (js/isNaN n)
   Example: (nan? ##NaN) => true
   Example: (nan? 42) => false"
  [n]
  #?(:clj  (Double/isNaN n)
     :cljs (js/isNaN n)))

(nan? ##NaN)

(defn infinity?
  "Return true if n is positive or negative infinity.
   CLJS: (/ 1 0) => Infinity (JS behavior)
   JVM:  (/ 1.0 0) => Infinity (when using doubles)
   JVM:  (Double/isInfinite n)
   CLJS: (or (= n js/Infinity) (= n (- js/Infinity)))
   Example: (infinity? (/ 1.0 0)) => true
   Example: (infinity? 42) => false"
  [n]
  #?(:clj  (Double/isInfinite n)
     :cljs (or (= n js/Infinity) (= n (- js/Infinity)))))

(infinity? (/ 1.0 0))

;; --- Exercise 14.4: Data Conversion Patterns ---
;;
;; In CLJS, you constantly convert between Clojure data and JS:
;;   (clj->js {:a 1})      => #js {:a 1}
;;   (js->clj #js {:a 1})  => {"a" 1}
;;
;; On JVM, we can practice the same PATTERNS with analogous
;; conversions: Clojure data ↔ Java collections.

(defn clj-map->java
  "Convert a Clojure map to a java.util.HashMap.
   This parallels (clj->js m) in ClojureScript.
   Example: (clj-map->java {:a 1 :b 2}) => {\":a\" 1, \":b\" 2}
   Hint: (HashMap. m)"
  [m]
  #?(:clj  (HashMap. m)
     :cljs (clj->js m)))

(clj-map->java {:a 1 :b 2})

(defn java-map->clj
  "Convert a java.util.HashMap to a Clojure map.
   This parallels (js->clj obj) in ClojureScript.
   Example: (java-map->clj (doto (HashMap.) (.put \"a\" 1)))
            => {\"a\" 1}
   Hint: (into {} m)"
  [m]
  #?(:clj  (into {} m)
     :cljs (js->clj m)))

#?(:clj (java-map->clj (doto (HashMap.) (.put "a" 1))))

(defn clj-vec->java
  "Convert a Clojure vector to a java.util.ArrayList.
   This parallels (clj->js v) for arrays in ClojureScript.
   Example: (clj-vec->java [1 2 3]) => [1, 2, 3] (ArrayList)
   Hint: (ArrayList. v)"
  [v]
  #?(:clj  (java.util.ArrayList. v)
     :cljs (clj->js v)))

(clj-vec->java [1 2 3])

;; --- Exercise 14.5: Portable Functions ---
;;
;; Good .cljc code isolates platform differences into small
;; functions, then builds portable logic on top.

(defn format-greeting
  "Return a greeting string. This is fully portable — no interop
   needed. String functions work identically on both platforms.
   Example: (format-greeting \"alice\")
            => \"Hello, Alice!\"
   Hint: use clojure.string or str"
  [name]
  (let [capitalized (str #?(:clj  (Character/toUpperCase (first name))
                            :cljs (.toUpperCase (first name)))
                         (subs name 1))]
    (str "Hello, " capitalized "!")))

(format-greeting "alice")

(defn deep-merge
  "Recursively merge two maps. Nested maps are merged, not replaced.
   This is 100% portable — works the same on JVM and in browser.
   Logseq uses patterns like this for merging config/state.
   Example: (deep-merge {:a {:b 1 :c 2}} {:a {:c 3 :d 4}})
            => {:a {:b 1 :c 3 :d 4}}
   Example: (deep-merge {:x 1} {:x 2 :y 3})
            => {:x 3 :y 3}"
  [m1 m2]
  (merge-with (fn [v1 v2]
                (if (and (map? v1) (map? v2))
                  (deep-merge v1 v2)
                  v2))
              m1 m2))

(deep-merge {:a {:b 1 :c 2}} {:a {:c 3 :d 4}})

(defn toggle-set
  "If item is in the set, remove it. If not, add it.
   Portable pattern used in UI state management (e.g., selected items).
   Example: (toggle-set #{:a :b} :a) => #{:b}
   Example: (toggle-set #{:a :b} :c) => #{:a :b :c}"
  [s item]
  (if (contains? s item)
    (disj s item)
    (conj s item)))

(comment
  (toggle-set #{:a :b} :a)
  (toggle-set #{:a :b} :c))



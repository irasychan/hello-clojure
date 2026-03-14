# ClojureScript Guide for Clojure Developers

Everything you already know from Clojure carries over. This guide covers
only the differences.

## What is ClojureScript?

ClojureScript is Clojure that compiles to JavaScript instead of JVM bytecode.
Same language, same data structures, same philosophy — different host.

Logseq is written almost entirely in ClojureScript.

## Key Differences from Clojure

### 1. No JVM, Just JavaScript

```clojure
;; Clojure (JVM)
(Math/sqrt 16)          ; Java interop
(.toUpperCase "hello")  ; Java method call

;; ClojureScript (JS)
(js/Math.sqrt 16)       ; JS interop via js/ namespace
(.toUpperCase "hello")  ; same syntax, but calls JS String method
```

### 2. Numbers

ClojureScript only has JavaScript numbers (64-bit floats). No ratios,
no BigDecimal, no longs vs ints.

```clojure
;; Clojure
(/ 1 3)    ;=> 1/3 (ratio)
(type 42)  ;=> java.lang.Long

;; ClojureScript
(/ 1 3)    ;=> 0.3333333333333333
(type 42)  ;=> #object[Number]
```

### 3. JavaScript Interop

This is the biggest new concept. There are a few forms:

```clojure
;; Access a JS global
js/document
js/console
js/window

;; Call a JS function
(js/console.log "hello")
(js/parseInt "42")

;; Property access (use .-)
(.-length "hello")         ;=> 5
(.-title js/document)      ;=> "page title"

;; Method calls (use .)
(.getElementById js/document "app")
(.stringify js/JSON #js {:a 1})

;; Create JS objects
(js/Object.)               ;=> #js {}
(js/Date.)                 ;=> current date

;; JS object/array literals
#js {:name "Alice"}        ;=> JS object (NOT a Clojure map)
#js [1 2 3]                ;=> JS array (NOT a Clojure vector)
```

### 4. Converting Between Clojure and JS

```clojure
;; Clojure data -> JS
(clj->js {:name "Alice" :scores [1 2 3]})
;=> #js {:name "Alice", :scores #js [1 2 3]}  (deep conversion)

;; JS -> Clojure data
(js->clj #js {:name "Alice"} :keywordize-keys true)
;=> {:name "Alice"}

;; For simple property access without conversion, use cljs-bean (used in Logseq)
(require '[cljs-bean.core :refer [bean]])
(bean #js {:name "Alice"})
;=> {:name "Alice"}  (lazy, no deep copy)
```

### 5. Atoms Work the Same

```clojure
(def state (atom {:count 0}))
(swap! state update :count inc)
@state  ;=> {:count 1}
```

No difference. Atoms are used heavily in Logseq for UI state.

### 6. No Threads, No STM

JavaScript is single-threaded. So:
- No `ref`, `dosync`, `agent`, `pmap`
- No `locking` or `future`
- Async is done with promises (Promesa) or core.async channels

### 7. File Extensions

```
.clj   — Clojure only (JVM)
.cljs  — ClojureScript only (JS)
.cljc  — Both (reader conditionals)
```

Reader conditionals let you share code:

```clojure
;; In a .cljc file
(defn now []
  #?(:clj  (System/currentTimeMillis)
     :cljs (js/Date.now)))
```

### 8. Namespaces and Requires

Almost identical, but `:import` is rarely used (no Java classes).

```clojure
(ns my-app.core
  (:require [clojure.string :as str]
            [rum.core :as rum]
            [datascript.core :as d]))
```

To use a JS library installed via npm:

```clojure
(ns my-app.core
  (:require ["lodash" :as lodash]))

(lodash/isEmpty #js {})  ;=> true
```

### 9. Printing / Debugging

```clojure
;; Print to browser console
(js/console.log "debug" (clj->js some-data))

;; println goes to console too
(println "hello")

;; Tap for debugging (like Clojure)
(add-tap println)
(tap> {:some "data"})
```

## How Logseq Uses ClojureScript

| Concept | Logseq usage |
|---------|-------------|
| `js/` interop | DOM access, browser APIs, Electron APIs |
| `clj->js` / `js->clj` | Passing data to/from JS libraries |
| `#js` literals | Quick JS objects for React props |
| `.cljc` files | Shared code between JVM tooling and browser app |
| npm requires | CodeMirror, pixi.js, fuse.js, etc. |

## Build Tool: Shadow-cljs

Shadow-cljs compiles ClojureScript and handles:
- npm dependency integration
- Hot reload (code changes appear instantly in browser)
- Multiple build targets (app, electron, workers)
- nREPL server (connect Neovim/Conjure to the running app)

Logseq's builds are defined in `shadow-cljs.edn`.

```bash
# Typical dev workflow
npx shadow-cljs watch app    # start dev build with hot reload
# Connect Conjure to the nREPL port shadow-cljs prints
# Eval code directly in the running browser app
```

## What You DON'T Need to Relearn

Everything else is the same:
- All data structures (vectors, maps, sets, lists)
- All sequence functions (map, filter, reduce, etc.)
- Destructuring, threading, let, loop/recur
- Protocols, multimethods
- Atoms, swap!, reset!
- Namespaces, require, def, defn
- Hiccup syntax (this is what Rum uses for rendering)

The mental model is: **you already know ClojureScript**. You just need
to learn the JS interop bits and the specific libraries Logseq uses.

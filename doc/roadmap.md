# Clojure Learning Roadmap

An interactive, test-driven approach to learning Clojure — from zero to
contributing to Logseq.

## How It Works

1. **Read** the exercise file in `src/learn_clojure/` — each has explanations and exercises
2. **Replace** every `__` with the correct Clojure code
3. **Run** the tests to check your answers
4. **Experiment** in the REPL (`clj`) to explore

### Running Tests

```bash
# Run ALL exercises
clojure -M:test -m cognitect.test-runner -d test/learn_clojure

# Run a single lesson (e.g., lesson 01)
clojure -M:test -m cognitect.test-runner -n learn-clojure.01-values-and-types-test

# Start a REPL to experiment
clj
```

---

## Level 1: Foundations (COMPLETED)

### 01 — Values and Types
### 02 — Collections
### 03 — Functions
### 04 — Control Flow

---

## Level 2: Core Techniques (COMPLETED)

### 05 — Sequences
### 06 — Destructuring
### 07 — Let Bindings and Scope
### 08 — Recursion

---

## Level 3: Idiomatic Clojure (COMPLETED)

### 09 — Threading Macros
### 10 — Maps In Depth
### 11 — Function Composition
### 12 — Atoms and State

---

## Level 4: ClojureScript & JS Interop

Bridge from Clojure to ClojureScript — the language Logseq is written in.

### 13 — ClojureScript Basics
`src/learn_clojure/13_clojurescript.cljs`

Differences from Clojure: no ratios, single-threaded, JavaScript types.
`js/console.log`, `js/Math`, `js/Date`. The `clj->js` and `js->clj`
conversions. Property access with `.-property` and method calls with
`.method`. Exercises: JS interop, type conversions, DOM basics.

### 14 — Hiccup
`src/learn_clojure/14_hiccup.clj`

HTML as Clojure data: `[:div {:class "x"} "hello"]`. Nesting, dynamic
content with `map`, conditional rendering. This is how all Logseq UI
is built. Exercises: build page structures, lists, components.

### 15 — Shadow-cljs & Dev Workflow
`doc/15_shadow_cljs.md`

Setting up a ClojureScript project with shadow-cljs. Build targets,
hot reload, connecting your Neovim REPL via nREPL. Reading guide
with a hands-on mini-project.

---

## Level 5: Logseq's UI Layer

Learn Rum — the React wrapper Logseq uses for all its components.

### 16 — Rum Components
`src/learn_clojure/16_rum.cljs`

`rum/defc` for defining components. Props, children, hiccup rendering.
Stateless vs stateful components. `rum/local` for local state.
`rum/reactive` and `rum/react` for reactive atoms. Exercises: build
interactive components.

### 17 — Protocols & Multimethods
`src/learn_clojure/17_protocols.clj`

Polymorphism in Clojure. `defprotocol`, `defrecord`, `extend-type`.
`defmulti`/`defmethod` for dispatch on arbitrary values. Used
throughout Logseq's codebase. Exercises: define and extend protocols.

---

## Level 6: Logseq's Data Layer

Datascript + Datalog — the core of Logseq's graph database.

### 18 — Datascript & Datalog
`src/learn_clojure/18_datascript.clj`

In-memory graph database. Schema definition, `d/transact!`, `d/q` for
Datalog queries. `:where` clauses, `:find` specs, pull patterns. This
is how Logseq stores and queries all pages, blocks, and properties.
Exercises: model a notes graph, write queries.

### 19 — Datalog Advanced
`src/learn_clojure/19_datalog_advanced.clj`

Rules, aggregates, query inputs, pull API, entity API. Recursive
queries for tree structures (like Logseq's block hierarchy).
Exercises: complex queries on a sample graph.

---

## Level 7: Async & State Patterns

How Logseq handles async operations and complex state.

### 20 — Promesa (Promises)
`src/learn_clojure/20_promesa.clj`

`p/let`, `p/do`, `p/chain`, `p/catch`. Logseq's primary async
pattern. How it differs from core.async. Exercises: async pipelines,
error handling.

### 21 — Core.async
`src/learn_clojure/21_core_async.clj`

Channels, `go` blocks, `<!`, `>!`, `alts!`. CSP-style concurrency.
Used alongside Promesa in Logseq. Exercises: producer/consumer,
event handling.

### 22 — Malli (Schemas)
`src/learn_clojure/22_malli.clj`

Data validation and schemas. `m/validate`, `m/explain`, function
schemas. Used in Logseq for data integrity. Exercises: define
schemas, validate data.

---

## Level 8: Contributing to Logseq

Put it all together — navigate and contribute to a real codebase.

### 23 — Logseq Codebase Walkthrough
`doc/23_logseq_walkthrough.md`

Monorepo structure, key namespaces, how data flows from user input
through Rum components to Datascript. Setting up the dev environment.
Reading guide with guided code exploration.

### 24 — Your First Contribution
`doc/24_first_contribution.md`

Finding good-first-issues, reading existing code, writing tests,
submitting a PR. Guided walkthrough of fixing a real bug or adding
a small feature.

---

## Suggested Study Plan

| Session | Lessons | Focus |
|---------|---------|-------|
| ~~1~~   | ~~01, 02~~ | ~~Data types and collections~~ DONE |
| ~~2~~   | ~~03, 04~~ | ~~Functions and control flow~~ DONE |
| ~~3~~   | ~~05~~ | ~~Sequences~~ DONE |
| ~~4~~   | ~~06, 07~~ | ~~Destructuring and let~~ DONE |
| ~~5~~   | ~~08~~ | ~~Recursion~~ DONE |
| ~~6~~   | ~~09, 10~~ | ~~Threading and maps~~ DONE |
| ~~7~~   | ~~11, 12~~ | ~~Composition and state~~ DONE |
| 8       | 13, 14 | ClojureScript basics and Hiccup |
| 9       | 15     | Shadow-cljs setup — get a CLJS REPL working |
| 10      | 16     | Rum components — build small UIs |
| 11      | 17     | Protocols and multimethods |
| 12      | 18     | Datascript — model and query data |
| 13      | 19     | Advanced Datalog queries |
| 14      | 20, 21 | Async with Promesa and core.async |
| 15      | 22     | Malli schemas |
| 16      | 23, 24 | Logseq codebase and first contribution |

## Tips

- **Use the REPL.** Start `clj` and try every expression before writing your answer.
- **Read the docstrings.** Each function has a description and example.
- **Check the test file** if you're stuck — the expected outputs are right there.
- **Don't peek at solutions too early.** The struggle is where learning happens.
- **Run tests often.** Fix one function at a time.
- **Read Logseq source early.** Even before Level 8, browse the code to see patterns in action.

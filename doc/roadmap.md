# Clojure Learning Roadmap

An interactive, test-driven approach to learning Clojure. Each lesson has an
exercise file with `__` placeholders — replace them with correct code, then
run the tests to verify.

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

## Level 1: Foundations

These lessons cover the building blocks of every Clojure program.

### 01 — Values and Types
`src/learn_clojure/01_values_and_types.clj`

Numbers, strings, booleans, nil, keywords. Learn what's truthy and falsy
(spoiler: almost everything is truthy). Exercises: 13 functions to fill in.

### 02 — Collections
`src/learn_clojure/02_collections.clj`

Vectors, lists, maps, and sets — Clojure's immutable data structures.
Learn `conj`, `assoc`, `get-in`, and how equality works across types.
Exercises: 14 functions.

### 03 — Functions
`src/learn_clojure/03_functions.clj`

`defn`, anonymous functions (`fn` and `#()`), multi-arity, higher-order
functions, and variadic args. Exercises: 9 functions including closures.

### 04 — Control Flow
`src/learn_clojure/04_control_flow.clj`

`if`, `when`, `cond`, `case`, `and`, `or`. No loops yet — that's lesson 8.
Exercises: 7 functions.

---

## Level 2: Core Techniques

These lessons unlock the patterns that make Clojure code expressive.

### 05 — Sequences
`src/learn_clojure/05_sequences.clj`

The seq abstraction: `map`, `filter`, `reduce`, `take`, `drop`, `partition`.
These replace most loops you'd write in other languages.
Exercises: 10 functions, culminating in a multi-step pipeline.

### 06 — Destructuring
`src/learn_clojure/06_destructuring.clj`

Pull apart vectors and maps in function arguments and `let` bindings.
Nested destructuring, defaults with `:or`. Exercises: 7 functions.

### 07 — Let Bindings and Scope
`src/learn_clojure/07_let_and_scope.clj`

`let`, `if-let`, `when-let`, sequential bindings, and shadowing.
Exercises: 6 functions.

### 08 — Recursion
`src/learn_clojure/08_recursion.clj`

`loop`/`recur` for tail-call optimization. Factorial, Fibonacci,
custom collection processing. Exercises: 6 functions.

---

## Level 3: Idiomatic Clojure

These lessons teach the patterns that experienced Clojurists reach for daily.

### 09 — Threading Macros
`src/learn_clojure/09_threading.clj`

`->`, `->>`, `some->`. Transform deeply nested code into readable
pipelines. Exercises: 6 functions.

### 10 — Maps In Depth
`src/learn_clojure/10_maps_in_depth.clj`

`assoc-in`, `update-in`, `merge-with`, `select-keys`, `update-vals`.
Maps are THE data structure — master them. Exercises: 8 functions.

### 11 — Function Composition
`src/learn_clojure/11_composition.clj`

`comp`, `partial`, `juxt`, `complement`, `apply`. Build complex
behavior from simple, reusable pieces. Exercises: 7 functions.

### 12 — Atoms and State
`src/learn_clojure/12_atoms_and_state.clj`

`atom`, `swap!`, `reset!`, `deref`/`@`. Safe state management,
closures over atoms, building a counter service. Exercises: 9 functions.

---

## Suggested Study Plan

| Session | Lessons | Focus |
|---------|---------|-------|
| 1       | 01, 02  | Get comfortable with data types and collections |
| 2       | 03, 04  | Functions and control flow |
| 3       | 05      | Spend time on sequences — they're fundamental |
| 4       | 06, 07  | Destructuring and let — practice in the REPL |
| 5       | 08      | Recursion — take your time |
| 6       | 09, 10  | Threading and maps — the Clojure sweet spot |
| 7       | 11, 12  | Composition and state — putting it all together |

## Tips

- **Use the REPL.** Start `clj` and try every expression before writing your answer.
- **Read the docstrings.** Each function has a description and example.
- **Check the test file** if you're stuck — the expected outputs are right there.
- **Don't peek at solutions too early.** The struggle is where learning happens.
- **Run tests often.** Fix one function at a time.

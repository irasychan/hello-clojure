# 2026-03-14 Learning Summary

## Lessons Covered
- **Lesson 4: Control Flow** — `if`, `when`, `cond`, `case`, `and`/`or`
- **Lesson 5: Sequences** — `map`, `filter`, `remove`, `reduce`, `take`, `drop`, `partition`
- **Lesson 6: Destructuring** — vector, map, nested destructuring in args and `let`
- **Lesson 7: Let and Scope** — `let`, `if-let`, `when-let`, shadowing
- **Lesson 8: Recursion** — `loop`/`recur`, accumulators, `peek`/`pop`
- **Lesson 9: Threading** — `->`, `->>`, `some->`, pipeline-style code
- **Lesson 10: Maps In Depth** — `assoc-in`, `update-in`, `merge-with`, `select-keys`, `reduce-kv`
- **Lesson 11: Composition** — `comp`, `partial`, `juxt`, `complement`, `apply`
- **Lesson 12: Atoms and State** — `atom`, `swap!`, `reset!`, `deref`/`@`, closures over atoms

## Key Concepts Learned
- `case` matches compile-time constants; use `cond` for runtime predicates
- Keywords are functions: `(map :name coll)` instead of `(map #(% :name) coll)`
- `conj` adds where it's cheapest: front for lists, back for vectors
- Both lists and vectors behave like stacks, not queues — use `PersistentQueue` for FIFO
- `peek`/`pop` are O(1) on vectors (operate on the back)
- Vectors are 32-way tries; lists are linked lists — structure determines performance
- `->` threads as first arg (maps), `->>` threads as last arg (sequences)
- `some->` short-circuits on nil — useful for safe nested lookups
- `swap!` passes extra args to the function: `(swap! a assoc :k v)` not `(swap! a #(assoc % :k v))`
- `comp` applies right-to-left; read it backwards
- Closures let functions share state over a common atom
- REPL workflow: `clj`, `require` with `:reload`, test interactively

## Mistakes and Fixes
- Used nested `if` instead of `cond` for multi-branch conditionals (lesson 4)
- Forgot `Math/sqrt` in `hypotenuse` (lesson 7)
- Shadowed variable name in `find-and-double` with `if-let` (lesson 7)
- Wrapped unnecessary `(or s nil)` in `when-let` — it handles nil checks already (lesson 7)
- Initial `fibonacci` didn't handle base cases (lesson 8)
- Used `(= [] c)` instead of `(empty? c)` for empty check (lesson 8)
- Used `(filter #(not (= nil %)) coll)` instead of `(remove nil? coll)` (lesson 5)
- Used `(filter #(= 0 (mod % 2)) coll)` instead of `(filter even? coll)` (lesson 5)
- Wrapped `assoc` in parens inside `swap!`: `(swap! a (assoc k v))` instead of `(swap! a assoc k v)` (lesson 12)
- Used anonymous wrappers around named functions: `(complement #(str/blank? %))` instead of `(complement str/blank?)` (lesson 11)

## Progress
- 12 of 12 lessons completed (100%)

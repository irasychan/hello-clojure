# AGENTS.md

## Purpose
This file guides agentic coding tools working in this repository. Follow these commands and style
rules unless the user asks otherwise.

## Quick Facts
- Language: Clojure
- Build tooling: tools.build via `build.clj`
- Dependency management: `deps.edn`
- Tests: `cognitect.test-runner`

## Commands

### Run the app
- Run via `:exec-fn`: `clojure -X:run-x`
- Run via `:main-opts`: `clojure -M:run-m`
- Override name (exec): `clojure -X:run-x :name '"Someone"'`
- Override name (main): `clojure -M:run-m Via-Main`

### Build
- CI pipeline (tests + uberjar): `clojure -T:build ci`
- Uberjar path (default): `target/net.clojars.hello-clojure/hello-clojure-0.1.0-SNAPSHOT.jar`

### Test
- Run all tests (build task): `clojure -T:build test`
- Run all tests (direct runner): `clojure -M:test -m cognitect.test-runner`
- Run a single test namespace: `clojure -M:test -m cognitect.test-runner -n hello-clojure.hello-clojure-test`
- Run a single test var: `clojure -M:test -m cognitect.test-runner -n hello-clojure.hello-clojure-test -v a-test`

### Lint / Format
- No linter or formatter configured in this repo.
- If you introduce one, document it here and keep tooling optional for contributors.

## Project Layout
- Source: `src/`
- Tests: `test/`
- Resources: `resources/`
- Build tasks: `build.clj`

## Code Style Guidelines

### Namespaces and Files
- File paths use underscores; namespaces use hyphens.
  - Example: `src/hello_clojure/hello_clojure.clj` -> `hello-clojure.hello-clojure`.
- One primary namespace per file unless there is a clear need to split.
- Namespace declaration order: `ns`, `:refer-clojure`, `:require`, `:import`, `:gen-class`.
- Keep `:require` entries sorted alphabetically by namespace.

### Formatting
- Use standard Clojure indentation (2 spaces).
- Keep lines under ~100 characters when practical.
- Blank line between top-level `def`/`defn` forms for readability.
- Avoid trailing whitespace.

### Imports and Requires
- Prefer `:as` aliases for non-core namespaces.
- Prefer `:refer` only for common test macros (`deftest`, `is`, `testing`).
- Avoid `:refer :all`.

### Naming Conventions
- Functions and vars: kebab-case (`greet`, `run-tests`).
- Private functions: use `defn-`.
- Predicates: end with `?` (`valid-name?`).
- Mutating or effectful functions: use `!` (`write!`).
- Constants: use `def` with kebab-case unless truly global and stable.

### Docstrings
- Add docstrings for public functions or any non-obvious behavior.
- Keep docstrings short, single sentence when possible.

### Types and Data
- Prefer simple data maps with keyword keys.
- Avoid type hints unless you need interop performance.
- For interop, add explicit type hints only at call sites that need them.

### Error Handling
- Prefer explicit validation and early returns in pure functions.
- Use `ex-info` with a meaningful message and map data.
- Catch broad exceptions only at boundaries (CLI or I/O).

### Side Effects
- Keep pure functions separate from I/O.
- Put printing or logging at the edges (`-main`, command handlers).

### Testing
- Use `clojure.test` with `deftest` and `testing` blocks.
- Keep tests deterministic and avoid global state.
- Name tests to reflect behavior (`greet-uses-default-name`).

## Build Rules (from build.clj)
- `test` task runs `cognitect.test-runner` with the `:test` alias.
- `ci` task runs tests, then builds an uberjar.
- `ci` deletes `target/` before building.

## Contributor Expectations
- Keep changes small and focused.
- Update tests when behavior changes.
- Update this file if you add new tooling or commands.

## Repository-specific Rules
- No Cursor rules found in `.cursor/rules/` or `.cursorrules`.
- No Copilot rules found in `.github/copilot-instructions.md`.

## Notes for Agents
- Do not assume additional tooling beyond `clojure` CLI.
- When adding dependencies, update `deps.edn` and mention it in the change summary.
- Avoid introducing new files unless requested.

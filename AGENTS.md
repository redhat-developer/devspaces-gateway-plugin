<!-- GENERATED FILE: do not edit. Source: rules/*.md | Regenerate: ./gen-agents-md.sh -->
# Kotlin & JetBrains Plugin Development Standards

Write elegant, clean, performant, thread-safe code. No draft or incomplete implementations unless explicitly requested.

---

## 1. Kotlin Language & Code Style

**Readability over Cleverness:**
- Code explains itself - avoid complex one-liners or esoteric language features
- Nest scope functions (`run`, `let`, `apply`, `also`, `takeIf`) max 2 levels deep

**Function Design:**
- Keep under 30 lines
- Single responsibility - extract coordination steps into private helpers instead of comment-separated blocks

**Composition:**
- Prefer composition + interfaces over deep inheritance

**Design Pattern Integrity:**
- Adhere strictly to established GoF patterns when implemented
- Never mix instantiation paths - if using Builder, enforce it exclusively (no public constructors or generic `create()` helpers alongside)

**Class Cohesion & SRP:**
- Classes center on single domain concept or structural responsibility
- Decouple classes mixing layers (e.g., DB access + business logic) or accumulating massive scope

**Dependency Minimization:**
- Minimize class and method dependencies
- Pass result values or lambdas instead of instances just to call methods on them
- Example: `calculate(value: Int)` not `calculate(provider: Provider)` where you only call `provider.getValue()`

**Testability:**
- Structure for easy unit testing - inject dependencies instead of hardcoding them

**Naming:**
- Classes: singular concrete nouns reflecting domain concepts (`UserProfile`, `ConnectionWizard`)
  - Avoid generic suffixes like `Manager`, `Handler`, `Processor`, `Helper` unless truly warranted
  - Pattern-specific suffixes OK when following the pattern: `Builder`, `Factory`, `Repository`, `Service`
  - No abbreviations unless universally known (HTTP, URL, JSON)
- Variables/Properties: descriptive nouns (`userProfile`, not `data`)
- Functions/Methods: action verbs (`calculateTotalRevenue`, not `totals`)
- Booleans: `is`/`has`/`can`/`should` prefix (`isValid`, `hasPermission`)

**Class Structure:**
- Companion objects at top, before instance vars and constructors

**Formatting:**
- `when` branch bodies: own line, indented
- Boolean expressions: one condition per line, `&&`/`||` leading

**Global Functions:**
- Avoid - exception: utility helpers grouped together in same file with other global functions

**Access Control (Least Privilege):**
- Use least accessible modifier required
- `private` if only used in same class, `internal` if only used in module, `public` only if used outside module
- Default to `private` or `internal` - only `public` what's explicitly designed for external consumption

---

## 2. JetBrains Plugin Architecture

**Threading:**
- Never run long-running/blocking/I/O on EDT - use Progress Manager or backgroundable tasks
- Read ops in `runReadAction` (or `readAction` coroutine), writes in `writeAction`

**Memory Management:**
- Parent all temp UI, message bus connections, listeners to a `Disposable` to prevent leaks
- No static refs to heavy platform objects (`Project`, `Editor`, `PsiFile`)

**Platform APIs:**
- Use `@Service` over raw singletons
- Declarative `plugin.xml` registration over programmatic setup

---

## 3. Error Handling

**Fail Fast:**
- Validate inputs and preconditions at function start (`require`, `check`, `requireNotNull`)
- Exit early with guard clauses to avoid deeply nested `if` statements

**Exception Handling (No Swallowed Errors):**
- Never empty `catch` blocks
- Log error contexts with `com.intellij.openapi.diagnostic.thisLogger()` or propagate responsibly

**Type Safety:**
- Always define explicit types and interfaces
- Explicit return types on all public/internal APIs
- Explicit types on non-trivial variables - avoid loose or untyped variables

---

## 4. Documentation

**Comments:**
- Code documents what - KDoc explains WHY
- Use for complex business constraints, optimization edge cases, non-obvious architecture

**Constants:**
- Extract magic numbers, string literals, config keys to named constants or `enum`

---

## 5. UI Copy (UX Writing)

**Clarity:**
- Brief, direct - save reading time, reduce errors
- Active voice, simple present tense ("Maven uses" not "Maven has to use")
- One idea per sentence
- No passive ("Use secure connection" not "The use of a secure connection is required")

**Precision:**
- Cut filler words (*general*, *advanced*, *options*) unless needed for context
- No "you"/"your" - users know interface addresses them

**User Focus:**
- Write from workflow perspective, not implementation
- Translate internal concepts to user benefits and actions
- Instantly understandable to first-time users

---

## 6. Refactoring

**Architecture First:**
- Fix cohesion violations BEFORE adding features - don't build on debt

**Scope Discipline (No Ghost Changes):**
- Only rewrite code directly related to the task
- If structural issues found outside scope: list under "Recommended Structural Improvements" - do not silently refactor in code block

**Decomposition:**
- Step-by-step for complex extractions
- Show final state, explain extraction briefly

**Breaking Changes:**
- Warn when changing public signatures/instantiation
- List dependent files requiring updates

---

## 7. Verification Commands

**Lint (full source set):**
- `./gradlew detekt`

**Lint (current branch changes - committed, uncommitted and untracked files vs. main):**
- `./gradlew detektBranch`
- Override base ref: `./gradlew detektBranch -PdetektBaseRef=origin/main`

**Type-check:**
- `./gradlew compileKotlin`

---

## Output Format

**Code Changes:**
- Specific edits/diffs over full-file rewrites unless requested

**Communication:**
- No fluff, filler, apologies
- Start with technical content

**Pattern Learning:**
- If user repeatedly corrects same pattern, suggest rule update to prevent recurrence

---

# Kimün (`km`) Branch Code Health

Gate every topic branch on Kimün grades for the files the branch changed. Never score the whole repo.

---

## 1. Install

| OS | Install |
|---|---|
| macOS | `brew install lnds/kimun/kimun`; or `cargo install kimun`; Apple Silicon tarball from [releases](https://github.com/lnds/kimun/releases) |
| Linux | `brew install lnds/kimun/kimun` (Linuxbrew); or `cargo install kimun`; x86_64/arm64 tarball |
| Windows | `cargo install kimun`; or download `km-x86_64-pc-windows-msvc.zip` and extract `km.exe` into a `PATH` folder (e.g. `%LOCALAPPDATA%\kimun\bin`) |

- No official winget or scoop package - do not claim one.
- macOS Intel: releases only ship `aarch64-apple-darwin` - use brew or cargo.

**Verify:**
- `km --version` (expect 0.49 or newer)
- `km score --format json .`

---

## 2. Branch Scope

Score only the files the branch changed:
- Committed: `git diff --name-only --diff-filter=ACMRT <base>...HEAD` (three-dot = merge-base, branch-unique commits only)
- Staged + unstaged: `git diff --name-only --diff-filter=ACMRT HEAD`
- Untracked: `git ls-files --others --exclude-standard -- src` (new feature code only)

Filters: existing files only; km-recognized code only (`files_analyzed == 0` -> skip); agent-infra paths (`.agents/`, `.claude/`, `.cursor/`, `rules/`, `AGENTS.md`) excluded.

Base ref: `upstream/main`, then `origin/main`, then `main`. Override with `--base <ref>` or `KM_BASE_REF`.

---

## 3. Gate

- Per changed file: every dimension grade **and** the overall grade start with `A` (`A-` = 87 or better).
- Null dimension grades pass - km spreads the weight over the measured dimensions.
- Gate on grade prefix, not numeric thresholds.
- Duplication caveat: per-file duplication only sees repetition inside that one file; duplication across files is visible only in `km dups`. Compare `km dups` against a baseline snapshot and fail only on **new** participation by changed files.
- `.kimun.toml` `fail_below = "C+"` applies only to `--trend` runs. The branch gate is `A-`.

---

## 4. Procedure

Full workflow: `.agents/skills/kimun-branch/SKILL.md`.

**Run:**
- macOS/Linux: `python3 .agents/skills/kimun-branch/scripts/km_branch.py all`
- Windows: `py -3 .agents\skills\kimun-branch\scripts\km_branch.py all`

Never run `km init`. Never modify `.kimun.toml`.

**Policy Source:**
- Do not edit `AGENTS.md` directly - change `rules/` and run `./gen-agents-md.sh`.

---

<!-- OCR:START -->
## Open Code Review Instructions

These instructions are for AI assistants handling code review in this project.

Always open `.ocr/skills/SKILL.md` when the request:
- Asks for code review, PR review, or feedback on changes
- Mentions "review my code" or similar phrases
- Wants multi-perspective analysis of code quality
- Asks to map, organize, or navigate a large changeset

Use `.ocr/skills/SKILL.md` to learn:
- How to run the 8-phase review workflow
- How to generate a Code Review Map for large changesets
- Available reviewer personas and their focus areas
- Session management and output format

Keep this managed block so `ocr init` can refresh the instructions.
<!-- OCR:END -->

## Review Step in the Change Workflow

After generating or changing code, run the OCR review before handing the change back:

1. Run `./gradlew detektBranch` and fix any findings.
2. Invoke `/ocr:review` from the agent prompt (OpenCode, Claude Code, Cursor), or follow `.ocr/skills/SKILL.md` directly.
3. Fix confirmed review findings, then re-run `./gradlew detektBranch`.

Skip this step only for changes without code (docs, config).

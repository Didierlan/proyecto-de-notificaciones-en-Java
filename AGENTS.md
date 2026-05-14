# AGENTS.md

Guidance for autonomous coding agents working in this repository.

## 1) Repository Snapshot

- Language: Java (JDK 21 expected; Dockerfile uses `eclipse-temurin:21-jdk`).
- Build system: none (no Maven/Gradle present).
- Entry point: `Principal` (`Principal.java`).
- Packages:
  - `modelo.usuario`
  - `modelo.notificacion`
- Current execution model: compile `.java` sources with `javac`, run with `java`.

## 2) Source Layout

- `Principal.java`: application entry point and orchestration example.
- `modelo/usuario/Usuario.java`: abstract base user model.
- `modelo/usuario/UsuarioRegular.java`: concrete user type.
- `modelo/usuario/UsuarioPremium.java`: concrete user type with `nivel` validation.
- `modelo/notificacion/CanalNotificacion.java`: notification channel interface.
- `modelo/notificacion/Email.java`, `SMS.java`, `Push.java`: channel implementations.
- `Dockerfile`: containerized compile/run flow.

## 3) Build, Lint, and Test Commands

Because there is no Maven/Gradle wrapper, use plain JDK commands unless you add a toolchain.

### 3.1 Build (local JDK)

- Compile all Java files:

```bash
javac -d . $(find . -name "*.java")
```

- Run app:

```bash
java Principal
```

### 3.2 Build/Run (Docker)

- Build image:

```bash
docker build -t clases-java .
```

- Run container:

```bash
docker run --rm clases-java
```

### 3.3 Lint / Static Analysis

- No linter configured yet.
- Preferred lightweight check (if available in environment):

```bash
javac -Xlint:all -d . $(find . -name "*.java")
```

- If introducing a linter (Checkstyle, PMD, SpotBugs), document exact command here.

### 3.4 Tests (current and recommended)

- No test framework is currently configured in this repository.
- If you add JUnit tests without Maven/Gradle, prefer JUnit Platform Console.

Run all tests (example once tests exist):

```bash
java -jar junit-platform-console-standalone.jar \
  --class-path . \
  --scan-class-path
```

Run a single test class:

```bash
java -jar junit-platform-console-standalone.jar \
  --class-path . \
  --select-class modelo.usuario.UsuarioPremiumTest
```

Run a single test method:

```bash
java -jar junit-platform-console-standalone.jar \
  --class-path . \
  --select-method modelo.usuario.UsuarioPremiumTest#deberiaValidarNivel
```

If Maven is later added, expected single-test pattern is:

```bash
mvn -Dtest=UsuarioPremiumTest test
mvn -Dtest=UsuarioPremiumTest#deberiaValidarNivel test
```

If Gradle is later added, expected single-test pattern is:

```bash
./gradlew test --tests "modelo.usuario.UsuarioPremiumTest"
./gradlew test --tests "modelo.usuario.UsuarioPremiumTest.deberiaValidarNivel"
```

## 4) Coding Style Conventions

Follow existing code style in this repository unless user instructions override it.

### 4.1 Packages and Files

- Keep package names lowercase (`modelo.usuario`, `modelo.notificacion`).
- One top-level public class/interface per file.
- File name must match public type name.
- Keep package declaration first line, then imports, then type definition.

### 4.2 Imports

- Prefer explicit imports over wildcard imports in new code.
- Group order:
  1. `java.*` / `javax.*`
  2. Project imports (`modelo.*`)
- Avoid unused imports; remove when refactoring.

### 4.3 Formatting

- Use 4 spaces for indentation.
- Use K&R braces (`{` on same line).
- Keep methods short and focused.
- Add a blank line between logical blocks, not between every statement.
- Prefer lines under ~120 chars where practical.

### 4.4 Types and API Design

- Prefer interfaces/abstractions for behavior (`CanalNotificacion`).
- Use `final` fields for immutable state.
- Prefer constructor injection for required dependencies/configuration.
- Keep inheritance shallow; use composition where sensible.
- Use concrete return types only when needed; otherwise return interfaces.

### 4.5 Naming

- Classes/interfaces: `PascalCase` (`UsuarioPremium`, `CanalNotificacion`).
- Methods/variables/fields: `camelCase` (`getTipo`, `appId`).
- Constants: `UPPER_SNAKE_CASE`.
- Booleans should read as predicates (`esValido`, `tienePermiso`).
- Use Spanish domain naming consistently unless a new module chooses English; avoid mixed terminology inside same module.

### 4.6 Error Handling and Validation

- Validate constructor/method inputs early.
- Throw `IllegalArgumentException` for invalid caller input (current project pattern).
- Error messages should be specific and actionable.
- Do not swallow exceptions silently.
- Prefer failing fast over partial, hidden failure states.

### 4.7 Nullability and Defensive Programming

- Check `null` for external inputs before use.
- Use `String#isBlank()` for textual validation.
- Avoid returning `null` where empty value/object can be returned.
- Keep invariants enforced in constructors.

### 4.8 Collections and Control Flow

- Use `List.of(...)` for fixed immutable lists.
- Favor enhanced for-loops for straightforward iteration.
- Avoid deeply nested conditionals; extract helper methods when branching grows.

### 4.9 Logging and Output

- Current code uses `System.out.println` for demo output.
- For production-style features, prefer a logging framework (`java.util.logging` or SLF4J).
- Keep log/output lines concise and contextual.

### 4.10 Comments and Documentation

- Prefer self-explanatory code over verbose comments.
- Add comments only for non-obvious reasoning or constraints.
- Public APIs should include JavaDoc when behavior is not obvious.

## 5) Agent Working Rules for This Repo

- Before major edits, inspect related files for local conventions.
- Keep changes minimal and targeted; avoid broad rewrites.
- Do not introduce new frameworks/build tools unless requested.
- If adding tests, keep package structure mirrored under test sources.
- If you introduce Maven or Gradle, update this file with exact commands.

## 6) Cursor/Copilot Rule Sources

- `.cursor/rules/`: not found at time of writing.
- `.cursorrules`: not found at time of writing.
- `.github/copilot-instructions.md`: not found at time of writing.

If these files are added later, treat them as high-priority instructions and sync this AGENTS.md accordingly.

## 7) Quick Agent Checklist

- Confirm JDK availability (`java -version`, `javac -version`).
- Compile after code changes.
- Run app or tests relevant to touched code.
- Preserve package structure and naming patterns.
- Keep validation and fail-fast behavior consistent.
- Update this file when workflow/tooling conventions change.

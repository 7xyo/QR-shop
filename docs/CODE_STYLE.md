# Code Style

Baseline: [official Kotlin style guide](https://kotlinlang.org/docs/coding-conventions.html)
enforced by **ktlint**, plus static analysis by **detekt**
(`config/detekt/detekt.yml`). Both must pass with zero findings.

## Kotlin

- 4-space indentation, max line length 120 (see `.editorconfig`).
- No wildcard imports.
- `val` over `var`; immutable data classes for state.
- Explicit visibility on public API; prefer `internal` when possible.
- Coroutines: structured concurrency only — no `GlobalScope`.
- Nullability: avoid `!!`; model absence explicitly.

## Naming

| Thing | Convention | Example |
| --- | --- | --- |
| Composable screen | `XxxScreen` | `ScannerScreen` |
| ViewModel | `XxxViewModel` | `ScannerViewModel` |
| UI state | `XxxUiState` | `ScannerUiState` |
| Use case | Verb-phrase + `UseCase` | `SaveScanUseCase` |
| Repository interface | `XxxRepository` | `ScanRepository` |
| Repository impl | `XxxRepositoryImpl` | `ScanRepositoryImpl` |
| Room entity | `XxxEntity` | `ScanEntity` |
| DAO | `XxxDao` | `ScanDao` |
| Hilt module | `XxxModule` | `DatabaseModule` |

## Compose

- Composables are `PascalCase` functions; state-hoisted, stateless where
  possible (`Screen` composable takes `uiState` + event lambdas).
- One screen per file; small reusable pieces may live in the same file if
  private to that screen.
- `Modifier` is always the first optional parameter, defaulting to `Modifier`.
- Use Material 3 components and theme tokens (`MaterialTheme.colorScheme.*`);
  no hardcoded colors/dimensions in screens.
- Provide `@Preview` for stateless composables where practical.
- Never use XML layouts.

## Resources

- User-visible strings → `res/values/strings.xml`, keys in
  `snake_case` prefixed by screen (`scanner_permission_rationale`).

# Testing

## Requirements

- Every **use case** and **ViewModel** gets unit tests.
- Repository implementations get unit tests with fake DAOs/data sources.
- Bug fixes must include a regression test.
- `./gradlew test` must pass before a task is considered done.

## Stack

| Purpose | Library |
| --- | --- |
| Test runner / assertions | JUnit 4 + kotlin-test |
| Coroutines | `kotlinx-coroutines-test` (`runTest`, `StandardTestDispatcher`) |
| Flow assertions | Turbine |

## Conventions

- Location: `app/src/test/kotlin`, mirroring the main package structure
  (`com.qrshop.app.domain.usecase.SaveScanUseCaseTest`).
- Test names: backtick sentences —
  `` fun `saves scan and emits updated history`() ``.
- Prefer **fakes** (hand-written test doubles implementing domain
  interfaces) over mocking frameworks.
- Inject `TestDispatcher` instead of real dispatchers (see
  `docs/ARCHITECTURE.md` — dispatchers are always injected).
- ViewModel tests: use a `MainDispatcherRule` to swap `Dispatchers.Main`.
- No flaky sleeps; drive virtual time with the test scheduler.

## Instrumented / UI tests

- Live in `app/src/androidTest` when added; Compose UI tests use
  `createAndroidComposeRule`. Keep them minimal and deterministic.

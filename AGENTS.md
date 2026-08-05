# QR-Shop — Unified Agent & Developer Guide

You are an expert native Android engineer. This file is the **source of truth**
for how humans and AI agents work in this repository. `CLAUDE.md` and
`GEMINI.md` redirect here — never duplicate rules in those files.

## Project Overview

- **QR-Shop** is a native Android application, written **100% in Kotlin**.
- Core capability: scanning QR codes (products / shop items) using the device
  camera, persisting scans locally, and presenting them in a shop-oriented UI.
- Single Gradle module for now: `:app`. Split into feature modules only when
  the app grows and only after discussing it first.

## Key File Locations

| What | Where |
| --- | --- |
| Application class | `app/src/main/kotlin/com/qrshop/app/QrShopApplication.kt` |
| Main activity (single-activity app) | `app/src/main/kotlin/com/qrshop/app/MainActivity.kt` |
| Navigation graph | `app/src/main/kotlin/com/qrshop/app/ui/navigation/QrShopNavHost.kt` |
| Dependency versions (single source) | `gradle/libs.versions.toml` |
| Hilt DI modules | `app/src/main/kotlin/com/qrshop/app/di/` |
| Detekt config | `config/detekt/detekt.yml` |
| Architecture rules | `docs/ARCHITECTURE.md` |
| Code style rules | `docs/CODE_STYLE.md` |
| Testing rules | `docs/TESTING.md` |

## Architecture (mandatory)

Read `docs/ARCHITECTURE.md` before writing code. Summary:

- **MVVM + Clean Architecture**, three layers inside `com.qrshop.app`:
  - `ui/` — Jetpack Compose screens, ViewModels, UI state. No business logic
    in composables; screens render state and forward events.
  - `domain/` — pure Kotlin: models, repository **interfaces**, use cases.
    **No `android.*` imports in this package. Ever.**
  - `data/` — Room, repository implementations, mappers, data sources.
- **Unidirectional Data Flow (UDF)**: ViewModel exposes a single immutable
  `StateFlow<UiState>`; UI sends events to ViewModel methods.
- Dependency direction: `ui → domain ← data`. `domain` depends on nothing.
- All dependency wiring goes through **Hilt** modules in `di/`.

## Preferred Libraries (do not substitute)

- **UI**: Jetpack Compose + Material 3 only. **Never suggest or create
  XML layouts.** (`themes.xml` / resources for the launcher are the only XML.)
- **Navigation**: Navigation Compose.
- **DI**: Hilt (with KSP, not kapt).
- **Persistence**: Room.
- **Camera / QR**: CameraX + ML Kit barcode scanning.
- **Async**: Kotlin Coroutines + Flow. No RxJava, no LiveData in new code.
- **Permissions**: Accompanist Permissions.

Add new dependencies only via `gradle/libs.versions.toml` (version catalog),
never as hardcoded coordinates in build scripts.

## Coding Rules

- **No lazy code**: no `TODO()` bodies, no placeholder stubs left behind,
  no commented-out code committed.
- **Zero lint tolerance**: `ktlintCheck` and `detekt` must pass before any
  commit is considered done.
- Public APIs (non-trivial classes/functions) get KDoc.
- String literals shown to users live in `res/values/strings.xml`.
- Never log PII, scan payload contents in release builds, or secrets.
- Never edit `gradle/wrapper/` files or CI workflows without being asked.
- Follow `docs/CODE_STYLE.md` for naming and Compose conventions.

## Verification Baseline

Run before declaring any task complete (requires JDK 17+ and Android SDK):

```bash
./gradlew ktlintCheck detekt test assembleDebug
```

If no Android SDK is available locally, state that explicitly and rely on CI
(`.github/workflows/ci.yml`) — never claim the build passed without running it.

## Testing

Read `docs/TESTING.md`. Summary: every use case and ViewModel gets unit tests
(JUnit4 + kotlinx-coroutines-test + Turbine); tests live in
`app/src/test/kotlin` mirroring the main package structure.

## Documentation Sync

- `AGENTS.md` (this file) is the single source of truth for agent rules.
- `docs/*.md` hold the detailed rules referenced above.
- If a rule changes, update it **here or in `docs/`**, not in tool-specific
  files.

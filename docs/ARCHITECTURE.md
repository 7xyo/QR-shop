# Architecture

QR-Shop follows **MVVM + Clean Architecture** with strict layer boundaries.

## Package Structure

```
com.qrshop.app
├── QrShopApplication.kt      # @HiltAndroidApp entry point
├── MainActivity.kt           # Single activity, hosts Compose NavHost
├── ui/                       # Presentation layer
│   ├── navigation/           #   NavHost + route definitions
│   ├── theme/                #   Material 3 theme (Color, Type, Theme)
│   ├── home/                 #   Home / scan-history screen
│   └── scanner/              #   QR scanner screen + ViewModel + UiState
├── domain/                    # Business layer — PURE KOTLIN
│   ├── model/                #   Domain models (QrScan, ...)
│   ├── repository/           #   Repository INTERFACES only
│   └── usecase/              #   One class per use case
├── data/                      # Data layer
│   ├── local/                #   Room: database, DAOs, entities
│   └── repository/           #   Repository implementations + mappers
└── di/                        # Hilt modules (Database, Repository, ...)
```

## Dependency Rules

```
ui ──────► domain ◄────── data
            (pure)
```

1. `domain` imports **nothing** from `android.*`, `androidx.*`, `ui`, `data`,
   or any framework. Only Kotlin stdlib, coroutines, and `javax.inject`.
2. `ui` depends on `domain` (use cases, models). It never touches `data`
   types directly — Hilt injects use cases, which receive repository
   interfaces bound to `data` implementations.
3. `data` implements `domain` interfaces and maps entities ↔ domain models.
   Room entities never leak outside `data`.
4. Cross-layer wiring happens exclusively in `di/` Hilt modules.

## Presentation Rules (UDF)

- Each screen: `XxxScreen.kt` (composables), `XxxViewModel.kt`,
  `XxxUiState.kt` (immutable data class / sealed interface).
- ViewModel exposes exactly one `StateFlow<XxxUiState>` via
  `_uiState.asStateFlow()`; UI collects it with
  `collectAsStateWithLifecycle()`.
- UI events are plain ViewModel method calls (`onScanDetected(...)`).
- No `Context`, `Activity`, or composable references inside ViewModels.
- Side effects (navigation, snackbars) are modeled as state or one-shot
  events, never launched from composition directly.

## Data Rules

- Room is the single source of truth for scan history; DAOs return `Flow`.
- Repository implementations are `@Singleton` and injected via
  `@Binds` in `di/RepositoryModule.kt`.
- All I/O runs on injected dispatchers — never hardcode `Dispatchers.IO`
  at call sites; inject it so tests can replace it.

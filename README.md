# QR-Shop

Native Android QR-shop foundation built with Kotlin, Jetpack Compose, CameraX,
ML Kit, Room, and Hilt.

## Current foundation

- Single-activity Jetpack Compose application
- Home screen with locally persisted scan history
- Camera permission flow
- CameraX preview with ML Kit QR-code analysis
- MVVM + Clean Architecture package boundaries
- Room persistence and Hilt dependency injection
- Ktlint, Detekt, unit tests, and GitHub Actions CI

## Requirements

- Android Studio with a compatible Android Gradle Plugin toolchain
- JDK 17 or newer
- Android SDK platform 35 and build tools 35.0.0
- A physical device or emulator with a camera for scanner testing

The local agent environment used to scaffold this repository does not currently
contain `java` or `ANDROID_HOME`, so a local Gradle build cannot be claimed
until those tools are installed. CI runs the verification command automatically.

## Build and verify

```bash
chmod +x ./gradlew
./gradlew ktlintCheck detekt test assembleDebug
```

Install the debug APK on a connected device with:

```bash
./gradlew installDebug
```

## Project rules

Read [`AGENTS.md`](AGENTS.md) before making changes. Detailed architecture,
style, and testing rules are in [`docs/`](docs/).

## Package

`com.qrshop.app`

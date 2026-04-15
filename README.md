# OJS JetBrains Plugin

![labs](https://img.shields.io/badge/OJS-Labs-blueviolet)

> **Part of [OJS Labs](../STABILITY.md#ojs-labs)** — forward-looking R&D, not part of the core release train.

IntelliJ IDEA / JetBrains IDE plugin for Open Job Spec — Replay Studio integration,
job type autocompletion, and queue visualization.

## Features

- **Replay Action** — Open a replay session from OJS Studio directly in the IDE
- **Job Type Completion** — IntelliSense for job type names from connected OJS servers
- **Queue Explorer** — View queue depths and job states in the tool window

## Architecture

```
src/
  ReplayAction.kt    # Action to open replay sessions
build.gradle.kts     # IntelliJ plugin build configuration
```

## Building

```bash
./gradlew buildPlugin
```

## Requirements

- IntelliJ IDEA 2024.1+
- JDK 17+

## Status

**M6 P1 prototype** — action stub with placeholder UI.

## License

Apache-2.0

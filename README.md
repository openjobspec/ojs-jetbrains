# OJS JetBrains Plugin

![labs](https://img.shields.io/badge/OJS-Labs-blueviolet)

> **Part of [OJS Labs](https://github.com/openjobspec/openjobspec/blob/main/STABILITY.md#ojs-labs)** — forward-looking R&D, not part of the core release train.
>
> **Experimental support boundary:** this source stub has no
> production-readiness, IDE-compatibility, or release-support commitment.
> Maintenance is best-effort; report vulnerabilities privately as described
> in [SECURITY.md](SECURITY.md).

IntelliJ IDEA / JetBrains IDE plugin for Open Job Spec — Replay Studio integration,
job type autocompletion, and queue visualization.

## Intended features

- **Replay Action** — Open a replay session from OJS Studio directly in the IDE
- **Job Type Completion** — IntelliSense for job type names from connected OJS servers
- **Queue Explorer** — View queue depths and job states in the tool window

## Architecture

```
src/
  ReplayAction.kt    # Action to open replay sessions
build.gradle.kts     # IntelliJ plugin build configuration
```

## Development status

This checkout is not yet a self-contained JetBrains plugin project. It lacks a
Gradle wrapper, settings file, plugin descriptor, conventional source layout,
and tests. The Gradle file records intended platform metadata, but no build or
CI result is claimed until the missing project scaffold is implemented.

## Requirements

- IntelliJ IDEA 2024.1+
- JDK 17+

## Status

**M6 P1 source stub** — `ReplayAction` currently prompts for a session ID and
shows the URL that a future embedded browser would open. Embedded replay,
completion, and queue-explorer functionality are not implemented.

## License

[Apache-2.0](LICENSE)

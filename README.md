# Release CLI: first publish

Minimal Android app, package `dev.releasefixture.firstpublish`. No third-party runtime dependencies.

Build with JDK 17 and Android SDK Platform 36: `./gradlew :app:assembleDebug`.

Use a fresh checkout or worktree for each first-publish run. Run plain `init`
before adding release metadata. `vibelab.yaml` and `.vibelab/` are generated
per run and excluded from Git. A fresh checkout does not reset remote app state.

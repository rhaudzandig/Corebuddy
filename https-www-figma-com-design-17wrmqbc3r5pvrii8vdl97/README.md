# AppDev Project

Android app scaffolded in Kotlin with Jetpack Compose and a local Room database.

## What is included

- Kotlin Android project with a single `app` module.
- Compose UI for a project/task dashboard.
- Room database for saving, editing, listing, and deleting tasks.
- Clear package structure:
  - `data`: Room entity, DAO, database, and repository.
  - `ui`: Compose screens, theme, UI state, and ViewModel.
  - root package: application and activity entry points.

## Build

Open this folder in Android Studio, let Gradle sync, then run the `app` configuration.

The Figma connector could not access the provided file from the logged-in account, so the UI is implemented as a clean Compose version of an app/project tracker rather than an exact node-by-node conversion. Share the Figma file with the connected account if exact visual matching is required.

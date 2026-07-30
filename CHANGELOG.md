# Changelog

All notable changes to Genos are documented in this file. The format follows
[Keep a Changelog](https://keepachangelog.com/en/1.1.0/); versions follow
[Semantic Versioning](https://semver.org/).

## [3.0.0-alpha06] - 2026-07-30

### Added

- `retrofit()`: `tokenProvider` (per-request dynamic token, defaulting to
  `Global.authToken`) and `onUnauthorizedRetry` (an `okhttp3.Authenticator` — return
  `true` after refreshing to retry once; `priorResponse` guards against loops).
  `client` is nullable; omit it for the shared default.
- `genos.ui.DeepLink`: one-shot deep-link events — the same `NavKey` delivered twice
  navigates twice, and a link tapped after its page was popped works again.
- `ListScreen` `empty` slot defaults to a minimal placeholder (`genos_empty`) instead
  of a blank screen.
- `Tab` and `ListSection` are `@Immutable`; `Global` mutable fields are `@Volatile`.

### Changed

- **Breaking:** `BaseActivity.deepLink` is `MutableState<DeepLink?>` and the
  `GenosApp` `deepLink` parameter is `DeepLink?` (the typical `deepLink.value`
  pass-through is source-compatible).
- `BaseViewModel`: refresh and WhileSubscribed re-subscription keep the previous data
  instead of flashing `Loading`.
- `VideoPlayer`: created inside `DisposableEffect`, pauses on `ON_STOP`, resumes on
  `ON_START`, releases on dispose.
- `Global.onUnauthorized` is dispatched on the main thread; the threading contract is
  documented.
- `ListScreen` keys rows with paging-compose `itemKey`; `Web` tracks SPA history via
  `doUpdateVisitedHistory`.

### Fixed

- Multi-tab back stacks are keyed by `tab.key`, so slots no longer shuffle if the tab
  list changes.
- Launch intents are no longer re-consumed after rotation/recreation.

## [3.0.0-alpha05] - 2026-07-24

### Added

- `VideoPlayer`: Media3 ExoPlayer on the official Compose surface. Keeps the original
  aspect ratio letterboxed on black (`contentScale` to override); `playing` gates playback
  so pagers play only the current page.
- Samples restructured into four apps: `catalog` (component demos on the framework's
  default dynamic color) and replicas of real products — `airbnb`, `instagram`, `tiktok` —
  each on its own brand palette.
- CI: Spotless, unit tests and all sample builds on every push and pull request.
- Unit tests for `Router` deep-link resolution and `PageSource` refresh keys.

### Changed

- `BaseActivity.Theme` defaults to Material You dynamic color; override it for a brand
  palette.
- `Placeholder` styled per Material 3 (titleMedium/bodyMedium on onSurfaceVariant),
  `message` now optional; documented as the `detailPlaceholder` of
  `ListDetailSceneStrategy`.

### Removed

- **Breaking:** `Avatar` — a one-line Coil call is not a framework component.
- **Breaking:** `ActionSheet` — Apple retired the word (`confirmationDialog` since
  iOS 15); compose `ModalBottomSheet` directly.

## [3.0.0-alpha04] - 2026-07-24

### Added

- Collapsing titles via the official scroll behaviors: `Screen` collapses a large title
  (the Pixel Settings pattern), `ListScreen` enterAlways, `DetailScreen` pinned.
- `ListGroup` + `SwitchListItem`: the Material 3 Expressive grouped rounded list; genos
  list item containers went transparent to sit in the rounded stacks.
- Shared elements: `GenosApp` hosts `SharedTransitionLayout`; mark any element with
  `Modifier.sharedElement(key)` in two destinations and it flies between them.

### Removed

- **Breaking:** grid and staggered list layouts, `TableDetail` and `model.Item` — the
  framework owns the state machine, layout belongs to applications; the state components
  are public instead.

## [3.0.0-alpha03] - 2026-07-24

### Added

- `MarkdownText`: Material 3 typography with syntax-highlighted code blocks, exported as
  api.
- `ui-tooling-preview` exported as api so `@Preview` needs no extra dependency.

### Changed

- Version catalog and dependency blocks grouped (build / AndroidX / Kotlin ecosystem /
  third party / testing) and sorted.

## [3.0.0-alpha02] - 2026-07-23

### Changed

- **Breaking:** `Global` properties renamed to camelCase per the official Kotlin
  convention (`APP_SCHEME` → `appScheme` …).
- Kotlin official code style enforced via Spotless + ktlint.

## [3.0.0-alpha01] - 2026-07-23

### Added

- Genos 3: full rewrite on the official 2026 Android stack — Jetpack Compose,
  Navigation 3 (per-tab back stacks, per-entry ViewModels), `ListDetailSceneStrategy`,
  `NavigationSuiteScaffold`, Paging 3 with the generic `PageSource`, Retrofit + Kotlin
  Serialization, DataStore, Material 3 Expressive. Deep links resolve through `Router`;
  any 401 invokes `Global.onUnauthorized`.

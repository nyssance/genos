# Genos 3

[![Maven Central](https://img.shields.io/maven-central/v/io.github.nyssance/genos)](https://central.sonatype.com/artifact/io.github.nyssance/genos)
[![License](https://img.shields.io/badge/license-Apache--2.0-blue.svg)](LICENSE)

👊 Genos makes it easy to build better Android applications quickly and with less application code.

- [Genos for iOS](https://github.com/nyssance/GenosSwift)

## Philosophy

A screen is a REST endpoint plus blanks to fill in. Genos provides the complete screen —
loading, failure, empty, pull-to-refresh, paging, refresh action — and the application
provides only the endpoint, the item identity, the item rendering and what happens on click.

Screens, deep links and REST endpoints share one vocabulary:
`UserDetail(username)` ↔ `genos-sample://users/{username}` ↔ `GET /users/{username}`.

## 3.0

Genos 3 keeps the original high-level framework design and replaces the obsolete Android
implementation with the official 2026 stack:

- Jetpack Compose replaces XML, Views and Fragments. A single activity is the container.
- **Navigation 3** replaces Intent routing: the back stack is a plain list of
  `@Serializable` keys the application owns. One `NavBackStack` per tab, restored across
  process death.
- `rememberViewModelStoreNavEntryDecorator` scopes one ViewModel per navigation entry.
- `ListDetailSceneStrategy` provides the canonical adaptive list-detail layout: entries
  marked `listPane` / `detailPane` become two panes on wide screens automatically.
- `NavigationSuiteScaffold` adapts tab navigation between bottom bar and navigation rail.
- Paging 3 replaces the custom RecyclerView paging layer; `PageSource` covers page-number
  REST endpoints so applications never write a `PagingSource`.
- Retrofit suspend services + Kotlin Serialization replace `Call.enqueue`.
- `StateFlow` + `UiState` replace LiveData. Any 401 invokes `Global.onUnauthorized`,
  restoring the sign-in hook.
- DataStore replaces XML preferences.
- Material 3 Expressive theme.

Genos exposes this stack as part of the framework API, so applications depend on Genos
instead of assembling and versioning the stack again.

## Installation

```kotlin
dependencies {
    implementation("io.github.nyssance:genos:3.0.0-alpha05")
}
```

## List

A REST list screen is one composable call:

```kotlin
@Composable
fun UserListScreen(title: String, onOpenUser: (User) -> Unit) = ListScreen(
    title = title,
    load = { page -> api.contributors(page) }, // The REST endpoint of this screen.
    key = User::id,
    onOpenItem = onOpenUser,
) { user ->
    ListItem(
        title = user.username,
        subtitle = "GitHub contributor",
        value = user.id.toString(),
    )
}
```

`ListItem`, `SelectableListItem`, `SwitchListItem` and `CardListItem` cover the default,
selectable, switch and card rows with official Material 3 components. `ListGroup` renders
the Material 3 Expressive grouped rounded stack (the Pixel Settings pattern), and
`SectionedList` covers sticky-header lists. For custom layouts (grids etc.) compose the
building blocks yourself: `rememberPagingItems` for the data, `Screen` for the scaffold,
and the public state components.

## Detail

```kotlin
@Composable
fun UserDetailScreen(username: String, navigateBack: (() -> Unit)? = null) = DetailScreen(
    title = "User",
    load = { api.user(username) }, // The REST endpoint of this screen.
    navigateBack = navigateBack,
) { user, padding ->
    UserContent(user, Modifier.padding(padding))
}
```

Screens collapse their large titles on scroll, and marking any element with
`Modifier.sharedElement(key)` in two destinations makes it fly between them during
navigation (Navigation 3 scene shared elements).

## Navigation

Routes are plain serializable keys — the single source of truth shared by screens, deep
links and endpoints:

```kotlin
@Serializable data object Home : NavKey
@Serializable data class UserDetail(val username: String) : NavKey
```

The application shell is four tabs and an entry per key. Navigation is adding and removing
keys on the back stack:

```kotlin
class MainActivity : BaseActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        router()
        super.onCreate(savedInstanceState)
    }

    @Composable
    override fun Content() {
        GenosApp(
            tabs = listOf(
                Tab(Home, "Home", Icons.Default.Home),
                Tab(Me, "Me", Icons.Default.AccountCircle),
            ),
            deepLink = intent.data?.let(Router::resolve),
        ) { backStack ->
            entry<Home>(metadata = ListDetailSceneStrategy.listPane()) {
                UserListScreen("Home") { backStack.add(UserDetail(it.username)) }
            }
            entry<UserDetail>(metadata = ListDetailSceneStrategy.detailPane()) { key ->
                UserDetailScreen(key.username) { backStack.removeLastOrNull() }
            }
            entry<Me> { MeScreen { backStack.add(it) } }
        }
    }
}
```

Deep links follow the same vocabulary:

```kotlin
fun router() {
    Global.appScheme = "genos-sample"
    Router.route("users") { Users }
    Router.route("users/{username}") { UserDetail(requireNotNull(it["username"])) }
}
```

## Architecture

```txt
genos
├── Global.kt                Global config: appScheme, authToken, paging defaults.
├── Router.kt                Deep link ↔ NavKey, convention based.
├── network
│   └── Retrofit.kt          retrofit() with auth interceptor and serialization.
├── repository
│   ├── IRepository.kt       suspend load(): Data
│   ├── HttpRepository.kt
│   └── PageSource.kt        Page-number PagingSource for REST list endpoints.
└── ui
    ├── App.kt               GenosApp: NavigationSuiteScaffold + Navigation 3 shell.
    ├── ListScreen.kt        REST list screen with paging and states.
    ├── DetailScreen.kt      REST detail screen.
    ├── ListGroup.kt         M3 Expressive grouped rounded list (Pixel Settings).
    ├── SectionedList.kt     Sticky-header list.
    ├── ListItem.kt          ListItem, SelectableListItem, SwitchListItem, CardListItem.
    ├── MarkdownText.kt      Markdown with syntax-highlighted code blocks.
    ├── VideoPlayer.kt       Media3 ExoPlayer playback with the official Compose surface.
    ├── SharedElements.kt    Modifier.sharedElement for cross-destination transitions.
    ├── StateLayout.kt       Public state components for custom layouts.
    ├── Placeholder.kt
    ├── Web.kt               WebView composable; WebScreen.kt adds the scaffold.
    ├── UiState.kt           Loading, Success, Error.
    ├── BaseViewModel.kt     UiState + refresh for detail screens.
    ├── PagingViewModel.kt   Cached Pager for list screens.
    ├── Loader.kt            rememberPagingItems / rememberLoader (per NavEntry).
    └── activity
        └── BaseActivity.kt  Edge-to-edge + Material 3 Expressive theme.
```

## Samples

- `samples/catalog` — component catalog on the framework's default Material You dynamic color:
  list items, markdown, settings kit.
- `samples/airbnb` — replica of Airbnb: adaptive list-detail, photo carousel, wishlists
  (DataStore), brand palette.
- `samples/instagram` — replica of Instagram: feed with stories, comments, profile grid,
  shared element into detail.
- `samples/tiktok` — replica of TikTok: full-screen vertical video pager on `VideoPlayer`.

## Vendor

- [Jetpack Compose](https://developer.android.com/compose), Material 3 Expressive, Adaptive
- [Navigation 3](https://developer.android.com/guide/navigation/navigation-3)
- [Paging 3](https://developer.android.com/topic/libraries/architecture/paging/v3-overview)
- [DataStore](https://developer.android.com/topic/libraries/architecture/datastore)
- [Kotlin Serialization](https://github.com/Kotlin/kotlinx.serialization)
- [OkHttp](https://square.github.io/okhttp/) / [Retrofit](https://square.github.io/retrofit/)

## License

Genos is released under the Apache 2.0 license. [See LICENSE](LICENSE) for details.
